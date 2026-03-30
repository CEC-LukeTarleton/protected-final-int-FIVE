package com.model;

import com.model.*;
import static org.junit.Assert.*;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;

/**
 * Test class for DataWriter. Tests the saveUsers() and saveQuestions() methods
 * to ensure data is properly serialized to JSON files.
 * @author Luke Tarleton
 */
public class DataWriterTest {
    private UserList userList;
    private QuestionList questionList;
    private File userFile;
    private File questionFile;

    @Before
    public void setUp() {
        // Get singleton instances
        userList = UserList.getInstance();
        questionList = QuestionList.getInstance();

        // Clear existing data to start fresh
        userList.clearUserList();
        questionList.clearQuestionList();

        // File references for verification
        userFile = new File("src/main/java/com/data/json/user.json");
        questionFile = new File("src/main/java/com/data/json/question.json");
    }

    @After
    public void tearDown() {
        userList.clearUserList();
        questionList.clearQuestionList();
    }

    @Test
    public void testSaveUsersCreatesFile() {
        // Add a test user
        UUID userId = UUID.randomUUID();
        User testUser = new User(userId, "testuser", "password123", "test@email.com", "12345678", LocalDate.of(2000, 1, 1), Roles.STUDENT, 0);
        userList.addUser(testUser);

        DataWriter.saveUsers();

        assertTrue("User file should exist after saveUsers()", userFile.exists());
    }

    @Test
    public void testSaveUsersSerialization() throws Exception {
        UUID userId = UUID.randomUUID();
        User testUser = new User(userId, "john_doe", "secure_pass", "john@example.com", "11223344", LocalDate.of(1998, 5, 15), Roles.STUDENT, 5);
        userList.addUser(testUser);

        DataWriter.saveUsers();

        JSONParser parser = new JSONParser();
        JSONArray usersArray = (JSONArray) parser.parse(new FileReader(userFile));

        assertTrue("Users array should not be empty", usersArray.size() > 0);

        JSONObject savedUser = (JSONObject) usersArray.get(0);
        assertEquals("Username should match", "john_doe", savedUser.get("username"));
        assertEquals("Password should match", "secure_pass", savedUser.get("password"));
        assertEquals("Email should match", "john@example.com", savedUser.get("email"));
        assertEquals("USCID should match", "11223344", savedUser.get("USCID"));
        assertEquals("Role should match", "STUDENT", savedUser.get("role"));
        assertEquals("Streak should match", 5L, savedUser.get("streak"));
    }

    @Test
    public void testSaveMultipleUsers() throws Exception {
        User user1 = new User(UUID.randomUUID(), "alice", "pass1", "alice@email.com", "10000001", LocalDate.of(2000, 1, 1), Roles.STUDENT, 0);
        User user2 = new User(UUID.randomUUID(), "bob", "pass2", "bob@email.com", "10000002", LocalDate.of(2001, 2, 2), Roles.ADMIN, 10);
        User user3 = new User(UUID.randomUUID(), "charlie", "pass3", "charlie@email.com", null, LocalDate.of(2002, 3, 3), Roles.INSTRUCTOR, 3);

        userList.addUser(user1);
        userList.addUser(user2);
        userList.addUser(user3);
        DataWriter.saveUsers();

        JSONParser parser = new JSONParser();
        JSONArray usersArray = (JSONArray) parser.parse(new FileReader(userFile));
        assertEquals("Should have 3 users saved", 3, usersArray.size());

        JSONObject saved1 = (JSONObject) usersArray.get(0);
        assertEquals("First user should be alice", "alice", saved1.get("username"));
        JSONObject saved2 = (JSONObject) usersArray.get(1);
        assertEquals("Second user should be bob", "bob", saved2.get("username"));
        JSONObject saved3 = (JSONObject) usersArray.get(2);
        assertEquals("Third user should be charlie", "charlie", saved3.get("username"));
    }

    @Test
    public void testSaveUsersEmptyList() throws Exception {
        DataWriter.saveUsers();

        JSONParser parser = new JSONParser();
        JSONArray usersArray = (JSONArray) parser.parse(new FileReader(userFile));

        assertEquals("Empty user list should result in empty JSON array", 0, usersArray.size());
    }

