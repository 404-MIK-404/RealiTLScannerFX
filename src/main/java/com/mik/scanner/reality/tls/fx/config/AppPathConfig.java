package com.mik.scanner.reality.tls.fx.config;


import net.harawata.appdirs.AppDirs;
import net.harawata.appdirs.AppDirsFactory;

import java.io.File;

public class AppPathConfig {


    private static final AppDirs appDirs = AppDirsFactory.getInstance();

    private static final String PACKAGE_PROJECT_NAME = "realitlscannerfx";

    public static final String OS_NAME = System.getProperty("os.name").toLowerCase();

    public static final String APP_PATH = appDirs.getUserDataDir(PACKAGE_PROJECT_NAME,null, "mik",true);

    public static final File DEFAULT_PATH_OUT_SCAN = new File(APP_PATH, "out.csv");

    public static final File APP_PATH_LOGS = new File(APP_PATH, "logs");


}
