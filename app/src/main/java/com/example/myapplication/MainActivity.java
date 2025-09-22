package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText wgt , htFoot ,htInch ;
        TextView res;
        Button btnresult;
        LinearLayout mainLayout;

        wgt =findViewById(R.id.wgt);
        htFoot =findViewById(R.id.htFoot);
        htInch=findViewById(R.id.htInch);
        res=findViewById(R.id.result);
        btnresult=findViewById(R.id.calbtn);
        mainLayout=findViewById(R.id.mainLayout);

        btnresult.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
               int wt= Integer.parseInt( wgt.getText().toString());
                int ft= Integer.parseInt( htFoot.getText().toString());
                int in= Integer.parseInt( htInch.getText().toString());
                int totalIn =ft*12 +in;
                double totalCm =totalIn *2.53;
                double totalM =totalCm/100;
                double bmi =wt/(totalM*totalM);

                if(bmi>25) {
                    res.setText("You are Over-Wieight" );
                    mainLayout.setBackgroundColor(getResources().getColor(R.color.red));
                }
                else if (bmi<18) {
                    res.setText("You are under-Wieight" );
                    mainLayout.setBackgroundColor(getResources().getColor(R.color.blue));
                }
                else {
                    res.setText(" Healthy Weight");
                    mainLayout.setBackgroundColor(getResources().getColor(R.color.green));
                }


            }
        });




    }
}