    // The following is tests for the SaveQuestions method

    @Test
    public void testSaveQuestionsCreatesFile() {
        // Add a test question
        User creator = new User(UUID.randomUUID(), "testcreator", "pass", "test@email.com", "12345678", LocalDate.of(2000, 1, 1), Roles.INSTRUCTOR, 0);
        userList.addUser(creator);

        ArrayList<Section> sections = new ArrayList<>();
        sections.add(new Section("Intro", "This is an introduction", null));

        Question testQuestion = new Question("testcreator", "Test Question", "Solve this problem", Category.ARRAYS, Language.JAVA, GoalTime.THIRTY_MINUTES, Difficulty.EASY, "LeetCode", true, Course.CSCE247, null);
        questionList.addQuestion(creator, "Test Question", "Solve this problem", Category.ARRAYS, Language.JAVA, Difficulty.EASY, GoalTime.THIRTY_MINUTES, true, "LeetCode", Course.CSCE247, sections);

        DataWriter.saveQuestions();

        assertTrue("Question file should exist after saveQuestions()", questionFile.exists());
    }

    @Test
    public void testSaveQuestionsSerialization() throws Exception {
        User creator = new User(UUID.randomUUID(), "testcreator", "pass", "test@email.com", "12345678", LocalDate.of(2000, 1, 1), Roles.INSTRUCTOR, 0);
        userList.addUser(creator);

        ArrayList<Section> sections = new ArrayList<>();
        sections.add(new Section("Problem Statement", "Find the sum of two numbers", "https://example.com/img.png"));

        questionList.addQuestion(creator, "Two Sum", "Given an array of integers, find two numbers that add up to a target", Category.ARRAYS, Language.JAVA, Difficulty.MEDIUM, GoalTime.FORTY_FIVE_MINUTES, true, "LeetCode", Course.CSCE247, sections);

        DataWriter.saveQuestions();

        JSONParser parser = new JSONParser();
        JSONArray questionsArray = (JSONArray) parser.parse(new FileReader(questionFile));

        assertTrue("Questions array should not be empty", questionsArray.size() > 0);

        JSONObject savedQuestion = (JSONObject) questionsArray.get(0);
        assertEquals("Title should match", "Two Sum", savedQuestion.get("title"));
        assertEquals("Username should match", "testcreator", savedQuestion.get("username"));
        assertEquals("Language should match", "JAVA", savedQuestion.get("language"));
        assertEquals("Difficulty should match", "MEDIUM", savedQuestion.get("difficulty"));
        assertEquals("Category should match", "ARRAYS", savedQuestion.get("category"));
        assertEquals("Course should match", "CSCE247", savedQuestion.get("course"));
    }

    @Test
    public void testSaveQuestionsWithSections() throws Exception {
        User creator = new User(UUID.randomUUID(), "instructor1", "pass", "instructor@email.com", "10000001", LocalDate.of(1990, 1, 1), Roles.INSTRUCTOR, 0);
        userList.addUser(creator);

        ArrayList<Section> sections = new ArrayList<>();
        sections.add(new Section("Section 1", "Content 1", "https://image1.png"));
        sections.add(new Section("Section 2", "Content 2", null));

        questionList.addQuestion(creator, "Multi-section Question", "A question with multiple sections", Category.STRINGS, Language.PYTHON, Difficulty.HARD, GoalTime.SIXTY_MINUTES, true, "HackerRank", Course.CSCE247, sections);

        DataWriter.saveQuestions();

        JSONParser parser = new JSONParser();
        JSONArray questionsArray = (JSONArray) parser.parse(new FileReader(questionFile));
        JSONObject savedQuestion = (JSONObject) questionsArray.get(0);
        JSONArray savedSections = (JSONArray) savedQuestion.get("sections");

        assertEquals("Should have 2 sections", 2, savedSections.size());
        JSONObject section1 = (JSONObject) savedSections.get(0);
        assertEquals("Section name should match", "Section 1", section1.get("sectionName"));
        assertEquals("Section content should match", "Content 1", section1.get("content"));
    }

