package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.model.enums.SearchType;
import com.mik.scanner.reality.tls.fx.session.UserScannerSessionSettings;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.Pollers;
import org.springframework.integration.dsl.context.IntegrationFlowContext;
import org.springframework.stereotype.Service;
import org.zeroturnaround.exec.ProcessExecutor;
import org.zeroturnaround.exec.StartedProcess;
import org.zeroturnaround.exec.stream.slf4j.Slf4jStream;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
@RequiredArgsConstructor
public class ScannerService {

    private StartedProcess process = null;

    @Getter
    private final StringProperty output = new SimpleStringProperty();

    @Getter
    private final StringProperty headers = new SimpleStringProperty();

    private final IntegrationFlowContext flowContext;

    private IntegrationFlowContext.IntegrationFlowRegistration registration;

    private long position = 0;


    public void scanIpAddress(String pathTool, UserScannerSessionSettings settings, SearchType type) throws IllegalAccessException, IOException, InterruptedException, TimeoutException {
        List<String> commands = new ArrayList<>(Collections.singletonList(pathTool));
        Map<String, String> env = UserScannerSessionSettings.UserScannerSessionSettingsBuilder.build(settings, type);
        env.forEach((k,v) -> {
            commands.add(k);
            if (!v.isEmpty()) commands.add(v);
        });
        startScan(commands);
        IntegrationFlow integrationFlow = integrationFlowFileScanIp(env.get("-out"));
        registration = flowContext.registration(integrationFlow).register();
    }

    public void stopScan() {
        if (registration != null) {
            registration.destroy();
            registration = null;
        }
        if (process == null) {
            return;
        }
        Process p = process.getProcess();
        if (p != null && p.isAlive()) {
            try {
                if (!p.waitFor(3, TimeUnit.SECONDS)) {
                    p.destroyForcibly();
                    p.waitFor();
                }
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        process = null;
        try {
            UserScannerSessionSettings.UserScannerSessionSettingsBuilder.removeTempFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private IntegrationFlow integrationFlowFileScanIp(String output) {
        File targetFile = new File(output);
        return IntegrationFlow
                .fromSupplier(() -> targetFile,
                        c -> c.poller(Pollers.fixedDelay(500)))
                .filter(File::exists)
                .handle(message -> {
                    File file = (File) message.getPayload();
                    readNewLines(file);
                })
                .get();
    }

    private void readNewLines(File file) {
        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            if (raf.length() < position) {
                position = 0;
            }
            raf.seek(position);
            String line;
            while ((line = raf.readLine()) != null) {
                if (position == 0) {
                    headers.set(line);
                }
                if (position > 0) {
                    output.set(line);
                }
            }
            position = raf.getFilePointer();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void startScan(List<String> commands) throws IOException {
        process = new ProcessExecutor().command(commands)
                .redirectOutputAlsoTo(Slf4jStream.ofCaller().asInfo())
                .start();
    }


}
