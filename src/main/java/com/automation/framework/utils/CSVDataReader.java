package com.automation.framework.utils;

import java.io.*;
import java.util.*;

/**
 * CSV Data Reader utility to read test data from CSV files
 */
public class CSVDataReader {

    /**
     * Read CSV file and return list of maps with data
     */
    public static List<Map<String, String>> readCSVFile(String filePath) {
        List<Map<String, String>> dataList = new ArrayList<>();
        String line;
        String csvSplitBy = ",";
        String[] headers = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                if (lineNumber == 0) {
                    headers = line.split(csvSplitBy);
                } else {
                    String[] values = line.split(csvSplitBy);
                    Map<String, String> dataMap = new HashMap<>();
                    
                    if (headers != null && values.length == headers.length) {
                        for (int i = 0; i < headers.length; i++) {
                            dataMap.put(headers[i].trim(), values[i].trim());
                        }
                        dataList.add(dataMap);
                    }
                }
                lineNumber++;
            }
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
        }

        return dataList;
    }

    /**
     * Get specific column values from CSV
     */
    public static List<String> getColumnValues(String filePath, String columnName) {
        List<String> values = new ArrayList<>();
        List<Map<String, String>> data = readCSVFile(filePath);
        
        for (Map<String, String> row : data) {
            if (row.containsKey(columnName)) {
                values.add(row.get(columnName));
            }
        }
        
        return values;
    }
}
