package com.my.gamebackend.user;

import java.util.List;

public interface UserService {
    User getUserById(String userId);
    List<User> getAllUsers();
    boolean updateProfileImage(String userId, String profileImageUrl);
    boolean createUser(User user);
}
