package com.example.ibdaid;

import static com.example.ibdaid.SuggestionsPage.dietaryPreferenceString;
import static com.example.ibdaid.SuggestionsPage.glutenFreeStringValue;
import static com.example.ibdaid.SuggestionsPage.lactoseFreeStringValue;
import static com.example.ibdaid.SuggestionsPage.occasionString;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;

public class SuggestionRecipeView extends AppCompatActivity {

    ListView suggesstedRecipeView;
    public static ArrayList<String> suggestedRecipes;
    public static ArrayList<String>suggestedRecipesTest;

    public static ArrayList<String> finalSuggestedRecipes;

    FirebaseFirestore db;
    CollectionReference recipesCollection;
    String recipeDocumentId;
    DocumentReference recipeDocument;

    CollectionReference prepCollection;


    DocumentReference desriptionDocument;
    ArrayList<String> descriptions;

    String wantedDietaryPreference;
    String wantedDietaryOccasion;
    String wantedGluten;
    String wantedLactose;

    public static int selectedSuggestedPosition;




    // Reference to the "Prep" subcollection

    // Reference to the "Ingredients" and "Steps" documents within the "Prep" subcollection

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suggestion_recipe_view);

        suggesstedRecipeView = findViewById(R.id.suggestedrecipelist);

        wantedDietaryPreference = dietaryPreferenceString;
        wantedDietaryOccasion = occasionString;
        wantedGluten = glutenFreeStringValue;
        wantedLactose = lactoseFreeStringValue;

        suggestedRecipes = new ArrayList<String>();
        finalSuggestedRecipes = new ArrayList<String>();
        suggestedRecipesTest = new ArrayList<String>();

        ArrayAdapter adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, finalSuggestedRecipes);

        db =  FirebaseFirestore.getInstance();
        recipesCollection = db.collection("recipies");

        descriptions = new ArrayList<String>();
        suggesstedRecipeView.setAdapter(adapter);


        System.out.println(recipesCollection);


        db.collection("recipies").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            System.out.print("Successfully Worked 1");
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                System.out.print("Successfully Worked");
                                String documentId = document.getId();
                                suggestedRecipes.add(documentId);
                                System.out.println("Eggs is " + suggestedRecipes.get(0));
                            }
                            suggestedRecipesTest = suggestedRecipes;
                            System.out.println("The size is "+ suggestedRecipes.size());

                            //start here
                            for(int i=0; i<suggestedRecipes.size(); i++){
                                System.out.println("Reached here 2");

                                System.out.println(suggestedRecipes.get(i).toString());
                                recipeDocumentId = suggestedRecipes.get(i).toString();
                                recipeDocument = recipesCollection.document(recipeDocumentId);
                                prepCollection = recipeDocument.collection("Prep");
                                desriptionDocument = prepCollection.document("Description");


                                int finalI = i;
                                desriptionDocument.get()
                                        .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                                            @Override
                                            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                                                if (task.isSuccessful()) {
                                                    DocumentSnapshot stepsSnapshot = task.getResult();
                                                    int counts = 0;
                                                    System.out.println("I am here 1");
                                                    if (stepsSnapshot.exists()) {
                                                        System.out.println("I am here 2");
                                                        Map<String, Object> stepsData = stepsSnapshot.getData();
                                                        // Process and use the ingredients data
                                                        for (Map.Entry<String, Object> entry : stepsData.entrySet()) {
                                                            String key = entry.getKey();
                                                            Object value = entry.getValue();

                                                            /*if (key.equals("DP") && value.equals(wantedDietaryPreference)){
                                                                System.out.println("Arrived 1");
                                                                counts++;
                                                            }*/

                                                            /*if (key.equals("DP")) {
                                                                boolean preferenceConditionMet = false;
                                                                if (wantedDietaryPreference.equals("Non-vegetarian") && (value.equals("Non-vegetarian") || value.equals("Vegetarian") || value.equals("Vegan"))) {
                                                                    // If the user's preference is "Non-vegetarian" and the recipe is any of the mentioned types, mark the preference condition as met.
                                                                    preferenceConditionMet = true;
                                                                } else if (wantedDietaryPreference.equals("Vegetarian") && (value.equals("Vegetarian") || value.equals("Vegan"))) {
                                                                    // If the user's preference is "Vegetarian" and the recipe is vegetarian or vegan, mark the preference condition as met.
                                                                    preferenceConditionMet = true;
                                                                } else if (wantedDietaryPreference.equals("Vegan") && value.equals("Vegan")){
                                                                    preferenceConditionMet = true;
                                                                }

                                                                if (preferenceConditionMet) {
                                                                    counts++;
                                                                }
                                                            }*/

                                                            if (key.equals("DP")) {
                                                                String valueStr = value.toString();
                                                                if (valueStr.contains("Non-vegetarian")){
                                                                    System.out.println("Arrived 2");
                                                                    counts++; // Convert the object to a string
                                                                }else if (valueStr.contains(wantedDietaryPreference)) {
                                                                    System.out.println("Arrived 2");
                                                                    counts++;
                                                                }
                                                            }






                                                            /*if(key.equals("Occasion") && value.equals(wantedDietaryOccasion)){
                                                                System.out.println("Arrived 2");
                                                                counts++;
                                                            }*/

                                                            if (key.equals("Occasion")) {
                                                                String valueStr = value.toString(); // Convert the object to a string
                                                                if (valueStr.contains(wantedDietaryOccasion)) {
                                                                    System.out.println("Arrived 2");
                                                                    counts++;
                                                                }
                                                            }

                                                            if (key.equals("GF")) {
                                                                boolean glutenConditionMet = false;
                                                                if (wantedGluten.equals("No") && value.equals("Yes")) {
                                                                    // If user can eat gluten and recipe is gluten-free, mark the gluten condition as met.
                                                                    glutenConditionMet = true;
                                                                } else if (!wantedGluten.equals("No") && value.equals(wantedGluten)) {
                                                                    // If user can't eat gluten and recipe matches the selected gluten condition, mark the gluten condition as met.
                                                                    glutenConditionMet = true;
                                                                }
                                                                // Only increment the count if all conditions are met.
                                                                if (glutenConditionMet) {
                                                                    counts++;
                                                                }
                                                            }

                                                            if (key.equals("LF")) {
                                                                boolean lactoseConditionMet = false;
                                                                if (wantedLactose.equals("No") && value.equals("Yes")) {
                                                                    // If user can eat gluten and recipe is gluten-free, mark the gluten condition as met.
                                                                    lactoseConditionMet = true;
                                                                } else if (!wantedLactose.equals("No") && value.equals(wantedLactose)) {
                                                                    // If user can't eat gluten and recipe matches the selected gluten condition, mark the gluten condition as met.
                                                                    lactoseConditionMet = true;
                                                                }
                                                                // Only increment the count if all conditions are met.
                                                                if (lactoseConditionMet) {
                                                                    counts++;
                                                                }
                                                            }

                                                            if(counts == 4){
                                                                finalSuggestedRecipes.add(suggestedRecipes.get(finalI).toString());
                                                                adapter.notifyDataSetChanged();
                                                            }

                                                            System.out.println("Counter is " + counts);
                                                            System.out.println("Final recipes size is " + finalSuggestedRecipes.size());



                                                        }

                                                    } else {
                                                        System.out.println("The description document doesn't exist");
                                                    }
                                                } else {
                                                    System.out.println("Error getting ingredients document: " + task.getException());
                                                }
                                            }
                                        });

                            }
                            //end here

                        } else {

                        }
                    }
                }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                System.out.print("Failed " + e.toString());
            }
        });

        suggesstedRecipeView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                selectedSuggestedPosition = position;

                Intent intent = new Intent(getApplicationContext(), SuggestedIndividualRecipeView.class);
                startActivity(intent);
            }
        });



    }
}