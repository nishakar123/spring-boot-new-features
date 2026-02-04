package com.nishakar.controller;

import com.nishakar.records.CommentRecord;
import com.nishakar.records.CursorPageResponse;
import com.nishakar.service.CommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/load/json")
    public Integer loadJsonFile() throws IOException {
        log.info("CommentController -> loadJsonFile !");
        return commentService.saveComment();
    }

    @GetMapping("/find/all")
    public List<CommentRecord> findAllComments() {
        log.info("CommentController -> findAllComments !");
        return commentService.findAllComments();
    }

    @GetMapping("/find/page")
    public List<CommentRecord> findCommentsPageByPage(@RequestParam(required = false, defaultValue = "1") int pageNo,
                                                      @RequestParam(required = false, defaultValue = "10") int pageSize) {
        log.info("CommentController -> findCommentsPageByPage !");
        return commentService.findPageByPage(pageNo, pageSize);
    }

    @GetMapping("/find/page/sorted/order")
    public List<CommentRecord> findPageSortedInOrder(@RequestParam(required = false, defaultValue = "1") int pageNo,
                                                     @RequestParam(required = false, defaultValue = "10") int pageSize,
                                                     @RequestParam(required = false, defaultValue = "id") String sortBy,
                                                     @RequestParam(required = false, defaultValue = "ASC") String order){
        log.info("CommentController -> findPageSortedInOrder !");
        return commentService.findPageSortedInOrder(pageNo, pageSize, sortBy, order);
    }

    @GetMapping("/find/page/sorted/order/search")
    public List<CommentRecord> findPageSortedInOrderWithSearch(@RequestParam(required = false, defaultValue = "1") int pageNo,
                                                               @RequestParam(required = false, defaultValue = "10") int pageSize,
                                                               @RequestParam(required = false, defaultValue = "id") String sortBy,
                                                               @RequestParam(required = false, defaultValue = "ASC") String order,
                                                               @RequestParam(required = false) String search){
        log.info("CommentController -> findPageSortedInOrderWithSearch !");
        return commentService.findPageSortedInOrderWithSearch(pageNo, pageSize, sortBy, order, search);
    }

    @GetMapping("/find/page/cursor")
    public CursorPageResponse<CommentRecord> findPageWithCursor(@RequestParam(required = false) Long cursor,
                                                                @RequestParam(required = false, defaultValue = "10") int pageSize){
        log.info("CommentController -> findPageWithCursor !");
        return commentService.keySetPaginationWithCursor(cursor, pageSize);
    }
}
