import java.util.Scanner;

public class ATMMachineVTwo {
    public static void main(String[] args) {
        Scanner card = new Scanner(System.in);

        do {
            // THIS IS WHERE THE ATM CARD WILL BE INSERTED INTO THE ATM SYSTEM, SINCE WE CANNOT ENTER A CARD, WE USE AN INTEGER INPUT AS THE CARD
            System.out.println("Enter your card :");
            String a = card.nextLine();


            //INTEGER INPUTS 1,2,3,4 ARE VALID ATM CARDS IN THE ATM SYSTEM. 5,6 ARE BLACKLISTED CARDS(LINE 394). EVERY OTHER INT INPUT WILL TELL USER TO CONTACT BANK (LINE 397)
            if (a.equals("1")|| a.equals("2") || a.equals("3") || a.equals("4")) {
                System.out.println("Card details are being processed.....");
                String p;
                int i, o;
                float balance;

                /*THESE ARE THE BANK ACCOUNTS OF THE RESPECTIVE ATM CARD HOLDERS OF THE ATM SYSTEM. THINK OF IT LIKE A RECORD IN A DATABASE. BECAUSE WE CANT USE
                DATABASE TO DO THIS PROJECT,WE RELY ON SWITCH CASES TO BE OUR RECORDS*/

                switch (a) {

                    /*SWITCH CASE 1 IS MR SAMAN'S ACCOUNT*/
                    case "1":
                        i = 3;
                        balance = 1000;

                        do {
                            // USER NEEDS TO ENTER THE PIN NUMBER HERE TO ACCESS SERVICES. USER HAS 3 CHANCES TO ENTER CORRECT PIN.
                            // IF HE FAILS TO ENTER CORRECT PIN, HIS CARD WILL BE BLOCKED WITH A MESSAGE. IF USER PRESS C THE SYSTEM WILL EXIT
                            if (i == 0) {
                                System.out.println("Too many attempts. Please contact the bank for further information");
                                System.exit(0);
                            }
                            System.out.println("Enter Correct PIN. You have " + (i) + " Chances\nIf you want to exit, press C");
                            p = card.nextLine();
                            if (p.equals("C") || p.equals("c")) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            i--;
                        } while (!p.equals("0001"));

                        do {
                            // AFTER ENTERING CORRECT PIN, USER CAN NOW ACCESS THE SERVICES
                            System.out.println("Welcome to Z Bank - Mr Saman Gunarathne.\nChoose from the below services\nDeposit - 1\nWithdraw - 2\nCheck Balance - 3\nExit - 4");
                            o = card.nextInt();
                            card.nextLine();
                            i++;
                            // IF USER PRESS 4, THE SYSTEM WILL EXIT
                            if (o == 4) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }
                            switch (o) {

                                //WHEN USER PRESS 1, HE WILL BE PROMPT TO DEPOSIT MONEY. ONLY MULTIPLES OF 100'S CAN BE DEPOSITED.

                                case 1:
                                    float da;

                                    do {
                                        System.out.println("Enter Amount to be deposited:\nPlease kindly note that the machine will only take multiples of 100.\nTo exit , press 0");
                                        da = card.nextFloat();

                                        //IF USER PRESS 0, SYSTEM WILL EXIT
                                        if (da == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }


                                    } while (da % 100 != 0);
                                    balance = balance + da;
                                    System.out.println("Transaction Successful.\nAccount Balance :" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;

                                    //WHEN USER PRESS 2, USER WILL BE PROMPT TO WITHDRAW MONEY.ONLY MULTIPLES OF 100 CAN BE WITHDRAWN AND BALANCE NEEDS TO BE HIGHER THAN WITHDRAW AMOUNT

                                case 2:
                                    float wa;


                                    do {
                                        System.out.println("Enter amount to be withdrawn.\nIf system keeps reprompting check whether balance amount is more than withdraw amount\nPlease note only multiples of 100 can be withdrawn.\nTo exit , press 0");
                                        wa = card.nextFloat();

                                        // IF HE PRESS 0, SYSTEM WILL EXIT
                                        if (wa == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }

                                    } while ((balance < wa) || (wa % 100 != 0));
                                    balance = balance - wa;

                                    //WHEN WITHDRAW REQUIREMENTS ARE MET, THE WITHDRAW WILL BE DONE.
                                    // CASH NOTES WILL BE DISPENSED ACCORDING TO BELOW FORMULA FOR MAXIMUM EFFICIENCY
                                    System.out.println("Transaction Successful.\nPlease collect your cash notes." +
                                            "Notes are as follows - \n" +
                                            "5000 Notes -" + (int)wa / 5000 +
                                            "\n1000 Notes -" + (int)(wa % 5000) / 1000 +
                                            "\n500 Notes -" + (int)((wa % 5000) % 1000) / 500 +
                                            "\n100 Notes -" + (int)(((wa % 5000) % 1000) % 500) / 100
                                            + "\nAccount balance:" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;

                                    //WHEN USER PRESS 3, USER CAN CHECK BANK BALANCE
                                case 3:

                                    System.out.println("Account balance : " + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;


                            }


                            // THIS IS THE END OF CASE 1 = MR SAMAN'S ACCOUNT RECORD.
                        } while (true);


                        //THIS IS CASE 2, MR PIYAL'S BANK ACCOUNT RECORD. THE OPTIONS FOR HIM WILL BE SAME AS CASE 1 MR SAMAN'S (DEPOSIT,WITHDRAW,CHECK BALANCE AND EXIT)
                    case "2":

                        i = 3;
                        balance = 3000;

                        do {

                            if (i == 0) {
                                System.out.println("Too many attempts. Please contact the bank for further information");
                                System.exit(0);
                            }
                            System.out.println("Enter Correct PIN. You have " + (i) + " Chances\nIf you want to exit, press C");
                            p = card.nextLine();
                            if (p.equals("C") || p.equals("c")) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            i = i - 1;
                        } while (!p.equals("0002"));

                        do {

                            System.out.println("Welcome to Z Bank - Mr Piyal Wijesiri.\nChoose from the below services\nDeposit - 1\nWithdraw - 2\nCheck Balance - 3\nExit - 4");
                            o = card.nextInt();
                            card.nextLine();
                            if (o == 4) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            switch (o) {

                                case 1:
                                    float da;

                                    do {
                                        System.out.println("Enter Amount to be deposited:\nPlease kindly note that the machine will only take multiples of 100.\nTo exit , press 0");
                                        da = card.nextFloat();
                                        if (da == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }
                                        ;


                                    } while (da % 100 != 0);
                                    balance = balance + da;
                                    System.out.println("Transaction Successful.\nAccount Balance :" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;

                                case 2:
                                    float wa;

                                    do {
                                        System.out.println("Enter amount to be withdrawn.\nIf system keeps reprompting check whether balance amount is more than withdraw amount\nPlease note only multiples of 100 can be withdrawn.\nTo exit , press 0");
                                        wa = card.nextFloat();
                                        if (wa == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }

                                    } while ((balance < wa) || (wa % 100 != 0));
                                    balance = balance - wa;
                                    System.out.println("Transaction Successful.\nPlease collect your cash notes." +
                                            "Notes are as follows - \n" +
                                            "5000 Notes -" + (int)wa / 5000 +
                                            "\n1000 Notes -" + (int)(wa % 5000) / 1000 +
                                            "\n500 Notes -" + (int)((wa % 5000) % 1000) / 500 +
                                            "\n100 Notes -" + (int)(((wa % 5000) % 1000) % 500) / 100
                                            + "\nAccount balance:" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;
                                case 3:

                                    System.out.println("Account balance : " + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;


                            }


                            //END OF CASE 2 , MY PIYAL'S RECORD
                        } while (true);

                        //THIS IS CASE 3, MR KASUN'S BANK ACCOUNT RECORD. THE OPTIONS FOR HIM WILL BE SAME AS CASE 1 MR SAMAN'S (DEPOSIT,WITHDRAW,CHECK BALANCE AND EXIT)
                    case "3":

                        i = 3;
                        balance = 4500;

                        do {

                            if (i == 0) {
                                System.out.println("Too many attempts. Please contact the bank for further information");
                                System.exit(0);
                            }
                            System.out.println("Enter Correct PIN. You have " + (i) + " Chances\nIf you want to exit, press C");
                            p = card.nextLine();
                            if (p.equals("C") || p.equals("c")) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }



                            i = i - 1;
                        } while (!p.equals("0003"));

                        do {

                            System.out.println("Welcome to Z Bank - Mr Kasun Perera.\nChoose from the below services\nDeposit - 1\nWithdraw - 2\nCheck Balance - 3\nExit - 4");
                            o = card.nextInt();
                            card.nextLine();
                            if (o == 4) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            switch (o) {

                                case 1:
                                    float da;

                                    do {
                                        System.out.println("Enter Amount to be deposited:\nPlease kindly note that the machine will only take multiples of 100.\nTo exit , press 0");
                                        da = card.nextFloat();
                                        if (da == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }
                                        ;


                                    } while (da % 100 != 0);
                                    balance = balance + da;
                                    System.out.println("Transaction Successful.\nAccount Balance :" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;
                                case 2:
                                    float wa;

                                    do {
                                        System.out.println("Enter amount to be withdrawn.\nIf system keeps reprompting check whether balance amount is more than withdraw amount\nPlease note only multiples of 100 can be withdrawn.\nTo exit , press 0");
                                        wa = card.nextFloat();
                                        if (wa == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }

                                    } while ((balance < wa) || (wa % 100 != 0));
                                    balance = balance - wa;
                                    System.out.println("Transaction Successful.\nPlease collect your cash notes." +
                                            "Notes are as follows - \n" +
                                            "5000 Notes -" + (int)wa / 5000 +
                                            "\n1000 Notes -" + (int)(wa % 5000) / 1000 +
                                            "\n500 Notes -" + (int)((wa % 5000) % 1000) / 500 +
                                            "\n100 Notes -" + (int)(((wa % 5000) % 1000) % 500) / 100
                                            + "\nAccount balance:" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;
                                case 3:

                                    System.out.println("Account balance : " + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;


                            }


                            //END OF CASE 3 MR KASUN'S RECORD
                        } while (true);

                        //THIS IS CASE 4, MR JEHAN'S BANK ACCOUNT RECORD. THE OPTIONS FOR HIM WILL BE SAME AS CASE 1 MR SAMAN'S (DEPOSIT,WITHDRAW,CHECK BALANCE AND EXIT)

                    case "4":

                        i = 3;
                        balance = 7500;

                        do {

                            if (i == 0) {
                                System.out.println("Too many attempts. Please contact the bank for further information");
                                System.exit(0);

                            }
                            System.out.println("Enter Correct PIN. You have " + (i) + " Chances\nIf you want to exit, press C");
                            p = card.nextLine();
                            if (p.equals("C") || p.equals("c")) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            i = i - 1;
                        } while (!p.equals("0004"));

                        do {

                            System.out.println("Welcome to Z Bank - Mr Jehan Fernando.\nChoose from the below services\nDeposit - 1\nWithdraw - 2\nCheck Balance - 3\nExit - 4");
                            o = card.nextInt();
                            p = card.nextLine();
                            if (o == 4) {
                                System.out.println("Thank you for banking with us. Have a nice day");
                                System.exit(0);
                            }

                            switch (o) {

                                case 1:
                                    float da;

                                    do {
                                        System.out.println("Enter Amount to be deposited:\nPlease kindly note that the machine will only take multiples of 100.\nTo exit , press 0");
                                        da = card.nextFloat();
                                        if (da == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }
                                        ;


                                    } while (da % 100 != 0);
                                    balance = balance + da;
                                    System.out.println("Transaction Successful.\nAccount Balance :" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;
                                case 2:
                                    float wa;

                                    do {
                                        System.out.println("Enter amount to be withdrawn.\nIf system keeps reprompting check whether balance amount is more than withdraw amount\nPlease note only multiples of 100 can be withdrawn.\nTo exit , press 0");
                                        wa = card.nextFloat();
                                        if (wa == 0F) {
                                            System.out.println("Thank you for banking with us. Have a nice day");
                                            System.exit(0);
                                        }

                                    } while ((balance < wa) || (wa % 100 != 0));
                                    balance = balance - wa;
                                    System.out.println("Transaction Successful.\nPlease collect your cash notes." +
                                            "Notes are as follows - \n" +
                                            "5000 Notes -" + (int)wa / 5000 +
                                            "\n1000 Notes -" + (int)(wa % 5000) / 1000 +
                                            "\n500 Notes -" + (int)((wa % 5000) % 1000) / 500 +
                                            "\n100 Notes -" + (int)(((wa % 5000) % 1000) % 500) / 100
                                            + "\nAccount balance:" + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");
                                    break;
                                case 3:

                                    System.out.println("Account balance : " + balance + "\n");
                                    System.out.println("Thank you for banking with us." +
                                            "\nIf you want to use this ATM further, Please select from the below options." +
                                            "\nThank You");

                                    break;


                            }

                            //END OF CASE 4 MR JEHAN'S RECORD
                        } while (true);


                }


            } else if (a.equals("5") || a.equals("6")) {
                System.out.println("Card is blocked, Please visit the nearest branch for further information");
            } else {
                System.out.println("Card cannot be read.\nPlease contact the bank for more information.\nThank You have a Nice Day!!");
            }
        } while (true);
    }
}