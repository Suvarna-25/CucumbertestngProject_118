package com.rscodelabs.utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class ExcelUtils
{

        public static String getCellData(int row, int col) {

            try (FileInputStream fis =
                         new FileInputStream("src/main/resources/testdata/TestData.xlsx");
                 Workbook workbook = WorkbookFactory.create(fis)) {

                Sheet sheet = workbook.getSheetAt(0);

                DataFormatter formatter = new DataFormatter();

                return formatter.formatCellValue(
                        sheet.getRow(row).getCell(col));

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

