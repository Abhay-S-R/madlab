package com.example.prg4prog;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView ctr;
    Button start, stop;
    int counter = 0;
    Thread counterThread;

    Handler handler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message m) {
            ctr.setText(String.valueOf(m.what));
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        start = findViewById(R.id.btn_start);
        stop = findViewById(R.id.btn_stop);
        ctr = findViewById(R.id.counter);

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (counterThread != null && counterThread.isAlive()) {
                    return;
                }
                counter = 0;
                ctr.setText("0");
                counterThread = new MyCounter();
                counterThread.start();
            }
        });

        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (counterThread != null) {
                    counterThread.interrupt();
                    counterThread = null;
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (counterThread != null) {
            counterThread.interrupt();
        }
    }

    class MyCounter extends Thread {
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000);
                    counter++;
                    handler.sendEmptyMessage(counter);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
    }
}
