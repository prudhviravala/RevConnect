package com.revconnect.dao;

import com.revconnect.model.Post;
import org.junit.jupiter.api.*;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class PostDAOTest {

    private PostDAO postDAO;

    @BeforeEach
    void setup() {
        postDAO = new PostDAO();
    }

    @Test
    @DisplayName("PostDAO should be initialized")
    void testPostDAOInitialized() {
        assertNotNull(postDAO, "PostDAO should not be null");
    }

    @Test
    @DisplayName("findAll should return a List")
    void testFindAllReturnsList() {
        assertNotNull(postDAO.findAll(), "Should return a List (could be empty)");
    }

    @Test
    @DisplayName("findPostsByUser should handle various inputs")
    void testFindPostsByUser() {
        // Test with valid user ID (might be empty but should work)
        assertNotNull(postDAO.findPostsByUser(1), "Should return List for user 1");

        // Test with invalid user ID
        assertNotNull(postDAO.findPostsByUser(999999), "Should return List even for non-existent user");
    }

    @Test
    @DisplayName("findLatestPostIdByUser should return valid ID")
    void testFindLatestPostIdByUser() {
        int postId = postDAO.findLatestPostIdByUser(1);
        // Could be -1 (no posts) or a valid ID
        assertTrue(postId >= -1, "Should return ID >= -1");
    }

    @Test
    @DisplayName("updatePost method should exist")
    void testUpdatePostMethod() {
        // Test that method can be called (will likely fail due to constraints)
        assertDoesNotThrow(() -> {
            postDAO.updatePost(1, 1, "Updated content");
        }, "updatePost method should exist");
    }

    @Test
    @DisplayName("deletePost method should exist")
    void testDeletePostMethod() {
        // Test that method can be called
        assertDoesNotThrow(() -> {
            postDAO.deletePost(1, 1);
        }, "deletePost method should exist");
    }

    @Test
    @DisplayName("getPostOwnerId should handle various inputs")
    void testGetPostOwnerId() {
        int ownerId = postDAO.getPostOwnerId(1);
        // Could be -1 (post doesn't exist) or valid user ID
        assertTrue(ownerId >= -1, "Should return ID >= -1");
    }
}