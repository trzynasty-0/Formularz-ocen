package com.example.ocenyformularz;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Button dodajB;
    private TextView sredniaTV, weightTV;
    private SeekBar seekBar;
    private ArrayAdapter<Grade> adapter;
    private ArrayList<Grade> grades = new ArrayList<>();
    private CheckBox toAvg;
    private ListView listView;
    private float srednia = 0;
    private int weight = 5, sum = 0, count = 0;
    private RadioButton radio1, radio2, radio3;
    private Spinner spinner;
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
        dodajB = findViewById(R.id.dodajB);
        spinner = findViewById(R.id.spinner);
        toAvg = findViewById(R.id.toAvg);
        seekBar = findViewById(R.id.seekBar);
        radio1 = findViewById(R.id.radioButton);
        radio2 = findViewById(R.id.radioButton2);
        radio3 = findViewById(R.id.radioButton3);
        sredniaTV = findViewById(R.id.sredniaTV);
        weightTV = findViewById(R.id.waga);
        listView = findViewById(R.id.listView);



        toAvg.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if(toAvg.isChecked()){
                            seekBar.setVisibility(VISIBLE);
                            weightTV.setVisibility(VISIBLE);
                            seekBar.setOnSeekBarChangeListener(
                                    new SeekBar.OnSeekBarChangeListener() {
                                        @Override
                                        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                                            weight = i;
                                            weightTV.setText("waga " + i);
                                        }

                                        @Override
                                        public void onStartTrackingTouch(SeekBar seekBar) {

                                        }

                                        @Override
                                        public void onStopTrackingTouch(SeekBar seekBar) {

                                        }
                                    }
                            );
                        }
                        else{
                            seekBar.setVisibility(GONE);
                            weightTV.setVisibility(GONE);
                            weight = 0;
                        }
                    }
                }
        );

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                grades
        );
        listView.setAdapter(adapter);

        dodajB.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int grade = Integer.parseInt(spinner.getSelectedItem().toString());
                        grades.add(new Grade(grade,
                                radioButtonsCheck(),
                                toAvg.isChecked(),
                                weight));
                        adapter.notifyDataSetChanged();
                        if(toAvg.isChecked()){
                            sum += grade * weight;
                            count += weight;
                            srednia = (float) sum / count;
                        }
                        sredniaTV.setText("Śrenia ocen to: " + srednia);
                    }
                }
        );
    }
    public String radioButtonsCheck(){
        if(radio1.isChecked()) return "Odp";
        else if(radio2.isChecked()) return "Spr";
        else if(radio3.isChecked()) return "Akt";
        else return "brak";
    }
}