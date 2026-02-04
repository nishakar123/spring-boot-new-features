package com.nishakar.service;

import com.nishakar.entity.Comments;
import com.nishakar.mapper.CommentsMapper;
import com.nishakar.records.CommentRecord;
import com.nishakar.records.CursorPageResponse;
import com.nishakar.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    private final JsonReaderService jsonReaderService;

    private final CommentsMapper commentsMapper;

    public Integer saveComment() throws IOException {
        log.info("CommentService -> saveComments !");
        final List<CommentRecord> commentRecords = jsonReaderService.readJsonFileUsingTypeReference();
        List<Comments> comments = commentsMapper.mapToCommentsList(commentRecords);
        return commentRepository.saveAll(comments).size();
    }

    public List<CommentRecord> findAllComments() {
        log.info("CommentService -> findAllComments !");
        List<Comments> comments = commentRepository.findAll();
        return commentsMapper.mapToCommentRecordsList(comments);
    }

    public List<CommentRecord> findPageByPage(int  pageNumber, int pageSize) {
        log.info("CommentService -> findPageByPage !");
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize);
        Page<Comments> page = commentRepository.findAll(pageable);
        return commentsMapper.mapToCommentRecordsList(page.getContent());
    }

    public List<CommentRecord> findPageSortedInOrder(int  pageNumber, int pageSize, String sortBy, String order) {
        log.info("CommentService -> findPageByPageSortByFieldsInOrder !");
        Sort sort;
        if(order.equalsIgnoreCase("ASC")){
            sort = Sort.by(Sort.Direction.ASC, sortBy);
        }else{
            sort = Sort.by(Sort.Direction.DESC, sortBy);
        }
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, sort);
        Page<Comments> page = commentRepository.findAll(pageable);
        return commentsMapper.mapToCommentRecordsList(page.getContent());
    }

    public List<CommentRecord> findPageSortedInOrderWithSearch(int  pageNumber, int pageSize, String sortBy, String order, String search) {
        log.info("CommentService -> findPageSortedInOrderWithSearch !");
        Sort sort;
        if(order.equalsIgnoreCase("ASC")){
            sort = Sort.by(Sort.Direction.ASC, sortBy);
        }else{
            sort = Sort.by(Sort.Direction.DESC, sortBy);
        }
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, sort);
        Page<Comments> page;
        if(Objects.nonNull(search)){
            page = commentRepository.findByName(search, pageable);
        }else{
            page = commentRepository.findAll(pageable);
        }
        return commentsMapper.mapToCommentRecordsList(page.getContent());
    }

    public CursorPageResponse<CommentRecord> keySetPaginationWithCursor(Long cursor, int pageSize) {
        log.info("CommentService -> keySetPagination !");
        // default page = 0, size = 10 [0-9]
        final PageRequest pageRequest = PageRequest.of(0, pageSize);
        //fetch next page records
        final List<Comments> nextPage = commentRepository.findNextPage(cursor, pageRequest);
        final List<CommentRecord> commentRecords = commentsMapper.mapToCommentRecordsList(nextPage);
        //check if we have more records
        boolean hasNextPage = commentRecords.size() == pageSize;
        //find the next cursor value
        Long nextCursor = hasNextPage ? commentRecords.getLast().getId() : null;

        return new CursorPageResponse<>(commentRecords, pageSize, nextCursor, hasNextPage);
    }



    /*
    * This method is to test the json file read in multiple way,
    *  we can use any one way to read and process the file
    * */
    /*public void readJsonFileMultipleWay() throws IOException {
        log.info("CommentService -> readJsonFileMultipleWay !");
        final List<CommentRecord> commentRecords = jsonReaderService.readJsonFileUsingTypeReference();
        log.info("readJsonFileUsingTypeReference commentRecords size : {} ", commentRecords.size());
        final List<CommentRecord> commentRecords1 = jsonReaderService.readJsonFileUsingCollectionType();
        log.info("readJsonFileUsingCollectionType commentRecords1 size : {} ", commentRecords1.size());
        //log.info("Post Construct at application startup load, size : {} ", jsonReaderService.getAllComments().size());
        final List<CommentRecord> commentRecords2 = jsonReaderService.readJsonFileUsingResourceLoader();
        log.info("readJsonFileUsingResourceLoader commentRecords2 size : {} ", commentRecords2.size());
    }*/

}