    @Test
    public void testSaveQuestionsWithSolutions() throws Exception {
        User creator = new User(UUID.randomUUID(), "instructor2", "pass", "instructor2@email.com", "10000002", LocalDate.of(1990, 1, 1), Roles.INSTRUCTOR, 0);
        userList.addUser(creator);

        ArrayList<Section> sections = new ArrayList<>();
        Question question = new Question("instructor2", "Solution Test Question", "Test question for solutions", Category.TREES, Language.JAVA, GoalTime.THIRTY_MINUTES, Difficulty.EASY, "Custom", true, Course.CSCE247, null);
        questionList.addQuestion(creator, "Solution Test Question", "Test question for solutions", Category.TREES, Language.JAVA, Difficulty.EASY, GoalTime.THIRTY_MINUTES, true, "Custom", Course.CSCE247, sections);

        ArrayList<Question> questions = questionList.getQuestionList();
        if (questions.size() > 0) {
            Question q = questions.get(0);
            ArrayList<Section> sectionList = new ArrayList<>();
            Solution solution = new Solution("public int solve() { return 42; }", "instructor2", Language.JAVA, Difficulty.EASY, 5, sectionList);
            q.addSolution(solution);
        }

        DataWriter.saveQuestions();

        JSONParser parser = new JSONParser();
        JSONArray questionsArray = (JSONArray) parser.parse(new FileReader(questionFile));
        JSONObject savedQuestion = (JSONObject) questionsArray.get(0);
        JSONArray savedSolutions = (JSONArray) savedQuestion.get("solutions");

        assertTrue("Should have at least 1 solution", savedSolutions.size() > 0);
        JSONObject solution = (JSONObject) savedSolutions.get(0);
        assertEquals("Solution username should match", "instructor2", solution.get("username"));
        assertEquals("Solution language should match", "JAVA", solution.get("language"));
    }

    @Test
    public void testSaveQuestionsWithComments() throws Exception {
        User creator = new User(UUID.randomUUID(), "instructor3", "pass", "instructor3@email.com", "10000003", LocalDate.of(1990, 1, 1), Roles.INSTRUCTOR, 0);
        userList.addUser(creator);

        ArrayList<Section> sections = new ArrayList<>();
        questionList.addQuestion(creator, "Comment Test Question", "Question for testing comments", Category.GRAPHS, Language.CPP, Difficulty.MEDIUM, GoalTime.FORTY_FIVE_MINUTES, true, "Codeforces", Course.CSCE247, sections);

        // Get the question and add comments
        ArrayList<Question> questions = questionList.getQuestionList();
        if (questions.size() > 0) {
            Question q = questions.get(0);
            q.addComment(new Comment("instructor3", "Great question!", 4.5));
            q.addComment(new Comment("student1", "Too hard", 2.0));
        }

        DataWriter.saveQuestions();

        JSONParser parser = new JSONParser();
        JSONArray questionsArray = (JSONArray) parser.parse(new FileReader(questionFile));
        JSONObject savedQuestion = (JSONObject) questionsArray.get(0);
        JSONArray savedComments = (JSONArray) savedQuestion.get("comments");

        assertEquals("Should have 2 comments", 2, savedComments.size());
        JSONObject comment1 = (JSONObject) savedComments.get(0);
        assertEquals("Comment username should match", "instructor3", comment1.get("username"));
        assertEquals("Comment content should match", "Great question!", comment1.get("content"));
    }

    @Test
    public void testSaveQuestionsEmptyList() throws Exception {
        DataWriter.saveQuestions();

        JSONParser parser = new JSONParser();
        JSONArray questionsArray = (JSONArray) parser.parse(new FileReader(questionFile));

        assertEquals("Empty question list should result in empty JSON array", 0, questionsArray.size());
    }

    @Test
    public void testSaveUsersWithSpecialCharacters() throws Exception {
        User testUser = new User(UUID.randomUUID(), "user\"with\"quotes", "pass\\word", "test@email.com", "12345678", LocalDate.of(2000, 1, 1), Roles.STUDENT, 0);
        userList.addUser(testUser);

        DataWriter.saveUsers();

        JSONParser parser = new JSONParser();
        JSONArray usersArray = (JSONArray) parser.parse(new FileReader(userFile));
        JSONObject savedUser = (JSONObject) usersArray.get(0);

        assertEquals("Username with special characters should be preserved", "user\"with\"quotes", savedUser.get("username"));
    }
}
