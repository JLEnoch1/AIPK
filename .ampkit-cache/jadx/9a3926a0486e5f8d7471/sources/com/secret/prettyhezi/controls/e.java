package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public class e extends EditText {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f8434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f8435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Drawable f8436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Drawable f8437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Drawable f8438k;

    public interface a {
        void a(CharSequence charSequence, int i6);
    }

    public e(Context context, int i6) {
        super(context);
        this.f8434g = new Rect();
        this.f8430c = i6;
        int iR = g4.h.r(40.0f);
        this.f8432e = iR;
        this.f8431d = iR;
        this.f8433f = 20;
        this.f8436i = g4.h.c(0, 7.5f, -7829368, 1.0f);
        this.f8437j = g4.h.c(Color.parseColor("#ffff00"), 7.5f, Color.parseColor("#F8C193"), 1.0f);
        this.f8438k = g4.h.c(0, 7.5f, Color.parseColor("#F8C193"), 1.0f);
        setBackgroundColor(0);
        setLongClickable(false);
        setCursorVisible(false);
        setInputType(2);
        j.a(this, i6, 2);
    }

    private void a(Canvas canvas) {
        Drawable drawable;
        Rect rect = this.f8434g;
        rect.left = 0;
        rect.top = 0;
        rect.right = this.f8431d;
        rect.bottom = this.f8432e;
        int length = getEditableText().length();
        for (int i6 = 0; i6 < this.f8430c; i6++) {
            Rect rect2 = this.f8434g;
            int i7 = this.f8431d;
            int i8 = (i7 * i6) + (this.f8433f * i6);
            rect2.left = i8;
            rect2.right = i8 + i7;
            if (i6 < length) {
                this.f8438k.setBounds(rect2);
                drawable = this.f8438k;
            } else if (i6 == length) {
                this.f8437j.setBounds(rect2);
                drawable = this.f8437j;
            } else {
                this.f8436i.setBounds(rect2);
                drawable = this.f8436i;
            }
            drawable.draw(canvas);
        }
    }

    private void b(Canvas canvas) {
        int saveCount = canvas.getSaveCount();
        canvas.translate(0.0f, 0.0f);
        int length = getEditableText().length();
        for (int i6 = 0; i6 < length; i6++) {
            String strValueOf = String.valueOf(getEditableText().charAt(i6));
            TextPaint paint = getPaint();
            paint.setColor(this.f8429b);
            paint.getTextBounds(strValueOf, 0, 1, this.f8434g);
            int i7 = this.f8431d;
            canvas.drawText(strValueOf, ((i7 / 2) + ((i7 + this.f8433f) * i6)) - this.f8434g.centerX(), (canvas.getHeight() / 2) + (this.f8434g.height() / 2), paint);
        }
        canvas.restoreToCount(saveCount);
    }

    public void c() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 2);
        }
    }

    public void d() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this, 1);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.f8429b = getCurrentTextColor();
        setTextColor(0);
        super.onDraw(canvas);
        setTextColor(this.f8429b);
        a(canvas);
        b(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10 = i8 - i6;
        int iR = (i10 / this.f8430c) - g4.h.r(4.0f);
        if (iR > g4.h.r(50.0f)) {
            iR = g4.h.r(50.0f);
        }
        this.f8432e = iR;
        this.f8431d = iR;
        int i11 = this.f8430c;
        this.f8433f = (i10 - (iR * i11)) / (i11 - 1);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        if (getEditableText().length() == this.f8430c) {
            c();
            a aVar = this.f8435h;
            if (aVar != null) {
                aVar.a(getEditableText().toString(), this.f8430c);
            }
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i6) {
        return false;
    }

    public void setOnTextFinishListener(a aVar) {
        this.f8435h = aVar;
    }
}
