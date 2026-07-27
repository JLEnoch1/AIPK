package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.g;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class h60 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final CharSequence f21750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f21751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Layout.Alignment f21752c;

    @Nullable
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public static final h60 r = new b().o("").a();
    private static final String s = p54.t0(0);
    private static final String t = p54.t0(1);
    private static final String u = p54.t0(2);
    private static final String v = p54.t0(3);
    private static final String w = p54.t0(4);
    private static final String x = p54.t0(5);
    private static final String y = p54.t0(6);
    private static final String z = p54.t0(7);
    private static final String A = p54.t0(8);
    private static final String B = p54.t0(9);
    private static final String C = p54.t0(10);
    private static final String D = p54.t0(11);
    private static final String E = p54.t0(12);
    private static final String F = p54.t0(13);
    private static final String G = p54.t0(14);
    private static final String H = p54.t0(15);
    private static final String I = p54.t0(16);
    public static final g.a<h60> J = new g.a() { // from class: g60
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return h60.c(bundle);
        }
    };

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private CharSequence f21753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Bitmap f21754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Layout.Alignment f21755c;

        @Nullable
        private Layout.Alignment d;
        private float e;
        private int f;
        private int g;
        private float h;
        private int i;
        private int j;
        private float k;
        private float l;
        private float m;
        private boolean n;

        @ColorInt
        private int o;
        private int p;
        private float q;

        public h60 a() {
            return new h60(this.f21753a, this.f21755c, this.d, this.f21754b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }

        @CanIgnoreReturnValue
        public b b() {
            this.n = false;
            return this;
        }

        @Pure
        public int c() {
            return this.g;
        }

        @Pure
        public int d() {
            return this.i;
        }

        @Nullable
        @Pure
        public CharSequence e() {
            return this.f21753a;
        }

        @CanIgnoreReturnValue
        public b f(Bitmap bitmap) {
            this.f21754b = bitmap;
            return this;
        }

        @CanIgnoreReturnValue
        public b g(float f) {
            this.m = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b h(float f, int i) {
            this.e = f;
            this.f = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b i(int i) {
            this.g = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b j(@Nullable Layout.Alignment alignment) {
            this.d = alignment;
            return this;
        }

        @CanIgnoreReturnValue
        public b k(float f) {
            this.h = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b l(int i) {
            this.i = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b m(float f) {
            this.q = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b n(float f) {
            this.l = f;
            return this;
        }

        @CanIgnoreReturnValue
        public b o(CharSequence charSequence) {
            this.f21753a = charSequence;
            return this;
        }

        @CanIgnoreReturnValue
        public b p(@Nullable Layout.Alignment alignment) {
            this.f21755c = alignment;
            return this;
        }

        @CanIgnoreReturnValue
        public b q(float f, int i) {
            this.k = f;
            this.j = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b r(int i) {
            this.p = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b s(@ColorInt int i) {
            this.o = i;
            this.n = true;
            return this;
        }

        public b() {
            this.f21753a = null;
            this.f21754b = null;
            this.f21755c = null;
            this.d = null;
            this.e = -3.4028235E38f;
            this.f = Integer.MIN_VALUE;
            this.g = Integer.MIN_VALUE;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = Integer.MIN_VALUE;
            this.k = -3.4028235E38f;
            this.l = -3.4028235E38f;
            this.m = -3.4028235E38f;
            this.n = false;
            this.o = ViewCompat.MEASURED_STATE_MASK;
            this.p = Integer.MIN_VALUE;
        }

        private b(h60 h60Var) {
            this.f21753a = h60Var.f21750a;
            this.f21754b = h60Var.d;
            this.f21755c = h60Var.f21751b;
            this.d = h60Var.f21752c;
            this.e = h60Var.e;
            this.f = h60Var.f;
            this.g = h60Var.g;
            this.h = h60Var.h;
            this.i = h60Var.i;
            this.j = h60Var.n;
            this.k = h60Var.o;
            this.l = h60Var.j;
            this.m = h60Var.k;
            this.n = h60Var.l;
            this.o = h60Var.m;
            this.p = h60Var.p;
            this.q = h60Var.q;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h60 c(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(s);
        if (charSequence != null) {
            bVar.o(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(t);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(u);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(v);
        if (bitmap != null) {
            bVar.f(bitmap);
        }
        String str = w;
        if (bundle.containsKey(str)) {
            String str2 = x;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = y;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = z;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = A;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = C;
        if (bundle.containsKey(str6)) {
            String str7 = B;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = D;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = E;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = F;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(G, false)) {
            bVar.b();
        }
        String str11 = H;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = I;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    public b b() {
        return new b();
    }

    public boolean equals(@Nullable Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || h60.class != obj.getClass()) {
            return false;
        }
        h60 h60Var = (h60) obj;
        return TextUtils.equals(this.f21750a, h60Var.f21750a) && this.f21751b == h60Var.f21751b && this.f21752c == h60Var.f21752c && ((bitmap = this.d) != null ? !((bitmap2 = h60Var.d) == null || !bitmap.sameAs(bitmap2)) : h60Var.d == null) && this.e == h60Var.e && this.f == h60Var.f && this.g == h60Var.g && this.h == h60Var.h && this.i == h60Var.i && this.j == h60Var.j && this.k == h60Var.k && this.l == h60Var.l && this.m == h60Var.m && this.n == h60Var.n && this.o == h60Var.o && this.p == h60Var.p && this.q == h60Var.q;
    }

    public int hashCode() {
        return sl2.b(this.f21750a, this.f21751b, this.f21752c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q));
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(s, this.f21750a);
        bundle.putSerializable(t, this.f21751b);
        bundle.putSerializable(u, this.f21752c);
        bundle.putParcelable(v, this.d);
        bundle.putFloat(w, this.e);
        bundle.putInt(x, this.f);
        bundle.putInt(y, this.g);
        bundle.putFloat(z, this.h);
        bundle.putInt(A, this.i);
        bundle.putInt(B, this.n);
        bundle.putFloat(C, this.o);
        bundle.putFloat(D, this.j);
        bundle.putFloat(E, this.k);
        bundle.putBoolean(G, this.l);
        bundle.putInt(F, this.m);
        bundle.putInt(H, this.p);
        bundle.putFloat(I, this.q);
        return bundle;
    }

    private h60(@Nullable CharSequence charSequence, @Nullable Layout.Alignment alignment, @Nullable Layout.Alignment alignment2, @Nullable Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6) {
        if (charSequence == null) {
            mf.e(bitmap);
        } else {
            mf.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f21750a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f21750a = charSequence.toString();
        } else {
            this.f21750a = null;
        }
        this.f21751b = alignment;
        this.f21752c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
    }
}
