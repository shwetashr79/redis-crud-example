package com.redis.api.com.Controller;

import com.redis.api.com.dao.UserDao;
import com.redis.api.com.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserDao userDao;

    @GetMapping("/{userId}")
    public User getUser(@PathVariable String userId){
        return userDao.get(userId);
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        user.setUserid(UUID.randomUUID().toString());
        return userDao.save(user);
    }

    @GetMapping
    public Map<Object,Object> getAll(){
        return userDao.findAll();
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable String userId){
        userDao.delete(userId);
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable String userId,@RequestBody User user){
        return userDao.update(userId,user);
    }

    @GetMapping("/list")
    public List<User> getDataInList(){
        Map<Object,Object> all = userDao.findAll();
        Collection<Object> values = all.values();
        List<User> collect = values.stream().map(value->(User)value).collect(Collectors.toList());
        return collect;
    }

    @PatchMapping("/{userid}")
    public User patchUser(@PathVariable String userid, @RequestBody User user){
         return userDao.patch(userid,user);
    }
}
