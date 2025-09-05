package com.example.ibdaid;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

public class SuggestionsPage extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner dietaryPreference;
    public static String dietaryPreferenceString;
    Spinner occasion;
    public static String occasionString;


    Switch lactoseFree;
    TextView lactoseFreeValue;
    public static String lactoseFreeStringValue;
    int numLactoseClicks;

    Switch glutenFree;
    TextView glutenFreeValue;
    public static String glutenFreeStringValue;
    int numGlutenClicks;

    Button enter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestions_page);

        dietaryPreferenceString="Vegan";
        occasionString = "Breakfast";

        lactoseFreeStringValue="No";
        glutenFreeStringValue = "No";

        enter = findViewById(R.id.beginsearch);

        dietaryPreference = findViewById(R.id.dietarypreference);
        occasion = findViewById(R.id.occasion);

        lactoseFree=findViewById(R.id.lactoseFree);
        lactoseFreeValue = findViewById(R.id.lactoseFreeValue);

        glutenFree=findViewById(R.id.glutenfree);
        glutenFreeValue = findViewById(R.id.glutenfreeValue);

        lactoseFree = findViewById(R.id.lactoseFree);
        lactoseFreeValue = findViewById(R.id.lactoseFreeValue);
        numLactoseClicks=0;

        glutenFree = findViewById(R.id.glutenfree);
        glutenFreeValue = findViewById(R.id.glutenfreeValue);
        numGlutenClicks=0;

        ArrayAdapter<CharSequence> dietaryAdapter = ArrayAdapter.createFromResource(this, R.array.dietary_preferences, android.R.layout.simple_spinner_item);
        dietaryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dietaryPreference.setAdapter(dietaryAdapter);
        dietaryPreference.setOnItemSelectedListener(this);

        ArrayAdapter<CharSequence> occasionAdapter = ArrayAdapter.createFromResource(this, R.array.occasion, android.R.layout.simple_spinner_item);
        occasionAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        occasion.setAdapter(occasionAdapter);
        occasion.setOnItemSelectedListener(this);



        lactoseFree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lactoseFreeValue.setVisibility(View.VISIBLE);
                if ((numLactoseClicks % 2) == 1){
                    lactoseFreeValue.setText("No");
                    numLactoseClicks++;
                    lactoseFreeStringValue = "No";
                }else if ((numLactoseClicks % 2) == 0){
                    lactoseFreeValue.setText("Yes");
                    numLactoseClicks++;
                    lactoseFreeStringValue = "Yes";
                }
            }
        });

        glutenFree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                glutenFreeValue.setVisibility(View.VISIBLE);
                if ((numGlutenClicks % 2) == 1){
                    glutenFreeValue.setText("No");
                    numGlutenClicks++;
                    glutenFreeStringValue = "No";
                }else if ((numGlutenClicks % 2) == 0){
                    glutenFreeValue.setText("Yes");
                    numGlutenClicks++;
                    glutenFreeStringValue = "Yes";
                }
            }
        });

        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), SuggestionRecipeView.class);
                startActivity(intent);
            }
        });





    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int i, long l) {
        String text = parent.getItemAtPosition(i).toString();
        if (text.equals("Vegan") || text.equals("Vegetarian") || text.equals("Non-vegetarian")){
            dietaryPreferenceString = text;
            System.out.println("The text is " + dietaryPreferenceString);
        }else if(text.equals("Breakfast") || text.equals("Lunch") || text.equals("Dinner") || text.equals("Snack")) {
            occasionString = text;
            System.out.println("The text is " + occasionString);
        }

    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}