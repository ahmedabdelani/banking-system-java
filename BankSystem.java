import java.util.Scanner;
import java.util.InputMismatchException;

public class BankSystem {
    private static Scanner input = new Scanner(System.in);
    private BankAccount head = null;

    public static void main(String[] args) {
        BankSystem system = new BankSystem();
        system.runProgram();
    }


    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("That is not a number. Try again.");
            }
        }
    }


    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = input.nextDouble();
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("That is not a number. Try again.");
            }
        }
    }

    private static String readWord(String prompt) {
        System.out.print(prompt);
        return input.next();
    }

    public void runProgram() {
        printWelcomeMessage();

        int mainChoice = 0;
        while (mainChoice != 3) {
            printMainMenu();
            mainChoice = readInt("Choice: ");

            if (mainChoice == 1) {
                head = new BankAccount(head, head);
                head.runAccountMenu();
            } else if (mainChoice == 2) {
                if (head == null) {
                    System.out.println("There are no accounts yet.");
                } else {
                    searchSystem(head);
                }
            } else if (mainChoice == 3) {
                System.out.println("Program closed. Goodbye.");
            } else {
                System.out.println("That choice is not on the menu. Try again.");
            }
        }
    }

    private void printWelcomeMessage() {
        System.out.println("Welcome to Future Egypt Islamic Bank.");
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("Bank System - Future Egypt");
        System.out.println("1) Create new account");
        System.out.println("2) Search and access account");
        System.out.println("3) Exit program");
    }

    public void searchSystem(BankAccount current) {
        System.out.println();
        System.out.println("Search account");
        System.out.println("1) By ID");
        System.out.println("2) By name");
        int searchChoice = readInt("Choice: ");

        BankAccount found = null;

        if (searchChoice == 1) {
            int searchId = readInt("Enter ID: ");
            found = findById(current, searchId);
        } else if (searchChoice == 2) {
            String searchName = readWord("Enter name: ");
            found = findByName(current, searchName);
        }

        if (found != null) {
            found.runAccountMenu();
        } else {
            System.out.println("Account not found.");
        }
    }

    public BankAccount findById(BankAccount node, int id) {
        if (node == null) {
            return null;
        }
        if (node.getId() == id) {
            return node;
        }
        return findById(node.nextAccount, id);
    }

    public BankAccount findByName(BankAccount node, String name) {
        if (node == null) {
            return null;
        }
        if (node.getName().equalsIgnoreCase(name)) {
            return node;
        }
        return findByName(node.nextAccount, name);
    }

    public static class BankAccount {
        private static int idCounter = 1000;

        private final double MAX_DEPOSIT = 20000.0;
        private final double MAX_WITHDRAW = 10000.0;

        private String name;
        private int id;
        private double balance;
        private int password;

        public BankAccount nextAccount;
        private BankAccount rootHead;

        public BankAccount(BankAccount previous, BankAccount root) {
            this.nextAccount = previous;
            this.rootHead = (root == null) ? this : root;
            this.id = ++idCounter;

            System.out.println();
            System.out.println("New account, ID " + id);
            this.name = readWord("Name: ");
            this.password = readInt("4-digit password: ");
            this.balance = 0.0;

            System.out.println("Account created.");
        }

        private void printAccountMenu() {
            System.out.println();
            System.out.println("Account menu - " + name + " (ID " + id + ")");
            System.out.println("1) Deposit");
            System.out.println("2) Withdrawal");
            System.out.println("3) Balance inquiry (5 EGP fee)");
            System.out.println("4) Show account details");
            System.out.println("5) Search another account");
            System.out.println("6) Back to main menu");
            System.out.println("7) Exit program");
        }

        public void runAccountMenu() {
            int choice = 0;
            while (choice != 6) {
                printAccountMenu();
                choice = readInt("Choice: ");

                if (choice == 7) {
                    System.exit(0);
                }
                if (choice == 6) {
                    break;
                }
                if (choice == 5) {
                    new BankSystem().searchSystem(this.rootHead);
                    continue;
                }

                handleTransaction(choice);
            }
        }

        private void handleTransaction(int choice) {
            int enteredPassword = readInt("Enter password: ");
            if (enteredPassword != password) {
                System.out.println("Wrong password.");
                return;
            }

            if (choice == 1) {
                double amount = readDouble("Deposit amount: ");
                if (amount <= 0) {
                    System.out.println("The amount must be more than zero.");
                } else if (amount > MAX_DEPOSIT) {
                    System.out.println("The maximum deposit in one transaction is " + MAX_DEPOSIT + " EGP.");
                } else {
                    balance += amount;
                    System.out.println("Deposit done. Balance: " + balance + " EGP.");
                }
            } else if (choice == 2) {
                double amount = readDouble("Withdrawal amount: ");
                if (amount <= 0) {
                    System.out.println("The amount must be more than zero.");
                } else if (amount > MAX_WITHDRAW) {
                    System.out.println("The maximum withdrawal in one transaction is " + MAX_WITHDRAW + " EGP.");
                } else if (amount > balance) {
                    System.out.println("Not enough balance.");
                } else {
                    balance -= amount;
                    System.out.println("Withdrawal done. Balance: " + balance + " EGP.");
                }
            } else if (choice == 3) {
                if (balance >= 5) {
                    balance -= 5;
                    System.out.println("Balance: " + balance + " EGP after the 5 EGP fee.");
                } else {
                    System.out.println("Not enough balance to pay the 5 EGP inquiry fee.");
                }
            } else if (choice == 4) {
                display();
            } else {
                System.out.println("That choice is not on the menu.");
            }
        }

        public void display() {
            System.out.println();
            System.out.println("Account details");
            System.out.println("Name: " + name);
            System.out.println("ID: " + id);
            System.out.println("Balance: " + balance + " EGP");
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }
}
