package com.google.android.exoplayer2.ui;

import android.R;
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
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class f {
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
    private final float f4671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f4675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f4676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f4677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f4678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f4679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f4680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f4681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f4682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f4685o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4686p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f4687q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f4688r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4689s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4690t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4691u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4692v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4693w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f4694x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f4695y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f4696z;

    public f(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f4675e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f4674d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f4671a = fRound;
        this.f4672b = fRound;
        this.f4673c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f4676f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f4677g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f4678h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f4681k, (Rect) null, this.J, this.f4678h);
    }

    private void d(Canvas canvas, boolean z5) {
        if (z5) {
            e(canvas);
            return;
        }
        com.google.android.exoplayer2.util.a.e(this.J);
        com.google.android.exoplayer2.util.a.e(this.f4681k);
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
        if (Color.alpha(this.f4691u) > 0) {
            this.f4677g.setColor(this.f4691u);
            canvas.drawRect(-this.I, 0.0f, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.f4677g);
        }
        int i6 = this.f4693w;
        if (i6 == 1) {
            this.f4676f.setStrokeJoin(Paint.Join.ROUND);
            this.f4676f.setStrokeWidth(this.f4671a);
            this.f4676f.setColor(this.f4692v);
            this.f4676f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i6 == 2) {
            TextPaint textPaint = this.f4676f;
            float f6 = this.f4672b;
            float f7 = this.f4673c;
            textPaint.setShadowLayer(f6, f7, f7, this.f4692v);
        } else if (i6 == 3 || i6 == 4) {
            boolean z5 = i6 == 3;
            int i7 = z5 ? -1 : this.f4692v;
            int i8 = z5 ? this.f4692v : -1;
            float f8 = this.f4672b / 2.0f;
            this.f4676f.setColor(this.f4689s);
            this.f4676f.setStyle(Paint.Style.FILL);
            float f9 = -f8;
            this.f4676f.setShadowLayer(this.f4672b, f9, f9, i7);
            staticLayout2.draw(canvas);
            this.f4676f.setShadowLayer(this.f4672b, f8, f8, i8);
        }
        this.f4676f.setColor(this.f4689s);
        this.f4676f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f4676f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f() {
        float f6;
        int i6;
        float f7;
        Bitmap bitmap = this.f4681k;
        int i7 = this.C;
        int i8 = this.A;
        int i9 = this.D;
        int i10 = this.B;
        float f8 = i7 - i8;
        float f9 = i8 + (this.f4685o * f8);
        float f10 = i9 - i10;
        float f11 = i10 + (this.f4682l * f10);
        int iRound = Math.round(f8 * this.f4687q);
        float height = this.f4688r;
        if (height == -3.4028235E38f) {
            f10 = iRound;
            height = bitmap.getHeight() / bitmap.getWidth();
        }
        int iRound2 = Math.round(f10 * height);
        int i11 = this.f4686p;
        if (i11 != 2) {
            if (i11 == 1) {
                f6 = iRound / 2;
            }
            int iRound3 = Math.round(f9);
            i6 = this.f4684n;
            if (i6 == 2) {
                if (i6 == 1) {
                    f7 = iRound2 / 2;
                }
                int iRound4 = Math.round(f11);
                this.J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f7 = iRound2;
            f11 -= f7;
            int iRound42 = Math.round(f11);
            this.J = new Rect(iRound3, iRound42, iRound + iRound3, iRound2 + iRound42);
        }
        f6 = iRound;
        f9 -= f6;
        int iRound32 = Math.round(f9);
        i6 = this.f4684n;
        if (i6 == 2) {
        }
        f11 -= f7;
        int iRound422 = Math.round(f11);
        this.J = new Rect(iRound32, iRound422, iRound + iRound32, iRound2 + iRound422);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void g() {
        int i6;
        int i7;
        int iMax;
        int iMin;
        int iRound;
        int i8;
        int i9;
        int i10;
        CharSequence charSequence = this.f4679i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f4679i);
        int i11 = this.C - this.A;
        int i12 = this.D - this.B;
        this.f4676f.setTextSize(this.f4694x);
        int i13 = (int) ((this.f4694x * 0.125f) + 0.5f);
        int i14 = i13 * 2;
        int i15 = i11 - i14;
        float f6 = this.f4687q;
        if (f6 != -3.4028235E38f) {
            i15 = (int) (i15 * f6);
        }
        int i16 = i15;
        if (i16 <= 0) {
            n.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f4695y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f4695y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f4693w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f4690t) > 0) {
            int i17 = this.f4693w;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f4690t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f4690t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f4680j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f4676f, i16, alignment2, this.f4674d, this.f4675e, true);
        this.E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.E.getLineCount();
        int iMax2 = 0;
        for (int i18 = 0; i18 < lineCount; i18++) {
            iMax2 = Math.max((int) Math.ceil(this.E.getLineWidth(i18)), iMax2);
        }
        if (this.f4687q == -3.4028235E38f || iMax2 >= i16) {
            i16 = iMax2;
        }
        int i19 = i16 + i14;
        float f7 = this.f4685o;
        if (f7 != -3.4028235E38f) {
            int iRound2 = Math.round(i11 * f7);
            int i20 = this.A;
            int i21 = iRound2 + i20;
            int i22 = this.f4686p;
            i6 = 1;
            i7 = 2;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.C);
        } else {
            i6 = 1;
            i7 = 2;
            iMax = ((i11 - i19) / 2) + this.A;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            n.h("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f8 = this.f4682l;
        if (f8 != -3.4028235E38f) {
            if (this.f4683m == 0) {
                iRound = Math.round(i12 * f8) + this.B;
                int i24 = this.f4684n;
                if (i24 == i7) {
                    iRound -= height;
                } else if (i24 == i6) {
                    iRound = ((iRound * 2) - height) / i7;
                }
                i9 = iRound + height;
                i10 = this.D;
                if (i9 > i10) {
                    iRound = i10 - height;
                } else {
                    int i25 = this.B;
                    if (iRound < i25) {
                        i8 = i25;
                    }
                }
            } else {
                int lineBottom = this.E.getLineBottom(0) - this.E.getLineTop(0);
                float f9 = this.f4682l;
                if (f9 >= 0.0f) {
                    iRound = Math.round(f9 * lineBottom) + this.B;
                    i9 = iRound + height;
                    i10 = this.D;
                    if (i9 > i10) {
                    }
                } else {
                    iRound = Math.round((f9 + 1.0f) * lineBottom) + this.D;
                    iRound -= height;
                    i9 = iRound + height;
                    i10 = this.D;
                    if (i9 > i10) {
                    }
                }
            }
            this.E = new StaticLayout(spannableStringBuilder, this.f4676f, i23, alignment2, this.f4674d, this.f4675e, true);
            this.F = new StaticLayout(spannableStringBuilder2, this.f4676f, i23, alignment2, this.f4674d, this.f4675e, true);
            this.G = iMax;
            this.H = i8;
            this.I = i13;
        }
        iRound = (this.D - height) - ((int) (i12 * this.f4696z));
        i8 = iRound;
        this.E = new StaticLayout(spannableStringBuilder, this.f4676f, i23, alignment2, this.f4674d, this.f4675e, true);
        this.F = new StaticLayout(spannableStringBuilder2, this.f4676f, i23, alignment2, this.f4674d, this.f4675e, true);
        this.G = iMax;
        this.H = i8;
        this.I = i13;
    }

    public void b(e2.b bVar, e2.a aVar, float f6, float f7, float f8, Canvas canvas, int i6, int i7, int i8, int i9) {
        int i10;
        boolean z5 = bVar.f9643c == null;
        if (!z5) {
            i10 = -16777216;
        } else if (TextUtils.isEmpty(bVar.f9641a)) {
            return;
        } else {
            i10 = bVar.f9651k ? bVar.f9652l : aVar.f9636c;
        }
        if (a(this.f4679i, bVar.f9641a) && s0.c(this.f4680j, bVar.f9642b) && this.f4681k == bVar.f9643c && this.f4682l == bVar.f9644d && this.f4683m == bVar.f9645e && s0.c(Integer.valueOf(this.f4684n), Integer.valueOf(bVar.f9646f)) && this.f4685o == bVar.f9647g && s0.c(Integer.valueOf(this.f4686p), Integer.valueOf(bVar.f9648h)) && this.f4687q == bVar.f9649i && this.f4688r == bVar.f9650j && this.f4689s == aVar.f9634a && this.f4690t == aVar.f9635b && this.f4691u == i10 && this.f4693w == aVar.f9637d && this.f4692v == aVar.f9638e && s0.c(this.f4676f.getTypeface(), aVar.f9639f) && this.f4694x == f6 && this.f4695y == f7 && this.f4696z == f8 && this.A == i6 && this.B == i7 && this.C == i8 && this.D == i9) {
            d(canvas, z5);
            return;
        }
        this.f4679i = bVar.f9641a;
        this.f4680j = bVar.f9642b;
        this.f4681k = bVar.f9643c;
        this.f4682l = bVar.f9644d;
        this.f4683m = bVar.f9645e;
        this.f4684n = bVar.f9646f;
        this.f4685o = bVar.f9647g;
        this.f4686p = bVar.f9648h;
        this.f4687q = bVar.f9649i;
        this.f4688r = bVar.f9650j;
        this.f4689s = aVar.f9634a;
        this.f4690t = aVar.f9635b;
        this.f4691u = i10;
        this.f4693w = aVar.f9637d;
        this.f4692v = aVar.f9638e;
        this.f4676f.setTypeface(aVar.f9639f);
        this.f4694x = f6;
        this.f4695y = f7;
        this.f4696z = f8;
        this.A = i6;
        this.B = i7;
        this.C = i8;
        this.D = i9;
        if (z5) {
            com.google.android.exoplayer2.util.a.e(this.f4679i);
            g();
        } else {
            com.google.android.exoplayer2.util.a.e(this.f4681k);
            f();
        }
        d(canvas, z5);
    }
}
