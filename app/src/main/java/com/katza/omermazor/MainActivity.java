package com.katza.omermazor;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    Button mainBtn;
    NumberPicker numPicker;
    int randomNum;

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

        numPicker = findViewById(R.id.numpicker);
        numPicker.setMinValue(1);
        numPicker.setMaxValue(100);

        randomNum = (int)(Math.random()*100);

    }

    @Override
    public void onClick(View v){
        int viewId = v.getId();

        if(viewId == R.id.mainButton){
           if(numPicker.getValue() < randomNum){
               mainBtn.setText(R.string.guessTooLow);
           }else if(numPicker.getValue() > randomNum){
               mainBtn.setText(R.string.guessTooHigh);
           }else{
               mainBtn.setText(R.string.correct);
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