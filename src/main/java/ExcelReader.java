import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader<E> {

    String filePath;
    String sheetName;

    protected List<E> list = new ArrayList<>();

    public ExcelReader(String filePath, String sheetName) {
        this.filePath = filePath;
        this.sheetName = sheetName;
    }

    public List<E> getList(){
        list.clear();
        read(filePath);
        return list;
    }

    protected void read(String filePath){

        try(FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis);){

            Sheet sheet = workbook.getSheet(sheetName);

            for(Row row: sheet){

                if(row.getRowNum() == 0) continue; //пропускаем шапку таблицы

                if(!processRow(row)){
                    System.out.println("Ошибка в строке " + row.getRowNum() + ". Строка пропущена");
                }
            }

        } catch (Exception e){
            e.printStackTrace();
        }
    }

    protected boolean processRow(Row row){
        return true;
    }

    protected String getStringCellValue(Row row, int columnNum){
        Cell cell = row.getCell(columnNum);
        if(cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue();
        } else {
            System.out.println("Неверное значение в строке " + row.getRowNum() + ", столбец " + columnNum);
            return "";
        }
    }

    protected double getNumericCellValue(Row row, int columnNum){
        Cell cell = row.getCell(columnNum);
        if(cell.getCellType() == CellType.NUMERIC) {
            return cell.getNumericCellValue();
        } else {
            System.out.println("Неверное значение в строке " + row.getRowNum() + ", столбец " + columnNum);
            return 0;
        }
    }
}
