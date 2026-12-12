import java.util.Scanner;

public class Main
{
  public static void main(String []args)
  {
    System.out.println("Starting a new adventure...\n");
    String command = ""; // stores the user's choices
    // STEP #1: Describe the scenario scene

System.out.println("You are in the school Hallway!");

// STEP #2 Get user command (prompt & take input)

command = getCommand("Do you go LEFT to Room 63 (l) or Right to the student lounge (r)?");

// STEP #3: Process user command (choose a path)

if (command.equals("l"))
{
  System.out.println("You turned left and walked into room 63.");
      command = getCommand("Do you start coding (c) or talk to Ms. Dinko (t)?");r
      if (command.equals("c)")) {
         System.out.println("You jump striaght into coding, but without help you get stuck and miss the deadline. You Fail!");
      }
      else if (command.equals("t")) {
          System.out.println("Ms. Dinko gives you extra help, and you finish your project on time. A++!");
      }
      else {
          System.out.println("Bad input. Press RUN to restart!");
      }
      
}
else if (command.equals("r"))
{
  System.out.println("You turned right and walked into the student lounge.");
  command = getCommand("It's chaos! Do you grab a snack (g) or stay (s)?");
  if (command.equals("g")) {
    System.out.println("You grab a snack and walk right out.");
     System.out.println("You eat your snack on the way to class and show up lat to comp-sci. Late pass!");
  }
  else if (command.equals("s")) {
    System.out.println("You stay in the chaos, loose track of time, and not only miss class, but miss the deadline for your project. Late pass + fail! ");
  }
  else {
    System.out.println("Bad input. Press RUN to restart!");
  }
}
else
{
  System.out.println("Bad input. Press RUN to restart!");
}

  } // END OF MAIN METHOD

  /** Method to prompt & process input for the next command
   * @param prompt to display to user, asks for specific input
   * @return user's input command as a lowercase String
   */
  public static String getCommand(String prompt)
  {
    System.out.println("\n▶︎▶︎▶︎ " + prompt);
    Scanner scan = new Scanner(System.in);
    String command = scan.nextLine().toLowerCase();

    return command;
  } // END OF METHOD
} // END OF CLASS