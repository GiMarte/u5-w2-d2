package gianmarte.u5w2d2.services;

import gianmarte.u5w2d2.entities.User;
import gianmarte.u5w2d2.exceptions.NotFoundException;
import gianmarte.u5w2d2.payloads.NewUserPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class UsersService {

    private List<User> usersDB = new ArrayList<>();

    public List<User> findAll() {
        return this.usersDB;
    }

    public User saveUser(NewUserPayload payload) {

        User newUser = new User(payload.getName(), payload.getSurname(), payload.getEmail(), payload.getLocalDate(), payload.getAvatar());

        this.usersDB.add(newUser);

        log.info("L'utente {} è stato aggiunto correttamente", newUser.getId());

        return newUser;
    }

    public User findById(long userId) {
        User found = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) found = user;
        }
        if (found == null) throw new NotFoundException(userId);
        return found;
    }

    public User findByIdAndUpdate(long userId, NewUserPayload payload) {
        User found = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) {
                found = user;
                found.setName(payload.getName());
                found.setSurname(payload.getSurname());
                found.setEmail(payload.getEmail());
                found.setLocalDate(payload.getLocalDate());
                found.setAvatar(payload.getAvatar());
            }
        }
        if (found == null) throw new NotFoundException(userId);
        return found;
    }

    public void findByIdAndDelete(long userId) {
        User found = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) found = user;
        }
        if (found == null) throw new NotFoundException(userId);
        this.usersDB.remove(found);
    }

}