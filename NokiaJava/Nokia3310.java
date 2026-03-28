import java.util.Scanner;
public class Nokia3310{
public static void main(String[]args{
        Scanner input = new Scanner(System.in);


        System.out.println("""

    --------------WELCOME TO NOKIA--------------------------------------


    1.Phone book
    2.Messages
    3.Chat
    4.Call register
    5.Tones
    6.Settings
    7.Call divert
    8.Games
    9.Calculator
    10.Reminders
    11.Clock
    12.Profiles
    13.SIM services

    Select from options 1 -13

    """);

        int phonemenu = input.nextInt();
        switch(phonemenu){
            case 1:
                System.out.println("""

       1.Search
       2.Service Nos ^1
       3.Add name
       4.Erase
       5.Edit
       6.Assign Tone
       7.Send b'card
       8.Options
       9.Speed dials
       10.Voice tags

      Select option 8 to see more options

       """);
                break;
           
        }

        int option8 = input.nextInt();

        switch (option8) {
            case 8:
                System.out.println("""

1.Type of view
2.Memory status

""");
                break;
            
        }

//        int messages=input.nextInt();
        switch (phonemenu) {
            case 2:
                System.out.println("""

       1.Write Messages
       2.Inbox
       3.Outbox
       4.Picture Messages
       5.Templates
       6.Smileys
       7.Message settings
       8.Info service
       9.Voice mailbox number
       10.Service command editor.
       Select option 7 to view more options
""");
                break;
            default:
                System.out.println("Invalid option!");
        
}
        int messagesettings = input.nextInt();
        switch (messagesettings) {
            case 7:
                System.out.println("""

       1.Set ^2
       2.Common ^6 

       Select option 1 to view more options
       Select option 2 to view more options
""");
                break;
            
        }

        int set = input.nextInt();
        switch (set) {
            case 1:
                System.out.println("""

       1.Message centre number
       2.Messages sent as
       3.Message validity

""");
                break;
            
        }

        int common = input.nextInt();
        switch (common) {
            case 2:
                System.out.println("""

       1.Delivery reports
       2.Reply via same center
       3.Character support

""");
                break;
           
        }

//        int chat = input.nextInt();
        switch (phonemenu) {
            case 3:
                System.out.println("Type a message");
                break;
            
        }

//        int callregister = input.nextInt();
        switch (phonemenu) {
            case 4:
                System.out.println("""

       1.Missed calls
       2.Received numbers
       3.Dialled numbers
       4.Erase recent call lists
       5.Show call duration
       6.Show call lists
       7.Call cost settings
       8.Prepaid credit

      Select option 5 to see more options
      Select option 6 to see more options
      Select option 7 to see more options

""");
                break;
            
        }

        int showcall = input.nextInt();
        switch (showcall) {
            case 5:
                System.out.println("""
       1.Last call duration
       2.All calls' duration
       3.Received calls' duration
       4.Dialled calls' duration
       5.Clear Timers
""");
                break;
            
        }

        int showcallcost = input.nextInt();
        switch (showcallcost) {
            case 6:
                System.out.println("""
       1.Last call cost
       2.All calls's cost
       3.Clear counters
""");
                break;
           
        }

        int callcost = input.nextInt();
        switch (callcost) {
            case 7:
                System.out.println("""
       1.Call cost limit
       2.Show costs in
""");
                break;
            default:
                System.out.println("Invalid option!!");
        }

        int Tones = input.nextInt();
        switch (Tones) {
            case 5:
                System.out.println("""
       1.Ringing Tone
       2.Ringing Volume
       3.Incoming call alert
       4.Composer
       5.Message alert tone
       6.Keypad tone
       7.Warning and game tones
       8.Vibrating alert
       9.Screen saver
""");
                break;
            default:
                System.out.println("Invalid option!!");
        }

        int settings = input.nextInt();
        switch (settings) {
            case 6:
                System.out.println("""
       1.Call Settings
       2.Phone Settings
       3.Security Settings
       4.Restore Factory Settings

       Select option 1 to view more options
       Select option 2 to view more options
       Select option 3 to view more options
""");
                break;
            default:
                System.out.println("Invalid option!!");
        }

        int callsettings = input.nextInt();
        switch (callsettings) {
            case 1:
                System.out.println("""
       1.Automatic Redial
       2.Speed dialling
       3.Call waiting options
       4.Own number sending
       5.Phone line in use
       6.Automatic answer^1
""");
                break;
            default:
                System.out.println("Invalid option!!");
        }

        int phonesettings = input.nextInt();
        switch (phonesettings) {
            case 2:
                System.out.println("""
       1.Language
       2.Cell info display
       3.Welcome note
       4.Network selection
       5.Lights^2
       6.Confirm SIM service actions
""");
                break;
            default:
                System.out.println("Invalid option!!");
        }

        int securitysettings = input.nextInt();
        switch (securitysettings) {
            case 3:
                System.out.println("""
       1.PIN Code request
       2.Call barring service
       3.Fixed dialling
       4.Closed user group
       5.Phone security
       6.Change access codes
""");
                break;
            
        }

        int calldivert = input.nextInt();
        switch (calldivert) {
            case 7:
                System.out.println("See diverted calls here");
                break;
           
        }

        int games = input.nextInt();
        switch (games) {
            case 8:
                System.out.println("Play games here");
                break;
            
        }

        int calculator = input.nextInt();
        switch (calculator) {
            case 9:
                System.out.println("press a number");
                break;
            
        }

        int reminder = input.nextInt();
        switch (reminder) {
            case 10:
                System.out.println("set a reminder");
                break;
            
        }

        int clock = input.nextInt();
        switch (clock) {
            case 11:
                System.out.println("""
       1.Alarm clock
       2.Clock settings
       3.Date setting
       4.Stopwatch
       5.Countdown timer
       6.Auto update of date and timer
""");
                break;
           
        }

        int profiles = input.nextInt();
        switch (profiles) {
            case 12:
    System.out.println("set a reminder");
                break;
           
        }

        int simservices=input.nextInt();
        switch (simservices){
            case 13:
 System.out.println("Sim one");
                break;
            
        }
        }
       }


