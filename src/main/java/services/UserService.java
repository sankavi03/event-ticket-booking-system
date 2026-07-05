package services;

import models.User;
import utils.Persistence;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private final List<User> users = new ArrayList<>();

    public UserService() {
        List<User> loaded = Persistence.loadUsers();
        if (!loaded.isEmpty()) users.addAll(loaded);
    }

    public void addUser(User u) { 
        users.add(u); 
        Persistence.saveUsers(users);
    }

    public Optional<User> findByName(String name) {
        return users.stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<User> listUsers() { 
        return new ArrayList<>(users); 
    }
}