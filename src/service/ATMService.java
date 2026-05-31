package service;

public class ATMService {

    private int balance = 1_000_000;
    private final int MIN_BALANCE = 50_000;

    public void withdraw(int amount) {

        // 1. Kiểm tra số tiền hợp lệ theo nghiệp vụ
        if (amount <= 0) {
            System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");
            return;
        }

        // 2. Kiểm tra vượt số dư
        if (amount > balance) {
            System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            return;
        }

        // 3. Kiểm tra số dư tối thiểu sau khi rút
        if (balance - amount < MIN_BALANCE) {
            System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            return;
        }

        // 4. Nếu hợp lệ → thực hiện rút tiền
        balance -= amount;

        System.out.println("Rút tiền thành công!");
        System.out.println("Số tiền đã rút: " + amount);
        System.out.println("Số dư còn lại: " + balance);
    }

    public int getBalance() {
        return balance;
    }
}
