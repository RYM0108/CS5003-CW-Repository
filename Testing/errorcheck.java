import java.util.Scanner;

public class errorcheck {
    Scanner scanner = new Scanner(System.in);
    public String check_menu(String value)
    {        
        while(true)
        {
            try
                {
                    if(Integer.parseInt(value) > 7 || Integer.parseInt(value) < 1)
                    {
                        System.out.print("| - Please Insert a Number Between 1 and 7. - |\n: ");
                    }
                    else
                    {
                        break;
                    }
                }
            catch(Exception e)
                {
                    System.out.print("| - Please Insert a Number Between 1 and 7. - |\n: ");
                }
            value = scanner.nextLine();
            System.out.print("\n\n");
        }

        return value;
    }

    
    public String check_account(String value)
    {       
        while(true)
        {
            try
            {
                if(Integer.parseInt(value) < 100)
                {
                    System.out.print("| - Accounts Start From The Number 100. - |\n: ");
                }
                else
                {
                    break;
                }
            }
            catch(Exception e)
            {
                System.out.print("| - Accounts Start From The Number 100. - |\n: ");
            }
            value = scanner.nextLine();
            System.out.print("\n\n");
        }

        return value;
    }
     
    public String check_menu_update(String value)
    {        
        while(true)
            {
                try
                {
                    if(Integer.parseInt(value) < 1 || Integer.parseInt(value) > 4)
                    {
                        System.out.print("| - Please Insert a Number Between 1 and 4. - |\n: ");
                    }
                    else
                    {
                        break;
                    }
                }
                catch(Exception e)
                {
                    System.out.print("| - Please Insert a Number Between 1 and 4. - |\n: ");
                }
                value = scanner.nextLine();
                System.out.print("\n\n");
            }

        return value;
        }

    
    public String check_write(String value)
    {        
        while(true)
            {
                try
                {
                    if(Integer.parseInt(value) < 0 || Integer.parseInt(value) > 1)
                    {
                        System.out.print("| - Please Insert either Number 0 or 1. - |\n: ");
                    }
                    else
                    {
                        break;
                    }
                }
                catch(Exception e)
                {
                    System.out.print("| - Please Inserta either Number 0 or 1. - |\n: ");
                }
                value = scanner.nextLine();
                System.out.print("\n\n");
            }

        return value;
        }

    
    public Double check_amount_withdraw(int check)
    {  
        double balance;      
        while (true) {
            if(check == 1)
                System.out.print("Insert amount to transfer: ");
            else
                System.out.print("Insert amount to withdraw: ");
            String input = scanner.nextLine(); 
            if (input.matches("\\d+(\\.\\d{1,2})?")) {
                balance = Double.parseDouble(input);
                break;
            }
            System.out.println("Invalid balance! Enter a positive number (e.g., 200.00).");
        }

        return balance;
        }

    
    public Double check_amount_deposit()
    {  
        double balance;      
        while (true) {
            System.out.print("Insert amount to deposit: ");
            String input = scanner.nextLine();
            if (input.matches("\\d+(\\.\\d{1,2})?")) {
                balance = Double.parseDouble(input);
                break;
            }
            System.out.println("Invalid balance! Enter a positive number (e.g., 200.00).");
        }

        return balance;
        }
}
