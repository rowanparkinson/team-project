package view;

import interface_adapter.login.LoginController;
import interface_adapter.login.LoginState;
import interface_adapter.login.LoginViewModel;
import interface_adapter.login.LoginViewModelListener;

import java.awt.*;
import java.util.Arrays;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Displays the login form.
 */
public class LoginView extends JPanel
        implements LoginViewModelListener {

    private final LoginViewModel viewModel;
    private final LoginController controller;

    private final JTextField emailField = new JTextField(25);
    private final JPasswordField passwordField =
            new JPasswordField(25);
    private final JLabel errorLabel = new JLabel(" ");
    private final JButton loginButton = new JButton("Log In");
    private final JButton signupButton = new JButton("Create Account");


    public LoginView(LoginViewModel viewModel,
                     LoginController controller) {
        this.viewModel = Objects.requireNonNull(viewModel);
        this.controller = Objects.requireNonNull(controller);

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Welcome banner
        JPanel banner = new JPanel(new GridBagLayout());
        banner.setBackground(new Color(225, 215, 240));
        banner.setPreferredSize(new Dimension(0, 90));

        JLabel welcomeLabel = new JLabel("Welcome to Ctrl Collage!");
        welcomeLabel.setFont(welcomeLabel.getFont().deriveFont(26f));

        banner.add(welcomeLabel);

        add(banner, BorderLayout.NORTH);

        // Login form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Email
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        emailField.setPreferredSize(new Dimension(300, 35));
        formPanel.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        passwordField.setPreferredSize(new Dimension(300, 35));
        formPanel.add(passwordField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Buttons and error message
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);
        buttonPanel.add(signupButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(errorLabel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);


        loginButton.addActionListener(event -> submitLogin());
        passwordField.addActionListener(event -> submitLogin());

        viewModel.addListener(this);
        stateChanged();
    }

    /**
     * Connects the Create Account button to registration navigation.
     *
     * @param action the action that opens the registration page
     */
    public void setSignupAction(Runnable action) {
        signupButton.addActionListener(event -> {
            passwordField.setText("");
            action.run();
        });
    }

    private void submitLogin() {
        String email = emailField.getText();
        viewModel.getState().setEmail(email);

        char[] password = passwordField.getPassword();
        passwordField.setText("");

        try {
            controller.execute(email, new String(password));
        } finally {
            Arrays.fill(password, '\0');
        }
    }

    @Override
    public void stateChanged() {
        LoginState state = viewModel.getState();
        emailField.setText(state.getEmail());

        String errorMessage = state.getErrorMessage();
        errorLabel.setText(
                errorMessage == null || errorMessage.isEmpty()
                        ? " " : errorMessage);
    }


}