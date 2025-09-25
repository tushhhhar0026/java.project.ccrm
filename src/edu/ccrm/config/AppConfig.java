package edu.ccrm.config;

import java.time.format.DateTimeFormatter;

public class AppConfig {
    // 1. Eager initialization of the single instance
    private static final AppConfig INSTANCE = new AppConfig();

    private final String dataFolderPath = "ccrm_data";
    private final String exportsFolderName = "exports";
    private final String backupsFolderName = "backups";
    private final int maxCreditsPerSemester = 18;
    private final int maxCreditsPerCourse = 5;
    private final DateTimeFormatter backupTimestampFormatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    // 2. Private constructor
    private AppConfig() {
        // Private constructor to prevent instantiation
    }

    // 3. Public static method to get the instance
    public static AppConfig getInstance() {
        return INSTANCE;
    }

    // Getters for configuration properties
    public String getDataFolderPath() { return dataFolderPath; }
    public String getExportsFolderName() { return exportsFolderName; }
    public String getBackupsFolderName() { return backupsFolderName; }
    public int getMaxCreditsPerSemester() { return maxCreditsPerSemester; }
    public int getMaxCreditsPerCourse() { return maxCreditsPerCourse; }
    public DateTimeFormatter getBackupTimestampFormatter() { return backupTimestampFormatter; }
}