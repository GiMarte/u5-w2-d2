package gianmarte.u5w2d2.services;

import gianmarte.u5w2d2.entities.Blog;
import gianmarte.u5w2d2.entities.User;
import gianmarte.u5w2d2.exceptions.NotFoundException;
import gianmarte.u5w2d2.payloads.NewBlogPayload;
import gianmarte.u5w2d2.payloads.NewUserPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class UsersAndBlogService {

    private List<User> usersDB = new ArrayList<>();
    private List<Blog> blogsDB = new ArrayList<>();

    public List<User> findAllUsers() {
        return this.usersDB;
    }
    public List<Blog> findAllBlogs() {
        return this.blogsDB;
    }

    public User saveUser(NewUserPayload payload) {

        User newUser = new User(payload.getName(), payload.getSurname(), payload.getEmail(), payload.getLocalDate(), payload.getAvatar());

        this.usersDB.add(newUser);

        log.info("L'utente {} è stato aggiunto correttamente", newUser.getId());

        return newUser;
    }
    public Blog saveBlog(NewBlogPayload payload) {

        Blog newBlog = new Blog(payload.getCategory(),payload.getTitle(),payload.getCover(),payload.getContent(),payload.getAvgTimeRead());

        this.blogsDB.add(newBlog);

        log.info("Il blog e' stato aggiunto: " + newBlog.getId() );

        return newBlog;
    }


    public User findById(long userId) {
        User utente = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) utente = user;
        }
        if (utente == null) throw new NotFoundException(userId);
        return utente;
    }

    public User findByIdAndUpdate(long userId, NewUserPayload payload) {
        User utente = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) {
                utente = user;
                utente.setName(payload.getName());
                utente.setSurname(payload.getSurname());
                utente.setEmail(payload.getEmail());
                utente.setLocalDate(payload.getLocalDate());
                utente.setAvatar(payload.getAvatar());
            }
        }
        if (utente == null) throw new NotFoundException(userId);
        return utente;
    }

    public void findByIdAndDelete(long userId) {
        User utente = null;
        for (User user : this.usersDB) {
            if (user.getId() == userId) utente = user;
        }
        if (utente == null) throw new NotFoundException(userId);
        this.usersDB.remove(utente);
    }

}