package com.katza.omermazor;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    Button mainBtn;
    NumberPicker numPicker;

    TextView mainTextView;

    int randomNum;

    int minimum = 0; boolean minPicked = false;
    int maximum = 0; boolean maxPicked = false;
    boolean startPicking = true;
    boolean startGame = false;
    boolean gameEnd = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("Omer", "On Create");
        mainBtn = findViewById(R.id.mainButton);
        mainBtn.setOnClickListener(this);
        mainBtn.setText(R.string.choose);

        numPicker = findViewById(R.id.numpicker);
        numPicker.setMinValue(1);
        numPicker.setMaxValue(100);

        randomNum = (int)(Math.random()*100);

        mainTextView = findViewById(R.id.subjectdescription);
        mainTextView.setText(R.string.picknums1);

    }

    @Override
    public void onClick(View v){
        int viewId = v.getId();


        if(viewId == R.id.mainButton){
            if(gameEnd){
                mainBtn.setText(R.string.choose);
                numPicker.setMinValue(1);
                numPicker.setMaxValue(100);
                gameEnd = false;
                minPicked = false;
                maxPicked = false;
                startPicking = false;
            }


            if(startPicking) {
                if (!minPicked && !gameEnd && !startGame) {
                    minPicked = true;
                    minimum = numPicker.getValue();
                    numPicker.setMinValue(minimum);
                    mainTextView.setText(R.string.picknums2);
                } else if (!maxPicked && !gameEnd && !startGame) {
                    maxPicked = true;
                    maximum = numPicker.getValue();
                    numPicker.setMaxValue(maximum);
                    mainTextView.setText(R.string.guess);
                } else {
                    if (!gameEnd && !startGame) {
                        startGame = true;
                        randomNum = (int) ((Math.random() * (maximum - minimum)) + minimum);
                        mainBtn.setText(Integer.toString(randomNum));
                    }
                }
            }else{
                startPicking = true;
                mainTextView.setText(R.string.picknums1);
            }
        }

        if(startGame) {
            if (viewId == R.id.mainButton) {
                if (numPicker.getValue() < randomNum) {
                    mainTextView.setText(R.string.guessTooLow);
                } else if (numPicker.getValue() > randomNum) {
                    mainTextView.setText(R.string.guessTooHigh);
                } else {
                    mainTextView.setText(R.string.correct);
                    gameEnd = true;
                    startGame = false;
                    mainBtn.setText(R.string.restart);
                }

            }
        }

    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
}