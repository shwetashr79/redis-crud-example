package com.redis.api.com.dao;


import com.redis.api.com.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserDao {

    @Autowired
    private RedisTemplate<String,Object> redisTemplate;
    private static final String KEY = "User";

    //to save data
    public User save(User user){
        redisTemplate.opsForHash().put(KEY,user.getUserid(), user);
        return user;
    }

   //to return object
    public User get(String userId){
        return (User) redisTemplate.opsForHash().get(KEY,userId);
    }

    //findAll
    public Map<Object,Object> findAll(){
        return redisTemplate.opsForHash().entries(KEY);
    }

    //delete
    public void delete(String userId){
        redisTemplate.opsForHash().delete(KEY,userId);
    }

    //Update
    public User update(String userId, User user){
        user.setUserid(userId);  // important
        redisTemplate.opsForHash().put(KEY,userId, user);
         return user;
    }

    public User patch(String userId, User user){
        User existing = (User) redisTemplate.opsForHash().get(KEY,userId);

        if(existing == null){
            throw new RuntimeException("User not found");
        }

        if(user.getName()!=null) existing.setName(user.getName());
        if(user.getEmail()!=null) existing.setEmail(user.getEmail());
        if(user.getPhone()!=null) existing.setPhone(user.getPhone());

        //it should never change
        existing.setUserid(userId);

        //save back
        redisTemplate.opsForHash().put(KEY,userId,existing);
        return existing;
    }
}
