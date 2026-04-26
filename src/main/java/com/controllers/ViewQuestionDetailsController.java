package com.controllers;

import java.io.IOException;
import java.util.ArrayList;

import com.model.Comment;
import com.model.DataWriter;
import com.model.Difficulty;
import com.model.Question;
import com.model.QuestionApplication;
import com.model.Section;
import com.techhelp.App;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class ViewQuestionDetailsController {

    @FXML
    private FlowPane tagContainer;

    @FXML
    private javafx.scene.layout.VBox commentContainer;

    @FXML
    private Button btnDashBoard;

    @FXML
    private Button btn_addSolution;

    @FXML
    private Button btn_addQuestion;

    @FXML
    private Button btn_allQuestions;

    @FXML
    private Button btnlogout;

    @FXML
    private Label commentTextLabel;

    @FXML
    private Label dateLabel;

    @FXML
    private Button detailsBtn;

    @FXML
    private Label difficultyTag;

    @FXML
    private Text errorMessage;

    @FXML
    private Label likesLabel;

    @FXML
    private Text questionDescription;

    @FXML
    private Label questionTitleLabel;

    @FXML
    private Label questionUsername;

    @FXML
    private Button repliesButton;

    @FXML
    private Button replyButton;

    @FXML
    private Pane rootPane;

    @FXML
    private Pane solutionCardPane;

    @FXML
    private Button solutionsBtn;

    @FXML
    private ImageView submitComment;

    @FXML
    private Label tag1;

    @FXML
    private Label tag2;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField writeAComment;

    @FXML
    void goToAddSolution(ActionEvent event) throws IOException {
        App.setRoot("addSolution");
    }

    @FXML
    public void goToProfile(ActionEvent event) throws IOException {
        App.setRoot("userInfo");
    }

    @FXML
    void goToLogin(ActionEvent event) throws IOException {
        App.setRoot("login");
    }

    @FXML
    void goToViewSolution(ActionEvent event) throws IOException {
        App.setRoot("viewSolution");

    }

    @FXML
    void addComment(MouseEvent event) {
        String commentContent = writeAComment.getText();
        String username = QuestionApplication.getInstance().getCurrentUser().getUsername();

        if (commentContent == null || commentContent.trim().isEmpty()) {
            errorMessage.setVisible(true);
            return;
        }

        errorMessage.setVisible(false); // hide error

        Comment comment = new Comment(username, commentContent, 0.0);

        Question currentQuestion = QuestionApplication.getInstance().getCurrentQuestion();
        currentQuestion.addComment(comment);

        writeAComment.clear(); // clean input

        setUpComment(currentQuestion);
    }

    @FXML
    void goToAddQuestion(ActionEvent event) throws IOException {
        App.setRoot("addQuestion");

    }

    @FXML
    void goToAllQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");

    }

    @FXML
    void goToDashboard(ActionEvent event) throws IOException {
        App.setRoot("Dashboard");

    }

    @FXML
    void goToSolutions(ActionEvent event) throws IOException {
        App.setRoot("viewQuestionsSolutions");
    }

    @FXML
    public void initialize() {

        Question q = QuestionApplication.getInstance().getCurrentQuestion();

        if (q != null) {
            errorMessage.setVisible(false);
            setUpQuestion(q);
            setUpComment(q);

        }
    }

    @FXML
    void setUpQuestion(Question q) {

        questionTitleLabel.setText(q.getTitle());
        questionUsername.setText("by " + q.getUsername());
        questionUsername.setText("by " + q.getUsername());

        questionUsername.setStyle("-fx-text-fill: #B0B5D3;");
        questionUsername.setFont(
                javafx.scene.text.Font.font(
                        questionUsername.getFont().getFamily(),
                        javafx.scene.text.FontPosture.ITALIC,
                        12
                )
        );
        StringBuilder fullText = new StringBuilder();

// main description first
        fullText.append(q.getDescription()).append("\n\n");

// sections
        for (Section s : q.getSections()) {
            fullText.append(s.getTitle()).append(":\n");
            fullText.append(s.getDescription()).append("\n\n");
        }

        questionDescription.setText(fullText.toString());
        styleDifficulty(difficultyTag, q.getDifficulty());

        ArrayList<String> tags = q.getTags();

        tagContainer.getChildren().clear();

        for (String tag : q.getTags()) {
            Label label = new Label(tag);

            label.setStyle(
                    "-fx-background-color: #4A90E2;"
                    + "-fx-text-fill: white;"
                    + "-fx-padding: 4 10;"
                    + "-fx-background-radius: 12;"
                    + "-fx-font-size: 22;"
            );

            tagContainer.getChildren().add(label);
            tagContainer.setHgap(8);
            tagContainer.setVgap(8);
        }

    }

    @FXML
    void setUpComment(Question q) {

        commentContainer.getChildren().clear();

        for (Comment c : q.getComments()) {

            VBox card = new VBox();
            card.setSpacing(8);
            card.setStyle(
                    "-fx-background-color: #2A2E45;"
                    + "-fx-padding: 10;"
                    + "-fx-background-radius: 10;"
            );

            Label user = new Label(c.getUsername());
            user.setStyle("-fx-text-fill: #B0B5D3; -fx-font-style: italic;");

            Label content = new Label(c.getContent());
            content.setStyle("-fx-text-fill: white; -fx-font-size: 14;");

            //like system
            ImageView likeIcon = new ImageView(
                    new javafx.scene.image.Image(
                            getClass().getResourceAsStream("/com/techhelp/images/ThumbsUp.png") // adjust path if needed
                    )
            );

            likeIcon.setFitWidth(16);
            likeIcon.setFitHeight(16);
            likeIcon.setStyle("-fx-cursor: hand;");

            Label likes = new Label(String.valueOf(c.getUpvotes()));
            likes.setStyle("-fx-text-fill: #888;");

            //click behavior
            likeIcon.setOnMouseClicked(e -> {
                c.upvote(); // update model
                likes.setText(String.valueOf(c.getUpvotes())); // update UI
            });

            //hover? hopefully works
            likeIcon.setOnMouseEntered(e -> likeIcon.setOpacity(0.7));
            likeIcon.setOnMouseExited(e -> likeIcon.setOpacity(1.0));

            HBox likeBox = new HBox(5, likeIcon, likes);

            //buttons
            Button replyBtn = new Button("Reply");
            Button viewRepliesBtn = new Button("View Replies");

            HBox actions = new HBox(10, replyBtn, viewRepliesBtn);

            //replies container
            VBox repliesBox = new VBox();
            repliesBox.setSpacing(5);
            repliesBox.setVisible(false);
            repliesBox.setStyle("-fx-padding: 5 0 0 15;");

            //view replies
            viewRepliesBtn.setOnAction(e -> {
                if (repliesBox.isVisible()) {
                    repliesBox.setVisible(false);
                    viewRepliesBtn.setText("View Replies");
                } else {
                    repliesBox.setVisible(true);
                    viewRepliesBtn.setText("Hide Replies");

                    repliesBox.getChildren().clear();

                    for (Comment reply : c.getReplies()) {
                        Label replyLabel = new Label(
                                reply.getUsername() + ": " + reply.getContent()
                        );

                        replyLabel.setStyle(
                                "-fx-text-fill: white;"
                                + "-fx-background-color: ##8C00FF33;"
                                + "-fx-padding: 5 8;"
                                + "-fx-background-radius: 8;"
                        );

                        repliesBox.getChildren().add(replyLabel);
                    }
                }
            });

            //reply functionality
            replyBtn.setOnAction(e -> {

                TextField replyField = new TextField();
                replyField.setPromptText("Write a reply...");

                Button submitReply = new Button("Post");

                HBox replyInput = new HBox(5, replyField, submitReply);

                card.getChildren().add(replyInput);

                submitReply.setOnAction(ev -> {
                    String text = replyField.getText();

                    if (!text.isEmpty()) {
                        String username = QuestionApplication.getInstance()
                                .getCurrentUser().getUsername();

                        Comment newReply = new Comment(username, text, 0.0);
                        c.getReplies().add(newReply);

                        setUpComment(q); //refresh to show new comments
                    }
                });
            });

            //finalize "card"
            card.getChildren().addAll(user, content, likeBox, actions, repliesBox);

            commentContainer.getChildren().add(card);

            DataWriter.saveQuestions();
            DataWriter.saveUsers();
        }
    }

    private void styleDifficulty(Label label, Difficulty diff) {

        label.setText(diff.toString());

        switch (diff) {
            case EASY:
                label.setStyle(
                        "-fx-background-color: #18BE97;"
                        + "-fx-text-fill: white;"
                        + "-fx-padding: 4 10;"
                        + "-fx-background-radius: 12;"
                        + "-fx-font-size: 22;"
                );
                break;

            case CHALLENGING:
                label.setStyle(
                        "-fx-background-color: #E19C00;"
                        + "-fx-text-fill: white;"
                        + "-fx-padding: 4 10;"
                        + "-fx-background-radius: 12;"
                        + "-fx-font-size: 22;"
                );
                break;

            case HARD:
                label.setStyle(
                        "-fx-background-color: #CF0E52;"
                        + "-fx-text-fill: white;"
                        + "-fx-padding: 4 10;"
                        + "-fx-background-radius: 12;"
                        + "-fx-font-size: 22;"
                );
                break;
        }
    }

}
