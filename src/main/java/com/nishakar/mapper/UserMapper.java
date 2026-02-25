package com.nishakar.mapper;

import com.nishakar.records.UserRecords;
import com.nishakar.entity.Users;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Mapper(componentModel = "spring")
public interface UserMapper {

    Users userRecordToUser(UserRecords userRecords);

    UserRecords userToUserRecord(Users users);

    List<Users> userRecordsToUsers(List<UserRecords> userRecords);

    List<UserRecords> usersToUserRecords(List<Users> users);
}
