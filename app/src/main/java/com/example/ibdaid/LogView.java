package com.example.ibdaid;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.time.Month;
import java.util.Calendar;
import java.util.Map;

public class LogView extends AppCompatActivity {

    CalendarView calendarView;
    Calendar calendar;
    TextView textView;
    Button addEntry;
    Button editEntry;

    FirebaseAuth mAuth;
    FirebaseUser currentUser;
    String userId;
    String date = LogView.selectedDate;
    FirebaseFirestore db;

    public static String selectedDate;



    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_view);

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            userId = currentUser.getUid();
        }


        calendar = Calendar.getInstance();
        textView = findViewById(R.id.monthDayYear);
        addEntry = findViewById(R.id.addentry);
        editEntry = findViewById(R.id.editentry);

        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        int currentDay = calendar.get(Calendar.DATE);
        textView.setText(Month.of(currentMonth).toString() + " " + currentDay + ", " + currentYear);
        selectedDate = Month.of(currentMonth).toString() + " " + currentDay + ", " + currentYear;

        db = FirebaseFirestore.getInstance();
        CollectionReference usersCollection = db.collection("users");
        DocumentReference userDocument = usersCollection.document(userId);
        CollectionReference dateCollection = userDocument.collection("Dates");
        DocumentReference dataDocument = dateCollection.document(selectedDate);

        dataDocument.get()
                .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                    @Override
                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                        if (documentSnapshot.exists()) {
                            // Document exists, you can access the data
                            Map<String, Object> data = documentSnapshot.getData();
                            addEntry.setVisibility(View.INVISIBLE);
                            editEntry.setVisibility(View.VISIBLE);
                            // Use the data as needed
                        } else {
                            addEntry.setVisibility(View.VISIBLE);
                            editEntry.setVisibility(View.INVISIBLE);
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // Handle the error
                    }
                });

        calendarView = findViewById(R.id.calendarView);
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int day) {
                Month m_month = Month.of(month + 1);
                textView.setText(m_month.toString() + " " + day + ", " + year);
                selectedDate = m_month.toString() + " " + day + ", " + year;

                db = FirebaseFirestore.getInstance();
                CollectionReference usersCollection = db.collection("users");
                DocumentReference userDocument = usersCollection.document(userId);
                CollectionReference dateCollection = userDocument.collection("Dates");
                DocumentReference dataDocument = dateCollection.document(selectedDate);

                dataDocument.get()
                        .addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                            @Override
                            public void onSuccess(DocumentSnapshot documentSnapshot) {
                                if (documentSnapshot.exists()) {
                                    // Document exists, you can access the data
                                    Map<String, Object> data = documentSnapshot.getData();
                                    addEntry.setVisibility(View.INVISIBLE);
                                    editEntry.setVisibility(View.VISIBLE);
                                    // Use the data as needed
                                } else {
                                    addEntry.setVisibility(View.VISIBLE);
                                    editEntry.setVisibility(View.INVISIBLE);
                                }
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                // Handle the error
                            }
                        });
            }
        });

        addEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), IndividualEntry.class);
                startActivity(intent);
            }
        });

        editEntry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), EditView.class);
                startActivity(intent);
            }
        });


    }
}