package com.example.myapplication;

import static android.view.MotionEvent.*;

import android.app.Notification;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private SurfaceDeDessin surf;

    private ConstraintLayout main;
    private Ecouteur ec;

    float x;
    float xA;
    float y;
    float yA;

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

        main = findViewById(R.id.main);

        surf = new SurfaceDeDessin(this);

        surf.setLayoutParams(new ConstraintLayout.LayoutParams(-1,-1));
        surf.setBackgroundResource(R.drawable.carte);

        main.addView(surf);
        ec = new Ecouteur();
        surf.setOnTouchListener(ec);
    }

    private class SurfaceDeDessin extends View {

        private Paint crayon;

        public SurfaceDeDessin(Context context) {
            super(context);
            crayon = new Paint(Paint.ANTI_ALIAS_FLAG);
            crayon.setColor(Color.RED);
            crayon.setStrokeWidth(15);
            x = -1;
            y = -1;
            xA = -1;
            yA = -1;
        }


        @Override
        protected void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            if (x != -1) {
                canvas.drawRect(new RectF(x - 30, y - 30, x + 30, y + 30), crayon);
            }
            if (xA != -1) {
                canvas.drawRect(new RectF(xA - 30, yA - 30, xA + 30, yA + 30), crayon);
                canvas.drawLine(x, y, xA, yA, crayon);
            }

        }
    }
    private class Ecouteur implements View.OnTouchListener {

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == ACTION_DOWN){
                x = event.getX();
                y = event.getY();
                v.invalidate();
            }
            else if(event.getAction() == ACTION_MOVE){
                xA = event.getX();
                yA = event.getY();
                v.invalidate();
            } else if (event.getAction() == ACTION_UP) {
                x = -1;
                xA = -1;
            }
            return true;
        }
    }
}