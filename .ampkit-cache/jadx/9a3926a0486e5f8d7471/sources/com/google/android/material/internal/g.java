package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f5413n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f5414o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Constructor f5415p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Object f5416q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f5417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f5418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5419c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5421e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5428l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5420d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f5422f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5423g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5424h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5425i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5426j = f5413n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5427k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f5429m = null;

    static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f5413n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private g(CharSequence charSequence, TextPaint textPaint, int i6) {
        this.f5417a = charSequence;
        this.f5418b = textPaint;
        this.f5419c = i6;
        this.f5421e = charSequence.length();
    }

    private void b() throws a {
        if (f5414o) {
            return;
        }
        try {
            f5416q = this.f5428l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f5415p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f5414o = true;
        } catch (Exception e6) {
            throw new a(e6);
        }
    }

    public static g c(CharSequence charSequence, TextPaint textPaint, int i6) {
        return new g(charSequence, textPaint, i6);
    }

    public StaticLayout a() throws a {
        if (this.f5417a == null) {
            this.f5417a = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        int iMax = Math.max(0, this.f5419c);
        CharSequence charSequenceEllipsize = this.f5417a;
        if (this.f5423g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f5418b, iMax, this.f5429m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f5421e);
        this.f5421e = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            b();
            try {
                return (StaticLayout) ((Constructor) d0.i.c(f5415p)).newInstance(charSequenceEllipsize, Integer.valueOf(this.f5420d), Integer.valueOf(this.f5421e), this.f5418b, Integer.valueOf(iMax), this.f5422f, d0.i.c(f5416q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f5427k), null, Integer.valueOf(iMax), Integer.valueOf(this.f5423g));
            } catch (Exception e6) {
                throw new a(e6);
            }
        }
        if (this.f5428l && this.f5423g == 1) {
            this.f5422f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f5420d, iMin, this.f5418b, iMax);
        builderObtain.setAlignment(this.f5422f);
        builderObtain.setIncludePad(this.f5427k);
        builderObtain.setTextDirection(this.f5428l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f5429m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f5423g);
        float f6 = this.f5424h;
        if (f6 != 0.0f || this.f5425i != 1.0f) {
            builderObtain.setLineSpacing(f6, this.f5425i);
        }
        if (this.f5423g > 1) {
            builderObtain.setHyphenationFrequency(this.f5426j);
        }
        return builderObtain.build();
    }

    public g d(Layout.Alignment alignment) {
        this.f5422f = alignment;
        return this;
    }

    public g e(TextUtils.TruncateAt truncateAt) {
        this.f5429m = truncateAt;
        return this;
    }

    public g f(int i6) {
        this.f5426j = i6;
        return this;
    }

    public g g(boolean z5) {
        this.f5427k = z5;
        return this;
    }

    public g h(boolean z5) {
        this.f5428l = z5;
        return this;
    }

    public g i(float f6, float f7) {
        this.f5424h = f6;
        this.f5425i = f7;
        return this;
    }

    public g j(int i6) {
        this.f5423g = i6;
        return this;
    }
}
