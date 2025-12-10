package com.example.cleanhome;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout;

public class UserRegistrationActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spinner1;
    TextView textViewSecurity, userType;
    RadioGroup radioGroup;
    RadioButton radioButton;
    Button backBtn, registerBtn;
    EditText userName, password, confirmPassword, answer;
    LinearLayout layoutExperience; // Added for Work Experience section

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);

        MainDB dbh = new MainDB(this);

        spinner1 = findViewById(R.id.spinner);
        textViewSecurity = findViewById(R.id.textView6);
        userType = findViewById(R.id.textView9);
        radioGroup = findViewById(R.id.radioGroup);
        userName = findViewById(R.id.editTextTextPersonName);
        password = findViewById(R.id.editTextTextPassword);
        confirmPassword = findViewById(R.id.editTextTextPassword2);
        answer = findViewById(R.id.editTextTextPersonName2);
        backBtn = findViewById(R.id.button2);
        registerBtn = findViewById(R.id.button);

        // Added reference to the Work Experience section (LinearLayout)
        layoutExperience = findViewById(R.id.layoutExperience);

        // Setup Spinner
        ArrayAdapter<CharSequence> arrayAdapter = ArrayAdapter.createFromResource(this, R.array.questions, android.R.layout.simple_spinner_item);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner1.setAdapter(arrayAdapter);
        spinner1.setOnItemSelectedListener(this);

        // Back Button Logic
        backBtn.setOnClickListener(v -> {
            finish();
        });

        // Register Button Logic
        registerBtn.setOnClickListener(v -> {
            String uName = userName.getText().toString();
            String pass = password.getText().toString();
            String conPass = confirmPassword.getText().toString();
            String ans = answer.getText().toString();
            String utype = userType.getText().toString();
            String secQuestion = textViewSecurity.getText().toString();
            String email = ((EditText) findViewById(R.id.editTextEmail)).getText().toString();
            String contactNumber = ((EditText) findViewById(R.id.editTextContact)).getText().toString();
            String workExperience = ((EditText) findViewById(R.id.editTextWorkExperience)).getText().toString();



            if (uName.isEmpty() || pass.isEmpty() || conPass.isEmpty() || ans.isEmpty()) {
                Toast.makeText(UserRegistrationActivity.this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            } else {
                if (pass.equals(conPass)) {
                    boolean checkUser = dbh.checkUsername(uName);
                    if (!checkUser) {
                        boolean insert = dbh.insertUser(uName, pass, secQuestion, ans, utype, email, contactNumber, workExperience);                        if (insert) {
                            Toast.makeText(UserRegistrationActivity.this, "User Registered Successfully", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(UserRegistrationActivity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(UserRegistrationActivity.this, "User already exists!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(UserRegistrationActivity.this, "Password doesn't match", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Handle Spinner Item Selection (Security Question)
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String choice = parent.getItemAtPosition(position).toString();
        textViewSecurity.setText(choice);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    // Method to Check which RadioButton is selected
    // Method to Check which RadioButton is selected
    public void checkButton(View v) {
        int radioId = radioGroup.getCheckedRadioButtonId();
        radioButton = findViewById(radioId);
        userType.setText(radioButton.getText());

        // Check if the selected radio button is "Cleaner"
        if (radioId == R.id.radioButton2) { // "Cleaner" radio button selected
            layoutExperience.setVisibility(View.VISIBLE);  // Show Work Experience section
            EditText workExperienceEditText = findViewById(R.id.editTextWorkExperience);
            workExperienceEditText.setVisibility(View.VISIBLE);  // Show the EditText inside the LinearLayout
        } else {
            layoutExperience.setVisibility(View.GONE);  // Hide Work Experience section
        }
    }
}
