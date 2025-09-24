import org.apache.poi.ss.usermodel.Row;

public class UniversityReader extends ExcelReader<University>{

    public UniversityReader(String filePath, String sheetName) {
        super(filePath, sheetName);
    }

    @Override
    protected boolean processRow(Row row){

        String id = getStringCellValue(row, 0);
        String fullName = getStringCellValue(row, 1);
        String shortName = getStringCellValue(row, 2);
        int yearOfFoundation = (int) getNumericCellValue(row, 3);
        StudyProfile mainProfile = StudyProfile.valueOf(getStringCellValue(row, 4));

        //Если какой-либо из полей не прочиталось, то не создаем студента.
        if( id.length() == 0
                || fullName.length() == 0
                || shortName.length() == 0
                || yearOfFoundation == 0){
            return false;
        }

        University university = new University.UniversityBuilder()
                .setId(id)
                .setFullName(fullName)
                .setShortName(shortName)
                .setYearOfFoundation(yearOfFoundation)
                .setMainProfile(mainProfile)
                .build();

        list.add(university);
        return true;
    }
}
