package com.example.maapitambaraapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class ReviewsActivity extends AppCompatActivity {

    private ReviewAdapter adapter;
    private List<Review> reviewList;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reviews);

        RecyclerView rvReviews = findViewById(R.id.rvReviews);
        EditText etComment = findViewById(R.id.etComment);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        Button btnSubmitReview = findViewById(R.id.btnSubmitReview);

        reviewList = new ArrayList<>();
        adapter = new ReviewAdapter(reviewList);
        rvReviews.setLayoutManager(new LinearLayoutManager(this));
        rvReviews.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadReviews();

        btnSubmitReview.setOnClickListener(v -> {
            String comment = etComment.getText().toString();
            float rating = ratingBar.getRating();
            
            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            String userName = (user != null && user.getDisplayName() != null) ? user.getDisplayName() : "Anonymous";

            if (!comment.isEmpty()) {
                Review review = new Review(userName, comment, rating);
                db.collection("reviews")
                        .add(review)
                        .addOnSuccessListener(documentReference -> {
                            etComment.setText("");
                            ratingBar.setRating(0);
                            loadReviews();
                        })
                        .addOnFailureListener(e -> Toast.makeText(this, "Error submitting review", Toast.LENGTH_SHORT).show());
            }
        });
    }

    private void loadReviews() {
        db.collection("reviews")
                .get()
                .addOnSuccessListener(query -> {
                    reviewList.clear();
                    for (DocumentSnapshot doc : query) {
                        Review r = doc.toObject(Review.class);
                        if (r != null) {
                            reviewList.add(r);
                        }
                    }
                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to load reviews.", Toast.LENGTH_SHORT).show());
    }
}
