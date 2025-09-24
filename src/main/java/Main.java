import java.util.List;

public class Main {
    public static void main(String[] args) {

        String filePath = "src\\main\\resources\\universityInfo.xlsx";

        UniversityReader universityReader = new UniversityReader(filePath, "Университеты");
        List<University> universityList = universityReader.getList();
        System.out.println(universityList);

        StudentReader studentReader = new StudentReader(filePath, "Студенты");
        List<Student> studentList = studentReader.getList();
        System.out.println(studentList);

    }

}
