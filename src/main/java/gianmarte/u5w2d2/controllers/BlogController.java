package gianmarte.u5w2d2.controllers;

import gianmarte.u5w2d2.entities.Blog;
import gianmarte.u5w2d2.payloads.NewBlogPayload;
import gianmarte.u5w2d2.services.UsersAndBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogs")
public class BlogController {
    private final UsersAndBlogService blogService;

    @Autowired
    public BlogController(UsersAndBlogService blogService){
        this.blogService = blogService;
    }

    @GetMapping
    public List<Blog> findAll() {
        return this.blogService.findAllBlogs();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Blog createBlog(@RequestBody NewBlogPayload payload){
        return this.blogService.saveBlog(payload);
    }
}
