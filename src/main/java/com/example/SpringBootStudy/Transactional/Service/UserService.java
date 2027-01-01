package com.example.SpringBootStudy.Transactional.Service;

import com.example.SpringBootStudy.Transactional.Entity.User;
import com.example.SpringBootStudy.Transactional.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Transactional(propagation = Propagation.MANDATORY)
    public void debit(Long userId,Double amount){
        User user= userRepository.findById(userId).orElseThrow();
        user.setBalance(user.getBalance()-amount);
        userRepository.save(user);
    }

    public void credit(Long userId, Double amount){
        User user = userRepository.findById(userId).orElseThrow();
        user.setBalance(user.getBalance()+amount);
        userRepository.save(user);
    }
}


//Propogations :
/*
 Propagation.REQUIRES_NEW: always creates a new Transaction
 Propagation.MANDATORY : Joins existing transaction , else throws exception - means there should always be transaction present already
 */