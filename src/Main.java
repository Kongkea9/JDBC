import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CrudOperation operation = new CrudOperation();
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("""
                    ==== 📚Book Library ====
                    1. ➕Add book
                    2. 🔍Find book by title
                    3. ✏️Update book by id
                    4. 🗑️Delete book by id
                    5. 📘List all books
                    0. ↩️Exit program""");
            try{
            System.out.print("\uD83D\uDC49 Enter an option : ");
            int op = Integer.parseInt(scanner.nextLine());

            if (op == 0)
            {
                System.out.println("\uD83D\uDC4B\uD83C\uDFFB Exiting...");
                break;
            }

                switch (op){
                    case 1 -> operation.createBook();
                    case 2 -> operation.findByTitle();
                    case 3 -> operation.updateById();
                    case 4 -> operation.deleteById();
                    case 5 -> operation.listAllBooks();
                    default -> System.out.println("⛔Invalid option!!!");
                }
            }catch (SQLException | NumberFormatException e){
                System.out.println("\uD83D\uDEA8 Error " + e.getMessage());
            }

        }
    }


}









