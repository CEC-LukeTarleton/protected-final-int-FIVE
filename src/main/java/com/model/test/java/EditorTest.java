package com.model.test.java;
/**
 * Editor Tested by Austin Harrelson
 */

import java.util.ArrayList;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.model.Category;
import com.model.Course;
import com.model.Difficulty;
import com.model.Editor;
import com.model.GoalTime;
import com.model.Language;
import com.model.Question;
import com.model.QuestionList;
import com.model.Roles;


public class EditorTest {
    
    @Test
    public void TestEditorConstructor() {
        Editor editor = new Editor("testUser", "test@email.com");

        assertEquals("testUser", editor.getUsername());
        assertEquals("test@email.com", editor.getEmail());
        assertEquals(Roles.EDITOR, editor.getRole());
        assertNotNull(editor.getGenUUID());
        assertFalse(editor.isAdmin());
        assertTrue(editor.isEditor());
    }

    @Test
    public void testEditorAddQuestion() {
        Editor editor = new Editor("EditorUser", "Ediotr@test.com");

        QuestionList list = QuestionList.getInstance();

        Question q = list.addQuestion(editor, "test title", "test description", Category.Algorithms,
                                            Language.PYTHON, Difficulty.CHALLENGING, GoalTime.FIFTEEN_MINUTES,
                                            true, "source", Course.CSCE247, new ArrayList<>());
        assertNotNull(q);
        assertTrue(list.getQuestionList().contains(q));
    }

    @Test
    public void testEditQuestion() {
        Editor editor = new Editor("EditorUser", "Ediotr@test.com");

        Question q = new Question("user", "title", "decription",
                                    Category.Classes, Language.JAVA, GoalTime.FIFTEEN_MINUTES,
                                    Difficulty.EASY, "source", true, null,
                                    UUID.randomUUID(), null);
        editor.editQuestion(q);
        assertNotNull(q);
    }

    @Test
    public void testRemoveQuestion() {
        Editor editor = new Editor("EditorUser", "Ediotr@test.com");

        QuestionList list = QuestionList.getInstance();

        Question q = list.addQuestion(editor, "Remove test", "test description", Category.Algorithms,
                                            Language.PYTHON, Difficulty.CHALLENGING, GoalTime.FIFTEEN_MINUTES,
                                            true, "source", Course.CSCE247, new ArrayList<>());
        list.removeQuestion(q, editor);
        assertFalse(list.getQuestionList().contains(q));
    }

    @Test
    public void testeEditorRemoveNull() {
        Editor editor = new Editor("editoruser","editor@testemail.com");

        editor.removeQuestion(null);
        assertTrue(true);
    }
}
