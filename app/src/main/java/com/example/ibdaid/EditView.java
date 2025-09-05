package com.example.ibdaid;

import static com.example.ibdaid.LogView.selectedDate;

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
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EditView extends AppCompatActivity {

    TextView textView;
    FirebaseAuth mAuth;
    FirebaseUser currentUser;
    String userId;
    String date = selectedDate;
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
        setContentView(R.layout.activity_edit_view);

        db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        if (currentUser != null) {
            userId = currentUser.getUid();
        }


        breakfastEntry = findViewById(R.id.breakfastEntry);
        lunchEntry = findViewById(R.id.lunchEntry);
        dinnerEntry = findViewById(R.id.dinnerEntry);

        crampAdd = findViewById(R.id.crampadd);
        crampNumber = findViewById(R.id.crampingnumber);
        crampSubtract = findViewById(R.id.crampsubtract);

        restroomAdd = findViewById(R.id.restroomadd);
        restroomNumber = findViewById(R.id.restroomnumber);
        restroomSubtract = findViewById(R.id.restroomsubtract);

        visibilitySwitch = findViewById(R.id.bleeding);
        bleedingValue = findViewById(R.id.bleedingvalue);
        numClicks = 0;
        bleedingStringValue = "No";

        exerciseAdd = findViewById(R.id.exerciseadd);
        exerciseNumber = findViewById(R.id.exercisenumber);
        exerciseSubtract = findViewById(R.id.exercisesubtract);

        sleepAdd = findViewById(R.id.sleepadd);
        sleepNumber = findViewById(R.id.sleepnumber);
        sleepSubtract = findViewById(R.id.sleepsubtract);

        seekbar= findViewById(R.id.seekBar4);
        stressNumber = findViewById(R.id.stressnumber);

        save = findViewById(R.id.save);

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
                            String breakfast = data.get("Breakfast").toString();
                            breakfastEntry.setText(breakfast);
                            String lunch = data.get("Lunch").toString();
                            lunchEntry.setText(lunch);
                            String dinner = data.get("Dinner").toString();
                            dinnerEntry.setText(dinner);

                            Object cramps = data.get("Cramping");
                            crampNumber.setText(cramps.toString());
                            numCramps = (Integer.parseInt(cramps.toString()));

                            Object restroom = data.get("Restroom Frequency");
                            restroomNumber.setText(restroom.toString());
                            numRestroom = (Integer.parseInt(restroom.toString()));

                            String bleedVal = data.get("Bleeding").toString();
                            if (bleedVal.equals("Yes")){
                                visibilitySwitch.setChecked(true);
                                numClicks++;
                            }else{
                                visibilitySwitch.setChecked(false);
                            }

                            bleedingValue.setVisibility(View.VISIBLE);
                            bleedingValue.setText(bleedVal);

                            Object physicalActivity = data.get("Physical Activity");
                            exerciseNumber.setText(physicalActivity.toString());
                            numExercise = (Double.parseDouble(physicalActivity.toString()));

                            Object sleep = data.get("Sleep");
                            sleepNumber.setText(sleep.toString());
                            numSleep = (Double.parseDouble(sleep.toString()));

                            Object stress = data.get("Stress");
                            seekbar.setProgress(Integer.parseInt(stress.toString()));
                            stressNumber.setVisibility(View.VISIBLE);
                            stressNumber.setText(stress.toString());
                            stressNumberValue = (Integer.parseInt(stress.toString()));


                        } else {
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        // Handle the error
                        System.out.println("Failed");
                    }
                });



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
                    Toast.makeText(EditView.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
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
                    Toast.makeText(EditView.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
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
                    Toast.makeText(EditView.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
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
                    Toast.makeText(EditView.this, "Can't Go Below 0", Toast.LENGTH_LONG).show();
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



        textView = findViewById(R.id.monthDayYear);
        textView.setText(selectedDate);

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
                                    Toast.makeText(EditView.this, "Entry Saved", Toast.LENGTH_LONG).show();
                                    return;
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    System.out.println("The error is" + e.toString());
                                    Toast.makeText(EditView.this, e.toString(), Toast.LENGTH_LONG).show();
                                    return;

                                }
                            });

                    Intent intent = new Intent(getApplicationContext(), LogView.class);
                    startActivity(intent);

                }else{
                    Toast.makeText(EditView.this, "Please Enter All Values", Toast.LENGTH_SHORT).show();
                }


            }
        });

    }
}