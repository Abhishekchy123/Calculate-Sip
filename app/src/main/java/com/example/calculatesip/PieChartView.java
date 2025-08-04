package com.example.calculatesip;

import android.content.Context;
import android.graphics.*;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;

public class PieChartView extends View {
    private Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private float invested, gain, future;
    private int colorInv, colorGain, colorFuture;
    private float labelSize = 36f, legendSize = 28f;

    public PieChartView(Context ctx, AttributeSet attrs) {
        super(ctx, attrs);
        colorInv    = ContextCompat.getColor(ctx, R.color.investedColor);
        colorGain   = ContextCompat.getColor(ctx, R.color.gainColor);
        colorFuture = ContextCompat.getColor(ctx, R.color.futureColor);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float total = invested + gain + future;
        if (total <= 0) return;

        int w = getWidth(), h = getHeight();
        float radius = Math.min(w, h) / 2f * 0.8f;
        float cx = w / 2f, cy = h / 2f - 20;
        float startAngle = -90f;

        float[] values = { invested, gain, future };
        int[] colors  = { colorInv, colorGain, colorFuture };
        String[] names = { "Invested", "Gain", "Future" };

        // Draw slices & labels
        paint.setTextSize(labelSize);
        for (int i = 0; i < 3; i++) {
            float sweep = (values[i] / total) * 360f;
            paint.setColor(colors[i]);
            canvas.drawArc(cx - radius, cy - radius, cx + radius, cy + radius,
                    startAngle, sweep, true, paint);

            // label above slice
            float mid = startAngle + sweep / 2f;
            double rad = Math.toRadians(mid);
            float tx = cx + (radius + 30) * (float)Math.cos(rad);
            float ty = cy + (radius + 30) * (float)Math.sin(rad);
            paint.setColor(Color.BLACK);
            canvas.drawText(String.format("%.0f", values[i]), tx, ty, paint);

            startAngle += sweep;
        }

        // Draw legend
        paint.setTextSize(legendSize);
        float lx = 40, ly = cy + radius + 50;
        for (int i = 0; i < 3; i++) {
            paint.setColor(colors[i]);
            canvas.drawRect(lx, ly + i*50, lx+40, ly + 40 + i*50, paint);
            paint.setColor(Color.BLACK);
            canvas.drawText(names[i], lx + 60, ly + 30 + i*50, paint);
        }
    }

    /** Pass data and redraw */
    public void setData(float inv, float gn, float fut) {
        invested = inv;
        gain     = gn;
        future   = fut;
        invalidate();
    }
}