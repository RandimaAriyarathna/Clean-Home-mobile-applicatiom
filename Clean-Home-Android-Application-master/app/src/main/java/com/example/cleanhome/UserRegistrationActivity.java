package com.example.cleanhome;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UserRegistrationActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spinner1;
    TextView textViewSecurity, userType;
    RadioGroup radioGroup;
    RadioButton radioButton;
    Button backBtn, registerBtn;
    EditText userName, password, confirmPassword, answer, email, contactNumber, workExperience;
    LinearLayout layoutExperience;

    MainDB dbh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);

        dbh = new MainDB(this);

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
        email = findViewById(R.id.editTextEmail);
        contactNumber = findViewById(R.id.editTextContact);
        workExperience = findViewById(R.id.editTextWorkExperience);
        layoutExperience = findViewById(R.id.layoutExperience);

        ArrayAdapter<CharSequence> arrayAdapter = ArrayAdapter.createFromResource(this, R.array.questions, android.R.layout.simple_spinner_item);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner1.setAdapter(arrayAdapter);
        spinner1.setOnItemSelectedListener(this);

        backBtn.setOnClickListener(v -> finish());

        registerBtn.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String uName = userName.getText().toString();
        String pass = password.getText().toString();
        String conPass = confirmPassword.getText().toString();
        String ans = answer.getText().toString();
        String utype = userType.getText().toString();
        String secQuestion = textViewSecurity.getText().toString();
        String emailInput = email.getText().toString();
        String contact = contactNumber.getText().toString();
        String workExp = workExperience.getText().toString();

        if (uName.isEmpty() || pass.isEmpty() || conPass.isEmpty() || ans.isEmpty() || emailInput.isEmpty() || contact.isEmpty()) {
            Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
        } else if (!pass.equals(conPass)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
        } else {
            boolean checkUser = dbh.checkUsername(uName);
            if (!checkUser) {
                boolean insert = dbh.insertUser(uName, pass, secQuestion, ans, utype, emailInput, contact, workExp);
                if (insert) {
                    Toast.makeText(this, "User Registered Successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(UserRegistrationActivity.this, LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "User already exists!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        textViewSecurity.setText(parent.getItemAtPosition(position).toString());
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    public void checkButton(View v) {
        int radioId = radioGroup.getCheckedRadioButtonId();
        radioButton = findViewById(radioId);
        userType.setText(radioButton.getText());

        if (radioId == R.id.radioButton2) {
            layoutExperience.setVisibility(View.VISIBLE);
        } else {
            layoutExperience.setVisibility(View.GONE);
        }
    }
}
