package com.example.ibdaid;

import static com.example.ibdaid.RecipeView.recipes;
import static com.example.ibdaid.RecipeView.selectedPosition;
import static com.example.ibdaid.SuggestionRecipeView.finalSuggestedRecipes;
import static com.example.ibdaid.SuggestionRecipeView.selectedSuggestedPosition;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Map;

public class SuggestedIndividualRecipeView extends AppCompatActivity {

    TextView foodItem;
    TextView indgredientView;
    TextView stepsView;
    String ing = "";
    String stepText = "";
    String recipeDocumentId;

    FirebaseFirestore db;
    CollectionReference recipesCollection;

    DocumentReference recipeDocument;
    ArrayList<String> ingredients;
    ArrayList<String> steps;

    // Reference to the "Prep" subcollection
    CollectionReference prepCollection;

    // Reference to the "Ingredients" and "Steps" documents within the "Prep" subcollection
    DocumentReference ingredientsDocument;
    DocumentReference stepsDocument;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_individual_recipe_view);

        foodItem = findViewById(R.id.fooditem);
        indgredientView = findViewById(R.id.indgredientView);
        stepsView= findViewById(R.id.stepsView);
        String food = finalSuggestedRecipes.get(selectedSuggestedPosition).toString();
        System.out.println("the food is " + food);
        foodItem.setText(food);

        recipeDocumentId = food;

        db = FirebaseFirestore.getInstance();
        recipesCollection = db.collection("recipies");

        recipeDocument = recipesCollection.document(recipeDocumentId);

        prepCollection = recipeDocument.collection("Prep");

        ingredientsDocument = prepCollection.document("Ing");
        stepsDocument = prepCollection.document("Steps");

        ingredients = new ArrayList<String>();
        steps = new ArrayList<String>();

        ingredientsDocument.get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot ingredientsSnapshot = task.getResult();
                            System.out.println("I am here 1");
                            if (ingredientsSnapshot.exists()) {
                                System.out.println("I am here 2");
                                Map<String, Object> ingredientsData = ingredientsSnapshot.getData();
                                // Process and use the ingredients data
                                for (Map.Entry<String, Object> entry : ingredientsData.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    ingredients.add(key + ") " + value.toString());
                                }

                                // Now that you have the ingredients data, you can use it here
                                for (int i = 0; i < ingredients.size(); i++) {
                                    if (ing.equals("") && i==0){
                                        ing = ingredients.get(i);
                                    }else{
                                        ing = ing + "\n" + "\n" + ingredients.get(i);;
                                    }
                                }
                                indgredientView.setText(ing);
                            } else {
                                System.out.println("The ingredients document doesn't exist");
                            }
                        } else {
                            System.out.println("Error getting ingredients document: " + task.getException());
                        }
                    }
                });





        stepsDocument.get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot stepsSnapshot = task.getResult();
                            System.out.println("I am here 1");
                            if (stepsSnapshot.exists()) {
                                System.out.println("I am here 2");
                                Map<String, Object> stepsData = stepsSnapshot.getData();
                                // Process and use the ingredients data
                                for (Map.Entry<String, Object> entry : stepsData.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    steps.add(key + ") " + value.toString());
                                }

                                // Now that you have the ingredients data, you can use it here
                                for (int i = 0; i < steps.size(); i++) {
                                    if (stepText.equals("") && i==0){
                                        stepText = steps.get(i);
                                    }else{
                                        stepText = stepText + "\n" + "\n" + steps.get(i);;
                                    }
                                }
                                stepsView.setText(stepText);
                            } else {
                                System.out.println("The ingredients document doesn't exist");
                            }
                        } else {
                            System.out.println("Error getting ingredients document: " + task.getException());
                        }
                    }
                });
    }
}