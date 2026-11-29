   private Questions[] questions;
    private int currentQuestion = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JLabel scoreLabel;
    private JButton option1Button;
    private JButton option2Button;

    public QuizBattleGUI() {

        questions = new Questions[] {
            new Questions("Which keyword creates an object?",
                    "new", "class", "new"),

            new Questions("Which method starts a Java program?",
                    "start()", "main()", "main()"),

            new Questions("Which keyword is used for inheritance?",
                    "extends", "implements", "extends")
        };

        setTitle("Programming Quiz Battle");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        questionLabel = new JLabel();
        scoreLabel = new JLabel("Score: 0");

        option1Button = new JButton();
        option2Button = new JButton();

        option1Button.addActionListener(this);
        option2Button.addActionListener(this);

        add(questionLabel);
        add(option1Button);
        add(option2Button);
        add(scoreLabel);

        showQuestion();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showQuestion() {

        if (currentQuestion < questions.length) {

            questionLabel.setText(questions[currentQuestion].getQuestion());

            option1Button.setText(questions[currentQuestion].getOption1());
            option2Button.setText(questions[currentQuestion].getOption2());

        } else {

            JOptionPane.showMessageDialog(this,
                    "Quiz Finished! Your score: " + score);

            System.exit(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String choice = e.getActionCommand();

        if (questions[currentQuestion].isCorrect(choice)) {

            score++;
            JOptionPane.showMessageDialog(this, "Correct Answer!");

        } else {

            JOptionPane.showMessageDialog(this, "Wrong! Try Again!");
        }

        currentQuestion++;
        scoreLabel.setText("Score: " + score);

        showQuestion();
    }

    public static void main(String[] args) {

        new QuizBattleGUI();
    }
}
