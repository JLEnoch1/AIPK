package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import defpackage.h60;
import defpackage.mf;
import defpackage.p54;
import defpackage.wu;
import defpackage.yy1;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class g {
    private int A;
    private int B;
    private int C;
    private int D;
    private StaticLayout E;
    private StaticLayout F;
    private int G;
    private int H;
    private int I;
    private Rect J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10117c;
    private final float d;
    private final float e;
    private final TextPaint f;
    private final Paint g;
    private final Paint h;

    @Nullable
    private CharSequence i;

    @Nullable
    private Layout.Alignment j;

    @Nullable
    private Bitmap k;
    private float l;
    private int m;
    private int n;
    private float o;
    private int p;
    private float q;
    private float r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private float x;
    private float y;
    private float z;

    public g(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{android.R.attr.lineSpacingExtra, android.R.attr.lineSpacingMultiplier}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f10115a = fRound;
        this.f10116b = fRound;
        this.f10117c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    @RequiresNonNull({"cueBitmap", "bitmapRect"})
    private void c(Canvas canvas) {
        canvas.drawBitmap(this.k, (Rect) null, this.J, this.h);
    }

    private void d(Canvas canvas, boolean z) {
        if (z) {
            e(canvas);
            return;
        }
        mf.e(this.J);
        mf.e(this.k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.u) > 0) {
            this.g.setColor(this.u);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.g);
        }
        int i = this.w;
        if (i == 1) {
            this.f.setStrokeJoin(Paint.Join.ROUND);
            this.f.setStrokeWidth(this.f10115a);
            this.f.setColor(this.v);
            this.f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i == 2) {
            TextPaint textPaint = this.f;
            float f = this.f10116b;
            float f2 = this.f10117c;
            textPaint.setShadowLayer(f, f2, f2, this.v);
        } else if (i == 3 || i == 4) {
            boolean z = i == 3;
            int i2 = z ? -1 : this.v;
            int i3 = z ? this.v : -1;
            float f3 = this.f10116b / 2.0f;
            this.f.setColor(this.s);
            this.f.setStyle(Paint.Style.FILL);
            float f4 = -f3;
            this.f.setShadowLayer(this.f10116b, f4, f4, i2);
            staticLayout2.draw(canvas);
            this.f.setShadowLayer(this.f10116b, f3, f3, i3);
        }
        this.f.setColor(this.s);
        this.f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    @RequiresNonNull({"cueBitmap"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f() {
        float f;
        int i;
        float f2;
        Bitmap bitmap = this.k;
        int i2 = this.C;
        int i3 = this.A;
        int i4 = this.D;
        int i5 = this.B;
        float f3 = i2 - i3;
        float f4 = i3 + (this.o * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.l * f5);
        int iRound = Math.round(f3 * this.q);
        float f7 = this.r;
        int iRound2 = f7 != -3.4028235E38f ? Math.round(f5 * f7) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i6 = this.p;
        if (i6 != 2) {
            if (i6 == 1) {
                f = iRound / 2;
            }
            int iRound3 = Math.round(f4);
            i = this.n;
            if (i == 2) {
                if (i == 1) {
                    f2 = iRound2 / 2;
                }
                int iRound4 = Math.round(f6);
                this.J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f2 = iRound2;
            f6 -= f2;
            int iRound42 = Math.round(f6);
            this.J = new Rect(iRound3, iRound42, iRound + iRound3, iRound2 + iRound42);
        }
        f = iRound;
        f4 -= f;
        int iRound32 = Math.round(f4);
        i = this.n;
        if (i == 2) {
        }
        f6 -= f2;
        int iRound422 = Math.round(f6);
        this.J = new Rect(iRound32, iRound422, iRound + iRound32, iRound2 + iRound422);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8  */
    @RequiresNonNull({"cueText"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void g() {
        int i;
        int i2;
        int iMax;
        int iMin;
        int iRound;
        int i3;
        int i4;
        int i5;
        CharSequence charSequence = this.i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.i);
        int i6 = this.C - this.A;
        int i7 = this.D - this.B;
        this.f.setTextSize(this.x);
        int i8 = (int) ((this.x * 0.125f) + 0.5f);
        int i9 = i8 * 2;
        int i10 = i6 - i9;
        float f = this.q;
        if (f != -3.4028235E38f) {
            i10 = (int) (i10 * f);
        }
        int i11 = i10;
        if (i11 <= 0) {
            yy1.i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.t) > 0) {
            int i12 = this.w;
            if (i12 == 0 || i12 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f, i11, alignment2, this.d, this.e, true);
        this.E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.E.getLineCount();
        int iMax2 = 0;
        for (int i13 = 0; i13 < lineCount; i13++) {
            iMax2 = Math.max((int) Math.ceil(this.E.getLineWidth(i13)), iMax2);
        }
        if (this.q == -3.4028235E38f || iMax2 >= i11) {
            i11 = iMax2;
        }
        int i14 = i11 + i9;
        float f2 = this.o;
        if (f2 != -3.4028235E38f) {
            int iRound2 = Math.round(i6 * f2);
            int i15 = this.A;
            int i16 = iRound2 + i15;
            int i17 = this.p;
            i = 1;
            if (i17 != 1) {
                i2 = 2;
                if (i17 == 2) {
                    i16 -= i14;
                }
            } else {
                i2 = 2;
                i16 = ((i16 * 2) - i14) / 2;
            }
            iMax = Math.max(i16, i15);
            iMin = Math.min(i14 + iMax, this.C);
        } else {
            i = 1;
            i2 = 2;
            iMax = ((i6 - i14) / 2) + this.A;
            iMin = iMax + i14;
        }
        int i18 = iMin - iMax;
        if (i18 <= 0) {
            yy1.i("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f3 = this.l;
        if (f3 != -3.4028235E38f) {
            if (this.m == 0) {
                iRound = Math.round(i7 * f3) + this.B;
                int i19 = this.n;
                if (i19 == i2) {
                    iRound -= height;
                } else if (i19 == i) {
                    iRound = ((iRound * 2) - height) / i2;
                }
                i4 = iRound + height;
                i5 = this.D;
                if (i4 > i5) {
                    iRound = i5 - height;
                } else {
                    int i20 = this.B;
                    if (iRound < i20) {
                        i3 = i20;
                    }
                }
            } else {
                int lineBottom = this.E.getLineBottom(0) - this.E.getLineTop(0);
                float f4 = this.l;
                if (f4 >= 0.0f) {
                    iRound = Math.round(f4 * lineBottom) + this.B;
                    i4 = iRound + height;
                    i5 = this.D;
                    if (i4 > i5) {
                    }
                } else {
                    iRound = Math.round((f4 + 1.0f) * lineBottom) + this.D;
                    iRound -= height;
                    i4 = iRound + height;
                    i5 = this.D;
                    if (i4 > i5) {
                    }
                }
            }
            this.E = new StaticLayout(spannableStringBuilder, this.f, i18, alignment2, this.d, this.e, true);
            this.F = new StaticLayout(spannableStringBuilder2, this.f, i18, alignment2, this.d, this.e, true);
            this.G = iMax;
            this.H = i3;
            this.I = i8;
        }
        iRound = (this.D - height) - ((int) (i7 * this.z));
        i3 = iRound;
        this.E = new StaticLayout(spannableStringBuilder, this.f, i18, alignment2, this.d, this.e, true);
        this.F = new StaticLayout(spannableStringBuilder2, this.f, i18, alignment2, this.d, this.e, true);
        this.G = iMax;
        this.H = i3;
        this.I = i8;
    }

    public void b(h60 h60Var, wu wuVar, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        int i5;
        boolean z = h60Var.d == null;
        if (!z) {
            i5 = ViewCompat.MEASURED_STATE_MASK;
        } else if (TextUtils.isEmpty(h60Var.f21750a)) {
            return;
        } else {
            i5 = h60Var.l ? h60Var.m : wuVar.f27555c;
        }
        if (a(this.i, h60Var.f21750a) && p54.c(this.j, h60Var.f21751b) && this.k == h60Var.d && this.l == h60Var.e && this.m == h60Var.f && p54.c(Integer.valueOf(this.n), Integer.valueOf(h60Var.g)) && this.o == h60Var.h && p54.c(Integer.valueOf(this.p), Integer.valueOf(h60Var.i)) && this.q == h60Var.j && this.r == h60Var.k && this.s == wuVar.f27553a && this.t == wuVar.f27554b && this.u == i5 && this.w == wuVar.d && this.v == wuVar.e && p54.c(this.f.getTypeface(), wuVar.f) && this.x == f && this.y == f2 && this.z == f3 && this.A == i && this.B == i2 && this.C == i3 && this.D == i4) {
            d(canvas, z);
            return;
        }
        this.i = h60Var.f21750a;
        this.j = h60Var.f21751b;
        this.k = h60Var.d;
        this.l = h60Var.e;
        this.m = h60Var.f;
        this.n = h60Var.g;
        this.o = h60Var.h;
        this.p = h60Var.i;
        this.q = h60Var.j;
        this.r = h60Var.k;
        this.s = wuVar.f27553a;
        this.t = wuVar.f27554b;
        this.u = i5;
        this.w = wuVar.d;
        this.v = wuVar.e;
        this.f.setTypeface(wuVar.f);
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.A = i;
        this.B = i2;
        this.C = i3;
        this.D = i4;
        if (z) {
            mf.e(this.i);
            g();
        } else {
            mf.e(this.k);
            f();
        }
        d(canvas, z);
    }
}
