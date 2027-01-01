package com.example.SpringBootStudy.Transactional.Controller;

import com.example.SpringBootStudy.Transactional.Service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WalletController {

    @Autowired
    private WalletService walletService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long senderId,@RequestParam Long receiverId,@RequestParam Double amount){
        try{
            walletService.transfer(senderId, receiverId ,amount);
        }catch(Exception e){
            return "transfer failed:" + e.getMessage();
        }
        return "transfer completed.";
    }

}
