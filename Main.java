import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //timeofday
        System.out.println("what time of day is it? dag,aften,nat");
        String timeofday = input.nextLine();
        //trafk
        System.out.println("how much trafk is there? High,Low");
        String trafk = input.nextLine();
        //Area
        System.out.println("what kind of area is it? Buisness area, residentiel area, mixed");
        String area = input.nextLine();
        //emergency
        System.out.println("is it an emergency? yes, no");
        String emergency = input.nextLine();

        if (timeofday.equals("day") && trafk.equals("low") || emergency.equals("Yes")) {
            System.out.println("Green light");

        } else if (timeofday.equals("evening") || (timeofday.equals("night") && trafk.equals("low"))) {
            System.out.println("Yellow Light");

        } else if (timeofday.equals("night") && trafk.equals("high") || (area.equals("residentiel area") && trafk.equals("high"))) {
            System.out.println("Red light");

        } else if (area.equals("residentiel area")|| (trafk.equals("low") && area.equals("buisness area"))) {
            System.out.println("You are allowed :)) ");
        } else {
            System.out.println("You are not allowed here");
        }




        }
    }