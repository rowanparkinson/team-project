package view;

import interface_adapter.ViewManagerModel;
import interface_adapter.login.LoginViewModel;
import interface_adapter.signup.SignupController;
import interface_adapter.signup.SignupViewModel;

import java.awt.*;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Displays the registration form.
 */
public class SignupView extends JPanel {
    private final JTextField nameField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JPasswordField passwordField = new JPasswordField(20);
    private final JPasswordField confirmationField = new JPasswordField(20);
    private final JLabel errorLabel = new JLabel(" ");

    /**
     * Creates the registration page.
     *
     * @param viewModel the registration display state
     * @param controller the registration controller
     * @param viewManagerModel the page navigation model
     */
    public SignupView(
            SignupViewModel viewModel,
            SignupController controller,
            ViewManagerModel viewManagerModel) {

        setLayout(new BorderLayout(10, 10));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        // Welcome banner
        JPanel banner = new JPanel(new GridBagLayout());
        banner.setBackground(new Color(225, 215, 240));
        banner.setPreferredSize(new Dimension(0, 90));

        JLabel welcomeLabel = new JLabel("Welcome to Ctrl Collage!");
        welcomeLabel.setFont(welcomeLabel.getFont().deriveFont(26f));
        banner.add(welcomeLabel);

        add(banner, BorderLayout.NORTH);

        // Registration form
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Display name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        form.add(new JLabel("Display name:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        nameField.setPreferredSize(new Dimension(300, 35));
        form.add(nameField, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        form.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        emailField.setPreferredSize(new Dimension(300, 35));
        form.add(emailField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        form.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        passwordField.setPreferredSize(new Dimension(300, 35));
        form.add(passwordField, gbc);

        // Confirm password
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        form.add(new JLabel("Confirm password:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        confirmationField.setPreferredSize(new Dimension(300, 35));
        form.add(confirmationField, gbc);

        add(form, BorderLayout.CENTER);

        // Buttons
        JButton signupButton = new JButton("Sign Up");
        JButton backButton = new JButton("Back to Login");

        JPanel buttons = new JPanel();
        buttons.add(signupButton);
        buttons.add(backButton);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(errorLabel, BorderLayout.NORTH);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);


        viewModel.addListener(() -> {
            String error = viewModel.getState().getErrorMessage();
            errorLabel.setText(error.isEmpty() ? " " : error);

            if (error.isEmpty()) {
                clearPasswords();
            }
        });

        signupButton.addActionListener(event -> {
            char[] password = passwordField.getPassword();
            char[] confirmation = confirmationField.getPassword();

            try {
                controller.execute(
                        nameField.getText(),
                        emailField.getText(),
                        new String(password),
                        new String(confirmation));
            } finally {
                Arrays.fill(password, '\0');
                Arrays.fill(confirmation, '\0');
            }
        });

        backButton.addActionListener(event -> {
            clearPasswords();
            viewModel.getState().setErrorMessage("");
            viewModel.notifyStateChanged();
            viewManagerModel.setState(LoginViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });
    }

    /**
     * Clears password input fields.
     */
    private void clearPasswords() {
        passwordField.setText("");
        confirmationField.setText("");
    }
}