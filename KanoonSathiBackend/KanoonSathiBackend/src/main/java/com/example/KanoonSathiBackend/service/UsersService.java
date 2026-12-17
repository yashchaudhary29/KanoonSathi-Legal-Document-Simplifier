package com.example.KanoonSathiBackend.service;

import org.springframework.stereotype.Service;
import com.example.KanoonSathiBackend.model.Users;
import com.example.KanoonSathiBackend.repository.UsersRepository;
import java.util.List;

@Service
public class UsersService {

    private UsersRepository usersRepository;


    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public void saveUser(Users user) {
        usersRepository.save(user);
    }

    public Users getUserById(Long id)throws Exception {
        return usersRepository.findById(id)
        .orElseThrow(() -> new Exception("User not found with id: " + id));
    }

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public List<Users> getUsersByEmail(String email) throws Exception {
        List<Users> users = usersRepository.findByEmail(email);
        if (users.isEmpty()) {
            throw new Exception("Users not found with email: " + email);
        }
        return users;
    }

    public void deleteUser(Long id) {
        usersRepository.deleteById(id);
    }

    public Users loginUser(String email, String password) throws Exception {
        List<Users> users = usersRepository.findByEmail(email);
        if (users.isEmpty()) {
            throw new Exception("User not found with email: " + email);
        }
        Users user = users.get(0);
        // Note: Production mein BCryptPasswordEncoder use karein
        if (!user.getPassword().equals(password)) {
            throw new Exception("Invalid password");
        }
        return user;
    }
}
