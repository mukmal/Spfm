package com.mukesh.spfm.service;

import com.mukesh.spfm.dto.FriendTransactionResponseDTO;
import com.mukesh.spfm.entity.Friend;
import com.mukesh.spfm.entity.FriendTransaction;
import com.mukesh.spfm.repository.FriendRepository;
import com.mukesh.spfm.repository.FriendTransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendService {

    private final FriendRepository friendRepository;
    private final FriendTransactionRepository transactionRepository;

    public FriendService(FriendRepository friendRepository,
                         FriendTransactionRepository transactionRepository) {
        this.friendRepository = friendRepository;
        this.transactionRepository = transactionRepository;
    }

    // Add friend
    public Friend addFriend(Friend friend) {
        return friendRepository.save(friend);
    }

    // Get all friends of user
    public List<Friend> getFriends(Long userId) {
        return friendRepository.findByUserId(userId);
    }

    // Add transaction
    public FriendTransaction addTransaction(FriendTransaction transaction) {
        return transactionRepository.save(transaction);
    }

    // Get transactions of a specific friend
    public List<FriendTransaction> getTransactionsByFriend(Long friendId) {
        return transactionRepository.findByFriendId(friendId);
    }

    // Get all transactions with friend name (DTO)
    public List<FriendTransactionResponseDTO> getAllTransactions(Long userId) {
        return transactionRepository.getAllTransactions(userId);
    }
}