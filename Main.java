import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main{
    public static void main (String args[]) throws IOException{
        List<String> menuRows = Files.readAllLines(Path.of("menu.csv"));
        List<String> photoRows = Files.readAllLines(Path.of("photos.csv"));

        for (int i = 1; i < menuRows.size(); i++) {
            String[] menuColumns = menuRows.get(i).split(",", 2);
            String menuItemId = menuColumns[0].strip();
            String menuItemName = menuColumns[1].strip();

            int candidateCount = 0;
            boolean hasConfirmedPhoto = false;

            for (int j = 1; j < photoRows.size(); j++){
                String[] photoColumns = photoRows.get(j).split(",", 3);
                String photoItemId = photoColumns[1].strip();
                //String photoItemName = photoColumns[1].strip();

                if (menuItemId.equals(photoItemId)){
                    if (Boolean.parseBoolean(photoColumns[2].strip())){
                        hasConfirmedPhoto = true;
                    } else {
                    candidateCount++;
                }
            }
            }

            if (hasConfirmedPhoto){
                System.out.println(menuItemName + ": Confirmed Photo");
            } else if (candidateCount == 0){
                System.out.println(menuItemName + ": Missing Photo");
            } else {
                String label = candidateCount == 1 ? " candidate photo" : " candidate photos";
                System.out.println(menuItemName + ": Needs Review - " + candidateCount + label);
            }


            //System.out.println(columns[1]);
        }
    }
}