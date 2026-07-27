package com.example.app_barcode_scanner_plugin;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import defpackage.q83;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomViewfinderView extends View {
    private static float j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f8941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8942c;
    private final int d;
    private final int e;
    private final int f;
    private Collection<q83> g;
    boolean h;
    private BitmapDrawable i;

    public CustomViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = (BitmapDrawable) ContextCompat.getDrawable(getContext(), R.drawable.qrcode_scan_line);
        float f = context.getResources().getDisplayMetrics().density;
        j = f;
        this.f8940a = (int) (f * 20.0f);
        Paint paint = new Paint();
        this.f8941b = paint;
        paint.setAntiAlias(true);
        this.d = ContextCompat.getColor(context, R.color.zxing_custom_viewfinder_mask);
        this.e = ContextCompat.getColor(context, R.color.zxing_result_view);
        this.f = ContextCompat.getColor(context, R.color.zxing_possible_result_points);
        this.g = new HashSet(5);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect = new Rect(0, 0, getWidth(), getHeight());
        if (!this.h) {
            this.h = true;
            this.f8942c = rect.top;
        }
        int i = this.f8942c + 10;
        this.f8942c = i;
        if (i >= rect.bottom) {
            this.f8942c = rect.top;
        }
        Rect rect2 = new Rect();
        rect2.left = rect.left;
        rect2.right = rect.right;
        int i2 = this.f8942c;
        rect2.top = i2;
        rect2.bottom = i2 + 200;
        canvas.drawBitmap(this.i.getBitmap(), (Rect) null, rect2, this.f8941b);
        postInvalidate();
    }
}
