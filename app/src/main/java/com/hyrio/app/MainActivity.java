package com.hyrio.app;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private LinearLayout page;

    private final int blue = Color.rgb(47, 82, 190);
    private final int dark = Color.rgb(32, 42, 63);
    private final int gray = Color.rgb(100, 108, 125);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        home();
    }

    private void startPage(String title, String subtitle) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(28), dp(24), dp(28));
        page.setBackgroundColor(Color.rgb(247, 249, 253));

        scroll.addView(page, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        setContentView(scroll);

        addText(title, 30, blue, true);
        addText(subtitle, 16, gray, false);
    }

    private void addText(String message, int size, int color, boolean bold) {
        TextView text = new TextView(this);
        text.setText(message);
        text.setTextSize(size);
        text.setTextColor(color);

        if (bold) {
            text.setTypeface(null, Typeface.BOLD);
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(10);
        page.addView(text, params);
    }

    private EditText addInput(String hint, boolean multiline) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextSize(16);
        input.setPadding(dp(12), dp(10), dp(12), dp(10));

        if (multiline) {
            input.setInputType(
                    InputType.TYPE_CLASS_TEXT |
                    InputType.TYPE_TEXT_FLAG_MULTI_LINE
            );
            input.setMinLines(3);
            input.setGravity(Gravity.TOP | Gravity.START);
        } else {
            input.setSingleLine(true);
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(10);
        page.addView(input, params);

        return input;
    }

    private void addButton(String label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setTextSize(16);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(ColorStateList.valueOf(blue));
        button.setOnClickListener(view -> action.run());

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(10);
        page.addView(button, params);
    }

    private  void addCard(String title, String details) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.WHITE);
        shape.setCornerRadius(dp(14));
        shape.setStroke(dp(1), Color.rgb(225, 230, 240));
        card.setBackground(shape);

        TextView name = new TextView(this);
        name.setText(title);
        name.setTextSize(17);
        name.setTextColor(dark);
        name.setTypeface(null, Typeface.BOLD);
        card.addView(name);

        TextView info = new TextView(this);
        info.setText(details);
        info.setTextSize(14);
        info.setTextColor(gray);
        card.addView(info);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(10);
        page.addView(card, params);
     } 
    private String value(EditText input) {
        String result = input.getText().toString().trim();
        return result.isEmpty() ? "(not entered)" : result;
    }

    private void home() {
        startPage("Hyrio", "Find people for work. Find work.");

        addText("Choose how you want to use Hyrio.", 19, dark, true);
        addButton("I need to hire someone", this::clientHome);
        addButton("I am a worker", this::workerForm);
                addText("Sample jobs", 19, dark, true);
        addCard("Logo for a bakery", "Budget Rs. 2,000 · 3 days");
        addCard("Instagram post pack (10 posts)", "Budget Rs. 1,500 · 4 days");
        addCard("YouTube thumbnail design", "Budget Rs. 500 per thumbnail · 1 day");

        addText(
                "This is a demo. It does not save or send information yet. " +
                "Sign-in, real profiles, chat, and job offers will come later.",
                14, gray, false
        );
    }

    private void clientHome() {
        startPage("For clients", "Find a worker or prepare a job offer.");

        addButton("Find workers", this::searchForm);
        addButton("Create a job offer", this::jobForm);
        addButton("Back to Hyrio", this::home);
    }

    private void workerForm() {
        startPage("Worker profile", "Enter sample details to preview the screen.");

        EditText name = addInput("Public display name", false);
        EditText skill = addInput("Work category or skill", false);
        EditText experience = addInput("Experience", false);
        EditText rate = addInput("Rate and currency, for example 10 per hour", false);
        EditText about = addInput("Describe your work", true);

        addButton("Preview profile", () -> preview(
                "Worker profile preview",
                "Name: " + value(name) +
                "\n\nCategory: " + value(skill) +
                "\n\nExperience: " + value(experience) +
                "\n\nRate: " + value(rate) +
                "\n\nAbout: " + value(about)
        ));

        addButton("Back to Hyrio", this::home);
    }

    private void searchForm() {
        startPage("Find workers", "Search screen demo.");

        EditText skill = addInput("What kind of work do you need?", false);

        addButton("Search demo", () -> preview(
                "Search results",
                "Category searched: " + value(skill) +
                "\n\nNo real worker profiles are connected yet."
        ));

        addButton("Back", this::clientHome);
    }

    private void jobForm() {
        startPage("Create a job offer", "Prepare a sample offer.");

        EditText title = addInput("Job title", false);
        EditText category = addInput("Work category", false);
        EditText details = addInput("Describe the work", true);
        EditText time = addInput("Work date and time", false);
        EditText deadline = addInput("Deadline", false);
        EditText rate = addInput("Offered price and currency", false);

        addButton("Preview job offer", () -> preview(
                "Job offer preview",
                "Title: " + value(title) +
                "\n\nCategory: " + value(category) +
                "\n\nDetails: " + value(details) +
                "\n\nWork time: " + value(time) +
                "\n\nDeadline: " + value(deadline) +
                "\n\nOffer: " + value(rate)
        ));

        addButton("Back", this::clientHome);
    }

    private void preview(String title, String details) {
        startPage(title, "Demo preview only.");

        addText(details, 17, dark, false);
        addText(
                "Nothing has been saved, sent, or shared online.",
                14, gray, false
        );

        addButton("Back to Hyrio", this::home);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
                         }
