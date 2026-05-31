//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import service.ATMService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMService atm = new ATMService();

        while (true) {
            System.out.println("\n===== ATM =====");
            System.out.println("Số dư hiện tại: " + atm.getBalance());
            System.out.print("Nhập số tiền muốn rút (hoặc nhập -1 để thoát): ");

            try {
                String input = sc.nextLine();

                if (input.equals("-1")) {
                    System.out.println("Thoát chương trình!");
                    break;
                }

                int amount = Integer.parseInt(input);

                atm.withdraw(amount);

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
            }
        }

        sc.close();
    }
}