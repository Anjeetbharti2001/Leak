public class Res{
  public static void main(String args[]){
    boolean admitCard = true;
    boolean idCard = true;

    if(admitCard && idCard){
      System.out.println("You can enter the exam hall");
    }else{
      System.out.println("Enter not allowed");
    }
  }
}