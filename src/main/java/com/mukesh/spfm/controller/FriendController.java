package com.mukesh.spfm.controller;

import com.mukesh.spfm.dto.FriendTransactionResponseDTO;
import com.mukesh.spfm.entity.Friend;
import com.mukesh.spfm.entity.FriendTransaction;
import com.mukesh.spfm.service.FriendService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendController {

    private final FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    @PostMapping
    public Friend addFriend(@RequestBody Friend friend) {
        return friendService.addFriend(friend);
    }

    @GetMapping("/{userId}")
    public List<Friend> getFriends(@PathVariable Long userId) {
        return friendService.getFriends(userId);
    }

    @PostMapping("/transaction")
    public FriendTransaction addTransaction(@RequestBody FriendTransaction transaction) {
        return friendService.addTransaction(transaction);
    }

    //  ADD THIS METHOD
    @GetMapping("/transactions/{userId}")
public List<FriendTransactionResponseDTO> getTransactions(@PathVariable Long userId) {
    return friendService.getAllTransactions(userId);
}

}