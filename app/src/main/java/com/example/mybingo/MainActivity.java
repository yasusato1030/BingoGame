package com.example.mybingo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    //Set MaxNumberValue
    private int maxNumber = 75;
    //OutPutNumber History
    private ArrayList<String> history = new ArrayList<>();
    //MaxNumberValue InputBox
    private EditText maxNumberEditText;
    //MaxNumberValue SetButton
    private Button registerMaxNumberButton;
    //NextNumber OutputButton
    private Button nextNumberButton;
    //NextRamdomNumber  OutputButton
    private TextView currentNumberTextView;
    //履歴を表示するTextView
    private TextView historyTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ビューの変数を初期化する
        maxNumberEditText = findViewById(R.id.max_number);
        registerMaxNumberButton = findViewById(R.id.register_max_number);
        nextNumberButton = findViewById(R.id.next_number);
        currentNumberTextView = findViewById(R.id.current_number);
        historyTextView = findViewById(R.id.history);

        // 最大値の初期値をEditTextにセットする
        maxNumberEditText.setText("" + maxNumber);

        // 最大値を更新する
        registerMaxNumberButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //入力値を文字列で取り出す
                String maxNumberString = maxNumberEditText.getText().toString();
                //int型に変換してから代入する
                maxNumber = Integer.valueOf(maxNumberString);

                Log.d("MainActivity","maxNumber:" + maxNumber);
            }
        });
        //表示中の数字を更新する
        nextNumberButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickNextNumber();
            }
        });
    }
    //next_numberのボタンがタップされたときの処理
    private void onClickNextNumber() {
        Log.d("MainActivity", "onClickNextNumber");

        //maxNumberを考慮したランダムな数値
        int nextNumber = createRandomNuber();

        //重複している数値だった場合は、数値の生成をやり直す
        while(history.contains("" + nextNumber)) {
            Log.d("MainActivity","重複したので再生成");
            nextNumber = createRandomNuber();
        }

        //nextNumberを文字列に変換する
        String nextNumberStr = "" + nextNumber;

        // next_numberを画面に表示する
        currentNumberTextView.setText("" + nextNumberStr);

        //履歴を残す
        history.add(nextNumberStr);
        Log.d("MainActivity", history.toString());

        //履歴を表示する
        historyTextView.setText(history.toString());
    }

    //maxNumberを考慮したランダムな数値を生成する
    private int createRandomNuber() {
        //0.0～74.0（最大値が初期値の場合）の数値を生成する
        double randomNumber = Math.random() * (maxNumber - 1);
        //1～75（最大値が初期値の場合）の整数値を生成する
        return (int) randomNumber + 1;
    }
}