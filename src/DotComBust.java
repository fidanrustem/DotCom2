import java.util.ArrayList;

class DotComBust{
   private GameHelper helper=new GameHelper();
   private ArrayList<DotCom2> dotcomList=new ArrayList<DotCom2>();
   private int numOfGuesses;
   private void setUpGame(){
       DotCom2 one=new DotCom2();
       one.setName("Fid.com");
       DotCom2 two=new DotCom2();
       two.setName("Nom.com");
       DotCom2 three=new DotCom2();
       three.setName("Kom.com");
       dotcomList.add(one);
       dotcomList.add(two);
       dotcomList.add(three);
       for (DotCom2 dotComToSet : dotcomList) {

           ArrayList<String> newLocation = helper.placeDotCom(3);

           dotComToSet.setLocationCells(newLocation);
       }
   }
   private void startGame(){
       while(!dotcomList.isEmpty())
       {
           String userGuess=helper.getUserInput("enter your guess");
           checkUserGuess(userGuess);
       }

   }
   private void checkUserGuess(String userGuess){
       numOfGuesses++;
       String res="miss";
       for(int x=0;x<dotcomList.size();x++){
           res=dotcomList.get(x).checkYourself(userGuess);
           if(res.equals("hit"))
           {
               break;
           }
           if(res.equals("kill"))
           {
               dotcomList.remove(x);
               break;
           }
       }
       System.out.println(res);

   }
   private void finishGame(){
       System.out.println("All Dot Coms are dead! Your stock is now worthless.");
       if (numOfGuesses <= 18) {
           System.out.println("It only took you " + numOfGuesses + " guesses.");
           System.out.println(" You got out before your options sank.");
       } else {
           System.out.println("Took you long enough. "+ numOfGuesses + " guesses.");
           System.out.println("Fish are dancing with your options");
       }

   }
   public static void main(String[] args){
       DotComBust game=new DotComBust();
       game.setUpGame();
       game.startGame();
   }
}


