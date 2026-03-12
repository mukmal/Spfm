package com.mukesh.spfm.repository;

import com.mukesh.spfm.dto.FriendTransactionResponseDTO;
import com.mukesh.spfm.entity.FriendTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FriendTransactionRepository extends JpaRepository<FriendTransaction, Long> {

    List<FriendTransaction> findByFriendId(Long friendId);

    @Query("""
SELECT new com.mukesh.spfm.dto.FriendTransactionResponseDTO(
    ft.id,
    f.name,
    ft.amount,
    ft.paidAmount,
    ft.type,
    ft.dueDate
)
FROM FriendTransaction ft
JOIN Friend f ON ft.friendId = f.id
WHERE f.userId = :userId
""")
List<FriendTransactionResponseDTO> getAllTransactions(Long userId);

}