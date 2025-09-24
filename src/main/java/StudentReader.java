import org.apache.poi.ss.usermodel.*;

public class StudentReader extends ExcelReader<Student>{

    public StudentReader(String filePath, String sheetName) {
        super(filePath, sheetName);
    }

    @Override
    protected boolean processRow(Row row){
        String universityId = getStringCellValue(row, 0);
        String fullName = getStringCellValue(row, 1);
        int currentCourseNumber = (int) getNumericCellValue(row, 2);
        float avgExamScore = (float) getNumericCellValue(row, 3);

        //Если какой-либо из полей не прочиталось, то не создаем студента.
        if( universityId.length() == 0
                || fullName.length() == 0
                || currentCourseNumber == 0
                || avgExamScore == 0){
            return false;
        }

        Student student = new Student.StudentBuilder()
                .setFullName(fullName)
                .setUniversityId(universityId)
                .setCurrentCourseNumber(currentCourseNumber)
                .setAvgExamScore(avgExamScore)
                .build();

        list.add(student);
        return true;
    }

}
