package com.nishakar.mapper;

import com.nishakar.entity.Comments;
import com.nishakar.records.CommentRecord;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Mapper(componentModel = "spring")
public interface CommentsMapper {

    List<Comments> mapToCommentsList(List<CommentRecord> commentRecords);

    List<CommentRecord> mapToCommentRecordsList(List<Comments> comments);
}
