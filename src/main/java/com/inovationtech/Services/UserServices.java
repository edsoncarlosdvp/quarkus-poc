package com.inovationtech.Services;

import java.util.List;
import java.util.UUID;

import com.inovationtech.Entity.UserEntity;
import com.inovationtech.Exceptions.UserNotFoundException;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UserServices {
  
  public UserEntity createUser(UserEntity userEntity) {
    UserEntity.persist(userEntity);
    return userEntity;
  }

  public List<UserEntity> findAll(Integer page, Integer pageSize) {
    return UserEntity.findAll().page(page, pageSize).list();
  }

  public UserEntity findById(UUID Id) {
    return (UserEntity) UserEntity.findByIdOptional(Id)
      .orElseThrow(() -> new UserNotFoundException());
  }

  public UserEntity updateUser(UUID id, UserEntity userEntity) {
    var user = findById(id);
    user.userName = userEntity.userName;
    user.persist();
    return user;
  }

  public void deleteUserById(UUID id) {
    var user = findById(id);
    user.delete();
  }
}
