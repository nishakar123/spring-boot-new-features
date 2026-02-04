package com.nishakar.mapper;

import com.nishakar.records.UserRecords;
import com.nishakar.entity.Users;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Mapper(componentModel = "spring")
public interface UserMapper {

    Users mapFromUserDTOtoUsers(UserRecords userRecords);

    UserRecords userToUserDTO(Users users);

    List<Users> mapFromUserDTOtoUsers(List<UserRecords> userRecords);

    List<UserRecords> usersToUserDTOs(List<Users> users);
}
