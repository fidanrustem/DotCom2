import java.util.ArrayList;

public class DotCom2 {
    private ArrayList<String> location;
    private String name;
    int numOfHits=0;
    public void setLocationCells(ArrayList<String> locs) {
        location = locs;
    }
    public void setName(String n) {
        name=n;
    }
    public String checkYourself(String guessString){
        String res="miss";
        int index=location.indexOf(guessString);
        if(index>=0)
        {
            location.remove(index);
            res="hit";
            if(location.isEmpty()) {
                res="kill";
                System.out.println("now "+name+" is dead");
            }
            else{res="hit";}
        }

        System.out.println(res);
        return res;
    }


}

