package com.jarvis.ai;

import android.app.*;
import android.os.*;
import android.content.*;
import android.speech.*;
import android.speech.tts.TextToSpeech;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {

    TextToSpeech tts;
    TextView answer, status;
    EditText input;

    void speak(String text) {
        answer.setText(text);
        if (tts != null)
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jarvis");
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(Color.rgb(5,10,20));
        getWindow().setNavigationBarColor(Color.rgb(5,10,20));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(25,35,25,20);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(5,10,20));

        TextView title = new TextView(this);
        title.setText("J.A.R.V.I.S");
        title.setTextSize(34);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("PERSONAL AI ASSISTANT");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView circle = new TextView(this);
        circle.setText("◉");
        circle.setTextSize(100);
        circle.setTextColor(Color.CYAN);
        circle.setGravity(Gravity.CENTER);
        root.addView(circle);

        status = new TextView(this);
        status.setText("SYSTEM ONLINE");
        status.setTextColor(Color.GREEN);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        root.addView(status);

        answer = new TextView(this);
        answer.setText("Namaste! Main JARVIS hoon. Aapki kya madad kar sakta hoon?");
        answer.setTextColor(Color.WHITE);
        answer.setTextSize(18);
        answer.setGravity(Gravity.CENTER);
        answer.setPadding(10,35,10,35);
        root.addView(answer);

        input = new EditText(this);
        input.setHint("Yahan apna message likho...");
        input.setHintTextColor(Color.GRAY);
        input.setTextColor(Color.WHITE);
        input.setSingleLine(true);
        root.addView(input);

        Button send = new Button(this);
        send.setText("SEND MESSAGE");
        root.addView(send);

        Button mic = new Button(this);
        mic.setText("🎙 BOLO JARVIS");
        root.addView(mic);

        send.setOnClickListener(v -> {
            String msg = input.getText().toString().trim();
            if (!msg.isEmpty()) {
                speak("Aapne kaha: " + msg +
                ". AI connection abhi setup hona baaki hai.");
                input.setText("");
            }
        });

        mic.setOnClickListener(v -> {
            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN");
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "JARVIS se baat karein");

            try {
                startActivityForResult(intent, 100);
            } catch (Exception e) {
                speak("Voice recognition abhi available nahi hai.");
            }
        });

        setContentView(root);

        tts = new TextToSpeech(this, result -> {
            if (result == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("hi", "IN"));
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results =
                data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            if (results != null && !results.isEmpty()) {
                String msg = results.get(0);
                speak("Aapne kaha: " + msg +
                ". AI connection abhi setup hona baaki hai.");
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
