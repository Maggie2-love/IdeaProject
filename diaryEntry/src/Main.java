import javax.swing.*;
import javax.swing.JOptionPane;
import java.util.InputMismatchException;

public class Main{
    public static void main(String[] args) {
        String username = input("Enter your username");
        if(username == null){
            return ;
        }
        String password = input("Create a diary password");
        if(password == null){
            return ;
        }
        Diary diary = new Diary(username, password);

         while (true) {
             String choice = input("""
                      DIARY MENU
                      1. Unlock Diary
                      2. Lock Diary
                      3. Create a entry
                      4. Find entry
                      5. Update entry
                      6. Delete entry
                      7. Exit
                     
                     Enter your choice:
                     """);

             if (choice == null || choice.equals("7")) {
                 print("Goodbye " + username);
                 break;
             }
            try{
             switch (choice) {
                 case "1":
                     String enteredPassword = input("Enter your password");
                     if (enteredPassword != null) {
                         diary.unLockDiary(enteredPassword);
                         if (diary.isLocked()) {
                             print("Incorrect Password");

                         } else {
                             print("Diary unlocked Successfully");

                         }
                     }
                     break;
                 case "2":
                     diary.lockDiary();
                     print("Diary locked Successfully");
                     break;

                 case "3":
                     String title = input("Enter entry title");
                     String description = input("Enter entry description");

                     if (title != null || description != null) {
                         diary.createEntry(title, description);

                         print("Created entry successfully");
                     }
                     break;
                 case "4":
                     String entryId = input("Enter entry ID");

                     if (entryId != null) {
                         int id = Integer.parseInt(entryId);
                         Entry entry = diary.findEntryById(id);

                         print("Created entry successfully");
                     }
                     break;

                 case "5":
                     String updatedEntryId = input("Enter updated entry ID");
                     String updatedTitle = input("Enter updated entry title");
                     String updatedDescription = input("Enter updated entry description");

                     if (updatedEntryId != null && updatedTitle != null && updatedDescription != null) {
                         diary.updateEntry(Integer.parseInt(updatedEntryId), updatedTitle, updatedDescription);


                     print("Updated entry successfully");
             }
                    break;
                     case "6":
                         String deleteEntryId = input("Enter entry ID");
                         if (deleteEntryId != null) {
                             diary.deleteEntry(Integer.parseInt(deleteEntryId));
                         }
                         break;

                         default:
                             print("Invalid choice");

             }

            } catch(NumberFormatException e) {
                print("Please enter a valid number ID");

            }catch(Exception e) {
                print(e.getMessage());
            }

         }

    }

    private static String input(String enterYourUsername) {
        return JOptionPane.showInputDialog(enterYourUsername);

    }
    private static void print(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
}


