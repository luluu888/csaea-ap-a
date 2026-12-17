import java.io.IOException;
import java.util.ArrayList;
public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        //ReadFiles.printFirstRecord("grades.txt");
        //ReadFiles.printAllLines("grades.txt");
        ReadFiles.countLines("grades.txt");
        ReadFiles.topStudent("grades.txt");

        ReadFiles.printRecords("grades.txt");
        ArrayList<Integer> scores =ReadFiles.readScores("grades.txt");
        ReadFiles.averageScore(scores);

    }
}