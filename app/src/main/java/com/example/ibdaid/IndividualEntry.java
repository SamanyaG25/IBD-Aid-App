package com.example.ibdaid;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.time.Month;
import java.util.HashMap;
import java.util.Map;

public class IndividualEntry extends AppCompatActivity {

    TextView textView;
    FirebaseAuth mAuth;
    FirebaseUser currentUser;
    String userId;
    String date = LogView.selectedDate;
    FirebaseFirestore db;

    EditText breakfastEntry, lunchEntry, dinnerEntry;

    Button crampAdd, crampSubtract;
    TextView crampNumber;
    int numCramps;

    Button restroomAdd, restroomSubtract;
    TextView restroomNumber;
    int numRestroom;

    Switch visibilitySwitch;
    TextView bleedingValue;
    int numClicks;
    String bleedingStringValue;

    Button exerciseAdd, exerciseSubtract;
    TextView exerciseNumber;
    double numExercise;

    Button sleepAdd, sleepSubtract;
    TextView sleepNumber;
    double numSleep;


    SeekBar seekbar;
    TextView stressNumber;
    int stressNumberValue;

    Button save;

    public Map<String, Object> entryData;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_individual_entry);

        db = FirebaseFirestore.getInstance();

        breakfastEntry = findViewById(R.id.breakfastEntry);
        lunchEntry = findViewById(R.id.lunchEntry);
        dinnerEntry = findViewById(R.id.dinnerEntry);

        crampAdd = findViewById(R.id.crampadd);
        crampNumber = findViewById(R.id.crampingnumber);
        crampSubtract = findViewById(R.id.crampsubtract);
        numCramps = 0;

        restroomAdd = findViewById(R.id.restroomadd);
        restroomNumber = findViewById(R.id.restroomnumber);
        restroomSubtract = findViewById(R.id.restroomsubtract);
        numRestroom = 0;

        visibilitySwitch = findViewById(R.id.bleeding);
        bleedingValue = findViewById(R.id.bleedingvalue);
        numClicks = 0;
        bleedingStringValue = "No";

        exerciseAdd = findViewById(R.id.exerciseadd);
        exerciseNumber = findViewById(R.id.exercisenumber);
        exerciseSubtract = findViewById(R.id.exercisesubtract);
        numExercise = 0;

        sleepAdd = findViewById(R.id.sleepadd);
        sleepNumber = findViewById(R.id.sleepnumber);
        sleepSubtract = findViewById(R.id.sleepsubtract);
        numSleep = 0;

        seekbar= findViewById(R.id.seekBar4);
        stressNumber = findViewById(R.id.stressnumber);
        stressNumberValue = 0;

        save = findViewById(R.id.save);



        crampAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numCramps++;
                crampNumber.setText(String.valueOf(numCramps));
            }
        });

        crampSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numCramps--;
                if(numCramps <0 ){
                    Toast.makeText(IndividualEntry.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
                    numCramps++;
                }else{
                    crampNumber.setText(String.valueOf(numCramps));
                }
            }
        });

        restroomAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numRestroom++;
                restroomNumber.setText(String.valueOf(numRestroom));
            }
        });

        restroomSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numRestroom--;
                if(numRestroom <0 ){
                    Toast.makeText(IndividualEntry.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
                    numRestroom++;
                }else{
                    restroomNumber.setText(String.valueOf(numRestroom));
                }
            }
        });

        visibilitySwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bleedingValue.setVisibility(View.VISIBLE);
                if ((numClicks % 2) == 1){
                    bleedingValue.setText("No");
                    numClicks++;
                    bleedingStringValue = "No";
                }else if ((numClicks % 2) == 0){
                    bleedingValue.setText("Yes");
                    numClicks++;
                    bleedingStringValue = "Yes";
                }
            }
        });


        exerciseAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numExercise=numExercise+0.5;
                exerciseNumber.setText(String.valueOf(numExercise));
            }
        });

        exerciseSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numExercise=numExercise-0.5;
                if(numExercise <0 ){
                    Toast.makeText(IndividualEntry.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
                    numExercise=numExercise+0.5;
                }else{
                    exerciseNumber.setText(String.valueOf(numExercise));
                }
            }
        });

        sleepAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numSleep=numSleep + 0.5;
                sleepNumber.setText(String.valueOf(numSleep));
            }
        });

        sleepSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                numSleep=numSleep - 0.5;
                if(numSleep <0 ){
                    Toast.makeText(IndividualEntry.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
                    numSleep=numSleep + 0.5;
                }else{
                    sleepNumber.setText(String.valueOf(numSleep));
                }
            }
        });

        seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean b) {
                stressNumber.setVisibility(View.VISIBLE);
                stressNumber.setText(String.valueOf(progress));
                stressNumberValue = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            userId = currentUser.getUid();
        }

        textView = findViewById(R.id.monthDayYear);
        textView.setText(LogView.selectedDate);

        CollectionReference usersCollection = db.collection("users");
        DocumentReference userDocument = usersCollection.document(userId);
        CollectionReference dateCollection = userDocument.collection("Dates");
        System.out.println("The dataCollection is " + dateCollection);
        System.out.println("The dataCollection2 is " + dateCollection.document(date));
        DocumentReference dataDocument = dateCollection.document(date);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                entryData = new HashMap<>();

                if (breakfastEntry.getText() != null && lunchEntry.getText() !=null && dinnerEntry.getText() != null && bleedingValue != null){
                    entryData.put("Breakfast", breakfastEntry.getText().toString());
                    entryData.put("Lunch", lunchEntry.getText().toString());
                    entryData.put("Dinner", dinnerEntry.getText().toString());
                    entryData.put("Cramping", numCramps);
                    entryData.put("Restroom Frequency", numRestroom);
                    entryData.put("Bleeding", bleedingStringValue);
                    entryData.put("Physical Activity", numExercise);
                    entryData.put("Sleep", numSleep);
                    entryData.put("Stress", stressNumberValue);


                    dataDocument.set(entryData)
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void aVoid) {
                                    Toast.makeText(IndividualEntry.this, "Entry Saved", Toast.LENGTH_LONG).show();
                                    return;
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    System.out.println("The error is" + e.toString());
                                    Toast.makeText(IndividualEntry.this, e.toString(), Toast.LENGTH_LONG).show();
                                    return;

                                }
                            });

                    Intent intent = new Intent(getApplicationContext(), LogView.class);
                    startActivity(intent);

                }else{
                    Toast.makeText(IndividualEntry.this, "Please Enter All Values", Toast.LENGTH_SHORT).show();
                }


            }
        });

    }
}