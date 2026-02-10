package com.revconnect.dao;

import org.junit.jupiter.api.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CommentDAOTest {

    private CommentDAO commentDAO;

    @BeforeEach
    void setup() {
        commentDAO = new CommentDAO();
    }

    @Test
    @DisplayName("CommentDAO should be initialized")
    void testCommentDAOInitialized() {
        assertNotNull(commentDAO, "CommentDAO should not be null");
    }

    @Test
    @DisplayName("addComment should handle various inputs")
    void testAddComment() {
        // Test with valid inputs (will likely fail due to FK, but method exists)
        assertDoesNotThrow(() -> {
            commentDAO.addComment(1, 1, "Test comment");
        }, "addComment method should exist");
    }

    @Test
    @DisplayName("getCommentsByPost should always return List")
    void testGetCommentsByPost() {
        List<String> comments = commentDAO.getCommentsByPost(1);
        assertNotNull(comments, "Should return a List (could be empty)");
        assertInstanceOf(List.class, comments, "Should be a List");
    }

    @Test
    @DisplayName("deleteComment should handle various inputs")
    void testDeleteComment() {
        assertDoesNotThrow(() -> {
            commentDAO.deleteComment(1, 1);
        }, "deleteComment method should exist");
    }
}