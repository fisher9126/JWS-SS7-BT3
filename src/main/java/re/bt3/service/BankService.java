package re.bt3.service;

import org.springframework.stereotype.Service;
import re.bt3.model.RequiresOTP;

@Service
public class BankService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {

        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {

        return "Chuyển khoản thành công tới " + toUser;
    }

    // Không cần OTP
    public String getBalance() {

        return "Số dư hiện tại: 100 triệu";
    }
}