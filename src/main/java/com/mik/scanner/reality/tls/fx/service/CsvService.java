package com.mik.scanner.reality.tls.fx.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvParser;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerModel;
import jakarta.annotation.PostConstruct;
import javafx.beans.property.SimpleObjectProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class CsvService {

    private final ScannerService scannerService;

    @Getter
    private final SimpleObjectProperty<RealityScannerModel> resultScanner = new SimpleObjectProperty<>();

    private final CsvMapper csvMapper = CsvMapper.builder()
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .enable(CsvParser.Feature.IGNORE_TRAILING_UNMAPPABLE)
            .build();

    private String headers;

    private final CsvSchema readSchemaRead = CsvSchema.emptySchema().withHeader();
        //csvMapper.schemaFor(RealityScannerModel.class);

    private final CsvSchema csvSchemaWrite = csvMapper.schemaFor(RealityScannerModel.class).withHeader();

    @PostConstruct
    public void init() {
        scannerService.getHeaders().addListener((observable, oldValue, newValue) -> {
            if (newValue.equals(oldValue)) return;
            System.out.println(newValue);
            headers = newValue;
        });
        scannerService.getOutput().addListener((observable, oldValue, newValue) -> {
            if (newValue.equals(oldValue)) return;
            RealityScannerModel value = null;
            try {
                String csv = headers + "\n" + newValue;
                value = csvMapper.readerFor(RealityScannerModel.class)
                        .with(readSchemaRead)
                        .readValue(csv);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            resultScanner.set(value);
        });
    }

    public void writeCsvToFile(Path dirFile, List<?> data) throws Exception {
        try (OutputStream out = new FileOutputStream(dirFile.toFile())) {
            Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
            csvMapper.writer(csvSchemaWrite).writeValue(writer, data);
        }
    }

}
