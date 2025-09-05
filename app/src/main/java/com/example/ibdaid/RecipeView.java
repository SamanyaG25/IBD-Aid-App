package com.example.ibdaid;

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
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class RecipeView extends AppCompatActivity {

    ListView recipeView;
    public static ArrayList recipes;

    FirebaseFirestore db;
    CollectionReference recipesCollection;

    public static int selectedPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_view);

        recipes = new ArrayList();

        db =  FirebaseFirestore.getInstance();
        System.out.println(db);
        recipesCollection = db.collection("recipies");
        System.out.println(recipesCollection);

        recipeView = (ListView) findViewById(R.id.recipeslist);

        ArrayAdapter adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, recipes);

        recipeView.setAdapter(adapter);

        db.collection("recipies").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            System.out.print("Successfully Worked 1");
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                System.out.print("Successfully Worked");
                                String documentId = document.getId();
                                recipes.add(documentId);
                                System.out.println("Eggs is " + recipes.get(0));
                            }
                            adapter.notifyDataSetChanged();
                        } else {
                        }
                    }
                }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                System.out.print("Failed " + e.toString());
            }
        });

        recipeView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                selectedPosition = position;

                Intent intent = new Intent(getApplicationContext(), IndividualRecipeView.class);
                startActivity(intent);
            }
        });

    }
}