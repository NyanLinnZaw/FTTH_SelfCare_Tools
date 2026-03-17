package com.example.ftth_selfcare_tools.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class FileService {

    public List<String> extractAccounts(MultipartFile file) {

        String fileName = file.getOriginalFilename();

        if (fileName == null) {
            throw new RuntimeException("Invalid file name");
        }

        if (fileName.endsWith(".xlsx") || fileName.endsWith(".xls")) {
            return readExcel(file);
        }

        if (fileName.endsWith(".csv")) {
            return readCSV(file);
        }

        throw new RuntimeException("Unsupported file type");
    }

    // Read Excel
    private List<String> readExcel(MultipartFile file) {

        List<String> accounts = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {

                if (row.getRowNum() == 0) continue;

                Cell cell = row.getCell(0);

                if (cell != null) {
                    accounts.add(cell.getStringCellValue());
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Excel read error", e);
        }

        return accounts;
    }

    // Read CSV
    private List<String> readCSV(MultipartFile file) {

        List<String> accounts = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line;
            boolean firstRow = true;

            while ((line = reader.readLine()) != null) {

                if (firstRow) {
                    firstRow = false;
                    continue;
                }

                String[] data = line.split(",");

                accounts.add(data[0]);
            }

        } catch (Exception e) {
            throw new RuntimeException("CSV read error", e);
        }

        return accounts;
    }
}
