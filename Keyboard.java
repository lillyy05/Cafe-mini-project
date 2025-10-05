import java.util.Scanner;

class Keyboard{
    private Scanner in;
    Keyboard(){
        in = new Scanner(System.in);
    }
    public int readInteger(String promptMsg, String errorMsg){
        int num = 0; // Intialize to 0
        String stringInput; //String variable to store input
        boolean valid = false; // false until valid input is entered

        //repeatedly asks the user to input a value until they provide a valid integer. 
        //If the input is not a valid integer, it displays an error message and asks the user to input again.

        while(valid == false){
            //prompt the user
            System.out.print(promptMsg);
            //grab input from keybaord
            stringInput = in.nextLine();
            //try to convert String to int
            try{num = Integer.parseInt(stringInput);
                valid = true;
            }
            catch(NumberFormatException e){
                System.out.println(errorMsg);
            }
        }
        return num;
    }
    public int readInteger(String promptMsg, String errorMsg, int low, int high){
        int num = 0; //Intialize to 0
        String stringInput; // String variable to store user input
        boolean valid = false; // will be false until valid input is entered

        //keep looking until valid input
        while(valid == false){
            
            //prompt the user
            System.out.print(promptMsg);

            //grab input from keyboard
            //If successful, checks if integer falls within the specific range
            //If not, the input is not parsed into an integer, it prints an error message
            
            stringInput = in.nextLine();
            try{
                num = Integer.parseInt(stringInput);
                if (num >= 1 && num <= 11)
                    valid = true;
                else
                    System.out.println(errorMsg);
            }
            catch(NumberFormatException e){
                System.out.println(errorMsg);
            }
        }
        return num;
    }
}