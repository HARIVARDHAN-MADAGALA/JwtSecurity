package com.example.jwtsecurity.practise;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    //get All

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    //add user

    public User createUser(UserDto userDto){

        return userRepository.save( new User( userDto.getName(), userDto.getAge(), userDto.getCity()));
    }

    // update

    public User updateUser(Long id, UserDto userDto){

        User user = getUserById(id);
        user.setName(userDto.getName());
        user.setAge(userDto.getAge());
        user.setCity(userDto.getCity());
        return userRepository.save(user);
    }

    // get user by id
    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not Found" + id));
    }

    // delete user by id

    public void deleteUserById(Long id){

        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }

        userRepository.deleteById(id);
    }
}
