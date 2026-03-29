package com.model.test.java;

/**
 * DataLoader Class Test by: Oluwanifemi Maiorano
 */
import java.time.LocalDate;
import org.junit.test;

import com.model.*;

import java.util.ArrayList;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class DataLoaderTest {

    private ArrayList<User> userList = UserList.getInstance().getUserList();
    private ArrayList<Question> questionList = QuestionList.getInstance().getAllQuestions();

    /**
     * Method that will clear, add, and write to the JSON file a small user list
     * before each test for consistent results.
     */
    @Before
    public void setUp() {

        userList.clear(); //clear the user list before each test

        userList.add(new User(null, "JMoneyUpDaBlick", "jmoney", "jblick@gmail.com",
                LocalDate.of(2006, 4, 17), Roles.STUDENT, 15));

        userList.add(new User(null, "fiveguysdabesh", "5ive", "5iveguyth@gmail.com",
                LocalDate.of(2005, 11, 30), Roles.STUDENT, 200));

        DataWriter.saveUsers(); //write this small user lisdt to file so that we can test loading.

        userList = DataLoader.getUsers();

        //Questions and their sections for testing
        questionList.clear();

        ArrayList<Section> sections = new ArrayList<>();
        ArrayList<Section> sections1 = new ArrayList<>();

        sections.add(new Section("Section 1", "This is the first section", null));
        sections1.add(new Section("Section 2", "This is the second section", null));

        Question q1 = new Question("JMoneyUpDaBlick", "dataloader is so hard", "i cant understand dataloader someone help me pls",
                Category.Other, Language.JAVA, GoalTime.FIVE_MINUTES, Difficulty.CHALLENGING, "me", false, Course.CSCE240, null, sections);

        questionList.add(q1);

        Question q2 = new Question("fiveguysdabesh", "dude i rlly love 5 guys", "yea i just love 5 guys so much",
                Category.Other, Language.HTML, GoalTime.TEN_MINUTES, Difficulty.HARD, "me", false, Course.CSCE240, null, sections1);
        questionList.add(q2);

        questionList = DataLoader.getQuestions();

        //Add Solutions to the questions for testing
        ArrayList<Section> solSections = new ArrayList<>();
        ArrayList<Section> solSections1 = new ArrayList<>();
        solSections.add(new Section("Solution Section 1", "This is the first section of the solution", null));
        solSections1.add(new Section("Solution Section 2", "This is the second section of the solution", null));

        ArrayList<Solution> solutions = new ArrayList<>();
        solutions.add(new Solution("This is a solution", "fiveguysdabesh",
                Language.PYTHON, Difficulty.HARD, "image.png", 4.5, solSections));

        ArrayList<Solution> solutions1 = new ArrayList<>();
        solutions1.add(new Solution("This is another solution", "JMoneyUpDaBlick",
                Language.PYTHON, Difficulty.HARD, "2ndimage.png", 4.5, solSections1));

        q1.addSolution(solutions.get(0));
        q2.addSolution(solutions1.get(0));

        DataWriter.saveQuestions();
        questionList = DataLoader.getQuestions(); //now get the solutions n stuff we just added

        //Add Comments to Question
        ArrayList<Comment> comments = new ArrayList<>();
        comments.add(new Comment("This is a comment", "fiveguysdabesh", 4.0));

        q1.addComment(comments.get(0));

        ArrayList<Comment> comments1 = new ArrayList<>();

        comments1.add(new Comment("This is another comment", "JMoneyUpDaBlick", 5.0));

        q2.addComment(comments1.get(0));

        DataWriter.saveQuestions();
        questionList = DataLoader.getQuestions(); //now get the comments n stuff we just added

        //Add Comments to Solutions
        ArrayList<Comment> solComments = new ArrayList<>();
        solComments.add(new Comment("This is a comment on a solution", "fiveguysdabesh", 4.0));

        solutions.get(0).addComment(solComments.get(0));

        ArrayList<Comment> solComments1 = new ArrayList<>();

        solComments1.add(new Comment("This is another comment on a solution", "JMoneyUpDaBlick", 5.0));

        solutions1.get(0).addComment(solComments1.get(0));

        DataWriter.saveQuestions();
        questionList = DataLoader.getQuestions(); //now get the comments added by solutions.
    }

    @After

    public void clearUp() {
        userList.clear(); //clear the user list after each test to prevent interference between tests.
        DataWriter.saveUsers();

        questionList.clear();
    }

    @Test
    public void testGetUsersEmpty() {
        //ensure that the data were loading in isn't empty (this is literally just a sanity check.. we wouldnt havae made it this far if this was an issue)
        assertFalse(userList.isEmpty());
    }

    @Test
    public void testGetUsersNull() {
        //clear the user list and write to file so that we can test loading an empty list.
        userList.clear();
        DataWriter.saveUsers();

        //load the users from file and check that the list is empty.
        userList = DataLoader.getUsers();
        assertTrue(userList.isEmpty());
    }

    @Test
    public void testUserName() {

        //load the users from file and check that the usernames are correct.
        assertEquals("JMoneyUpDaBlick", userList.get(0).getUsername()); //should be true
        assertEquals("fiveguysdabesh", userList.get(1).getUsername()); //should be true
    }

    @Test
    public void testUserPassword() {

        //load the users from file and check that the passwords are correct.
        assertEquals("jmoney", userList.get(0).getPassword()); //should be true
        assertEquals("5ive", userList.get(1).getPassword()); //should be true

    }

    @Test
    public void testUserEmail() {
        assertEquals("jblick@gmail.com", userList.get(0).getEmail());
        assertEquals("5iveguyth@gmail.com", userList.get(1).getEmail());

    }

    @Test
    public void testUserDOB() {
        assertEquals(LocalDate.of(2006, 4, 17), userList.get(0).getDOB());
        assertEquals(LocalDate.of(2005, 11, 30), userList.get(1).getDOB());
    }

    @Test
    public void testUserRole() {
        assertEquals(Roles.STUDENT, userList.get(0).getRole());
        assertEquals(Roles.STUDENT, userList.get(1).getRole());
    }

    @Test
    public void testUserStreak() {
        assertEquals(15, userList.get(0).getStreak());
        assertEquals(200, userList.get(1).getStreak());

    }

    @Test
    public void testUserFavoriteQuestions() {
        assertNotNull(userList.get(0).getFavoriteQuestions());
        assertNotNull(userList.get(1).getFavoriteQuestions());
    }

    //--Question Testing (attributes mainly)
    @Test
    public void testQuestionsEmpty() {

        questionList = DataLoader.getQuestions();
        assertFalse(questionList.isEmpty()); //sanity check
    }

    @Test
    public void testQuestionsNull() {
        questionList.clear();
        DataWriter.saveQuestions();

        questionList = DataLoader.getQuestions();
        assertTrue(questionList.isEmpty());
    }

    @Test
    public void testQuestionTitle() {
        assertEquals("dataloader is so hard", questionList.get(0).getTitle());
        assertEquals("dude i rlly love 5 guys", questionList.get(1).getTitle());

    }

    @Test
    public void testQuestionDescription() {
        assertEquals("i cant understand dataloader someone help me pls", questionList.get(0).getDescription());
        assertEquals("yea i just love 5 guys so much", questionList.get(1).getDescription());
    }

    @Test
    public void testQuestionCategory() {
        assertEquals(Category.Other, questionList.get(0).getCategory());
        assertEquals(Category.Other, questionList.get(1).getCategory());
    }

    @Test
    public void testQuestionLanguage() {
        assertEquals(Language.JAVA, questionList.get(0).getLanguage());
        assertEquals(Language.HTML, questionList.get(1).getLanguage());
    }

    @Test
    public void testQuestionGoalTime() {
        assertEquals(GoalTime.FIVE_MINUTES, questionList.get(0).getGoalTime());
        assertEquals(GoalTime.TEN_MINUTES, questionList.get(1).getGoalTime());
    }

    @Test
    public void testQuestionDifficulty() {
        assertEquals(Difficulty.CHALLENGING, questionList.get(0).getDifficulty());
        assertEquals(Difficulty.HARD, questionList.get(1).getDifficulty());
    }

    @Test
    public void testQuestionSource() {
        assertEquals("me", questionList.get(0).getSource());
        assertEquals("me", questionList.get(1).getSource());
    }

    @Test
    public void testQuestionCourse() {
        assertEquals(Course.CSCE240, questionList.get(0).getCourse());
        assertEquals(Course.CSCE240, questionList.get(1).getCourse());
    }

    @Test
    public void testQuestionUUID() {
        assertNotNull(questionList.get(0).getID());
        assertNotNull(questionList.get(1).getID());
    }

    //--Question Section Testing
    @Test
    public void testQuestionSectionTitle() {
        assertEquals("Section 1", questionList.get(0).getSections().get(0).getTitle());
        assertEquals("Section 2", questionList.get(1).getSections().get(0).getTitle());
    }

    @Test
    public void testQuestionSectionDescription() {
        assertEquals("This is the first section", questionList.get(0).getSections().get(0).getDescription());
        assertEquals("This is the second section", questionList.get(1).getSections().get(0).getDescription());
    }

//--Question Solution Testing
    @Test
    public void testQuestionSolutionContent() {

        assertEquals("This is a solution", questionList.get(0).getSolutions().get(0).getContent());
        assertEquals("This is another solution", questionList.get(1).getSolutions().get(0).getContent());

    }

    @Test
    public void testQuestionSolutionUsername() {
        assertEquals("fiveguysdabesh", questionList.get(0).getSolutions().get(0).getUsername());
        assertEquals("JMoneyUpDaBlick", questionList.get(1).getSolutions().get(0).getUsername());
    }

    @Test
    public void testQuestionSolutionLanguage() {
        assertEquals(Language.PYTHON, questionList.get(0).getSolutions().get(0).getLanguage());
        assertEquals(Language.PYTHON, questionList.get(1).getSolutions().get(0).getLanguage());
    }

    @Test
    public void testQuestionSolutionDifficulty() {
        assertEquals(Difficulty.HARD, questionList.get(0).getSolutions().get(0).getDifficulty());
        assertEquals(Difficulty.HARD, questionList.get(1).getSolutions().get(0).getDifficulty());
    }

    @Test
    public void testQuestionSolutionRating() {
        assertEquals(4.5, questionList.get(0).getSolutions().get(0).getRating(), 0.001);
        assertEquals(4.5, questionList.get(1).getSolutions().get(0).getRating(), 0.001);
    }

//--Solution Section Testing
    @Test
    public void testQuestionSolutionSectionTitle() {
        assertEquals("Solution Section 1", questionList.get(0).getSolutions().get(0).getSections().get(0).getTitle());
        assertEquals("Solution Section 2", questionList.get(1).getSolutions().get(0).getSections().get(0).getTitle());
    }

    @Test
    public void testQuestionSolutionSectionDescription() {
        assertEquals("This is the first section of the solution", questionList.get(0).getSolutions().get(0).getSections().get(0).getDescription());
        assertEquals("This is the second section of the solution", questionList.get(1).getSolutions().get(0).getSections().get(0).getDescription());
    }

//--Solution Comment Testing
    @Test
    public void testSolutionComments() {
        assertEquals("This is a comment on a solution", questionList.get(0).getSolutions().get(0).getComments().get(0).getContent());
        assertEquals("This is another comment on a solution", questionList.get(1).getSolutions().get(0).getComments().get(0).getContent());
    }

//--Question Comment Testing
    @Test
    public void testQuestionCommentContent() {
        assertEquals("This is a comment", questionList.get(0).getComments().get(0).getContent());
        assertEquals("This is another comment", questionList.get(1).getComments().get(0).getContent());
    }

    @Test
    public void testQuestionCommentUsername() {
        assertEquals("fiveguysdabesh", questionList.get(0).getComments().get(0).getUsername());
        assertEquals("JMoneyUpDaBlick", questionList.get(1).getComments().get(0).getUsername());
    }

    @Test
    public void testQuestionCommentRating() {
        assertEquals(4.0, questionList.get(0).getComments().get(0).getRating(), 0.001);
        assertEquals(5.0, questionList.get(1).getComments().get(0).getRating(), 0.001);
    }

}
