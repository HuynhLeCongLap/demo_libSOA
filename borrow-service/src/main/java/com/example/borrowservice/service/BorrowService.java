package com.example.borrowservice.service;

import com.example.borrowservice.model.*;
import com.example.borrowservice.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    // Gọi user-service để kiểm tra user có tồn tại không
    public boolean isUserExists(Long userId) {
        try {
            ResponseEntity<UserClient> response = restTemplate.getForEntity(
                "http://localhost:8081/api/users/" + userId,
                UserClient.class
            );
            return response.getStatusCode() == HttpStatus.OK;
        } catch (Exception e) {
            return false; // Service down hoặc user không tồn tại
        }
    }

    // Gọi book-service để kiểm tra sách có tồn tại không
    public boolean isBookExists(Long bookId) {
        try {
            ResponseEntity<BookClient> response = restTemplate.getForEntity(
                "http://localhost:8082/api/books/" + bookId,
                BookClient.class
            );
            return response.getStatusCode() == HttpStatus.OK;
        } catch (Exception e) {
            return false;
        }
    }
    
    

    public List<Borrow> findAll() {
        return borrowRepository.findAll();
    }

    public Optional<Borrow> findById(Long id) {
        return borrowRepository.findById(id);
    }

    public Borrow save(Borrow borrow) {
        return borrowRepository.save(borrow);
    }

    public void deleteBorrow(Long id) {
        borrowRepository.deleteById(id);
    }
}