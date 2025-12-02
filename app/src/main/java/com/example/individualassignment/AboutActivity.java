package com.example.individualassignment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    TextView githubLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        //back button
        Button backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        githubLink = findViewById(R.id.aboutGithub);

        String info = "Vehicle Loan Calculator App\n\n" +
                "Author: Your Name\n" +
                "Matric No: Your Matric Number\n" +
                "Course: Your Course\n\n" +
                "© 2025 All Rights Reserved\n\n" +
                "GitHub: https://github.com/yourrepo";


    }
}
