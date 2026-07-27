package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.g;
import com.google.common.base.d;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class iz3 implements g {
    public static final iz3 A;

    @Deprecated
    public static final iz3 B;
    private static final String C;
    private static final String D;
    private static final String E;
    private static final String F;
    private static final String G;
    private static final String H;
    private static final String I;
    private static final String J;
    private static final String K;
    private static final String L;
    private static final String M;
    private static final String N;
    private static final String O;
    private static final String P;
    private static final String Q;
    private static final String R;
    private static final String S;
    private static final String T;
    private static final String U;
    private static final String V;
    private static final String W;
    private static final String X;
    private static final String Y;
    private static final String Z;
    private static final String k0;
    private static final String n0;

    @Deprecated
    public static final g.a<iz3> o0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22906c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final ImmutableList<String> l;
    public final int m;
    public final ImmutableList<String> n;
    public final int o;
    public final int p;
    public final int q;
    public final ImmutableList<String> r;
    public final ImmutableList<String> s;
    public final int t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final ImmutableMap<xy3, gz3> y;
    public final ImmutableSet<Integer> z;

    static {
        iz3 iz3VarA = new a().A();
        A = iz3VarA;
        B = iz3VarA;
        C = p54.t0(1);
        D = p54.t0(2);
        E = p54.t0(3);
        F = p54.t0(4);
        G = p54.t0(5);
        H = p54.t0(6);
        I = p54.t0(7);
        J = p54.t0(8);
        K = p54.t0(9);
        L = p54.t0(10);
        M = p54.t0(11);
        N = p54.t0(12);
        O = p54.t0(13);
        P = p54.t0(14);
        Q = p54.t0(15);
        R = p54.t0(16);
        S = p54.t0(17);
        T = p54.t0(18);
        U = p54.t0(19);
        V = p54.t0(20);
        W = p54.t0(21);
        X = p54.t0(22);
        Y = p54.t0(23);
        Z = p54.t0(24);
        k0 = p54.t0(25);
        n0 = p54.t0(26);
        o0 = new g.a() { // from class: hz3
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return iz3.A(bundle);
            }
        };
    }

    protected iz3(a aVar) {
        this.f22904a = aVar.f22907a;
        this.f22905b = aVar.f22908b;
        this.f22906c = aVar.f22909c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.n;
        this.o = aVar.o;
        this.p = aVar.p;
        this.q = aVar.q;
        this.r = aVar.r;
        this.s = aVar.s;
        this.t = aVar.t;
        this.u = aVar.u;
        this.v = aVar.v;
        this.w = aVar.w;
        this.x = aVar.x;
        this.y = ImmutableMap.copyOf((Map) aVar.y);
        this.z = ImmutableSet.copyOf((Collection) aVar.z);
    }

    public static iz3 A(Bundle bundle) {
        return new a(bundle).A();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        iz3 iz3Var = (iz3) obj;
        return this.f22904a == iz3Var.f22904a && this.f22905b == iz3Var.f22905b && this.f22906c == iz3Var.f22906c && this.d == iz3Var.d && this.e == iz3Var.e && this.f == iz3Var.f && this.g == iz3Var.g && this.h == iz3Var.h && this.k == iz3Var.k && this.i == iz3Var.i && this.j == iz3Var.j && this.l.equals(iz3Var.l) && this.m == iz3Var.m && this.n.equals(iz3Var.n) && this.o == iz3Var.o && this.p == iz3Var.p && this.q == iz3Var.q && this.r.equals(iz3Var.r) && this.s.equals(iz3Var.s) && this.t == iz3Var.t && this.u == iz3Var.u && this.v == iz3Var.v && this.w == iz3Var.w && this.x == iz3Var.x && this.y.equals(iz3Var.y) && this.z.equals(iz3Var.z);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((this.f22904a + 31) * 31) + this.f22905b) * 31) + this.f22906c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.k ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + this.l.hashCode()) * 31) + this.m) * 31) + this.n.hashCode()) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31) + this.r.hashCode()) * 31) + this.s.hashCode()) * 31) + this.t) * 31) + this.u) * 31) + (this.v ? 1 : 0)) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + this.y.hashCode()) * 31) + this.z.hashCode();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(H, this.f22904a);
        bundle.putInt(I, this.f22905b);
        bundle.putInt(J, this.f22906c);
        bundle.putInt(K, this.d);
        bundle.putInt(L, this.e);
        bundle.putInt(M, this.f);
        bundle.putInt(N, this.g);
        bundle.putInt(O, this.h);
        bundle.putInt(P, this.i);
        bundle.putInt(Q, this.j);
        bundle.putBoolean(R, this.k);
        bundle.putStringArray(S, (String[]) this.l.toArray(new String[0]));
        bundle.putInt(k0, this.m);
        bundle.putStringArray(C, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(D, this.o);
        bundle.putInt(T, this.p);
        bundle.putInt(U, this.q);
        bundle.putStringArray(V, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(E, (String[]) this.s.toArray(new String[0]));
        bundle.putInt(F, this.t);
        bundle.putInt(n0, this.u);
        bundle.putBoolean(G, this.v);
        bundle.putBoolean(W, this.w);
        bundle.putBoolean(X, this.x);
        bundle.putParcelableArrayList(Y, pq.d(this.y.values()));
        bundle.putIntArray(Z, Ints.n(this.z));
        return bundle;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22909c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private ImmutableList<String> l;
        private int m;
        private ImmutableList<String> n;
        private int o;
        private int p;
        private int q;
        private ImmutableList<String> r;
        private ImmutableList<String> s;
        private int t;
        private int u;
        private boolean v;
        private boolean w;
        private boolean x;
        private HashMap<xy3, gz3> y;
        private HashSet<Integer> z;

        @Deprecated
        public a() {
            this.f22907a = Integer.MAX_VALUE;
            this.f22908b = Integer.MAX_VALUE;
            this.f22909c = Integer.MAX_VALUE;
            this.d = Integer.MAX_VALUE;
            this.i = Integer.MAX_VALUE;
            this.j = Integer.MAX_VALUE;
            this.k = true;
            this.l = ImmutableList.of();
            this.m = 0;
            this.n = ImmutableList.of();
            this.o = 0;
            this.p = Integer.MAX_VALUE;
            this.q = Integer.MAX_VALUE;
            this.r = ImmutableList.of();
            this.s = ImmutableList.of();
            this.t = 0;
            this.u = 0;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = new HashMap<>();
            this.z = new HashSet<>();
        }

        @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
        private void B(iz3 iz3Var) {
            this.f22907a = iz3Var.f22904a;
            this.f22908b = iz3Var.f22905b;
            this.f22909c = iz3Var.f22906c;
            this.d = iz3Var.d;
            this.e = iz3Var.e;
            this.f = iz3Var.f;
            this.g = iz3Var.g;
            this.h = iz3Var.h;
            this.i = iz3Var.i;
            this.j = iz3Var.j;
            this.k = iz3Var.k;
            this.l = iz3Var.l;
            this.m = iz3Var.m;
            this.n = iz3Var.n;
            this.o = iz3Var.o;
            this.p = iz3Var.p;
            this.q = iz3Var.q;
            this.r = iz3Var.r;
            this.s = iz3Var.s;
            this.t = iz3Var.t;
            this.u = iz3Var.u;
            this.v = iz3Var.v;
            this.w = iz3Var.w;
            this.x = iz3Var.x;
            this.z = new HashSet<>(iz3Var.z);
            this.y = new HashMap<>(iz3Var.y);
        }

        private static ImmutableList<String> C(String[] strArr) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (String str : (String[]) mf.e(strArr)) {
                aVarBuilder.a(p54.G0((String) mf.e(str)));
            }
            return aVarBuilder.l();
        }

        @RequiresApi(19)
        private void F(Context context) {
            CaptioningManager captioningManager;
            if ((p54.f25124a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.t = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.s = ImmutableList.of(p54.Y(locale));
                }
            }
        }

        public iz3 A() {
            return new iz3(this);
        }

        @CanIgnoreReturnValue
        protected a D(iz3 iz3Var) {
            B(iz3Var);
            return this;
        }

        @CanIgnoreReturnValue
        public a E(Context context) {
            if (p54.f25124a >= 19) {
                F(context);
            }
            return this;
        }

        @CanIgnoreReturnValue
        public a G(int i, int i2, boolean z) {
            this.i = i;
            this.j = i2;
            this.k = z;
            return this;
        }

        @CanIgnoreReturnValue
        public a H(Context context, boolean z) {
            Point pointO = p54.O(context);
            return G(pointO.x, pointO.y, z);
        }

        public a(Context context) {
            this();
            E(context);
            H(context, true);
        }

        protected a(iz3 iz3Var) {
            B(iz3Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected a(Bundle bundle) {
            ImmutableList immutableListB;
            String str = iz3.H;
            iz3 iz3Var = iz3.A;
            this.f22907a = bundle.getInt(str, iz3Var.f22904a);
            this.f22908b = bundle.getInt(iz3.I, iz3Var.f22905b);
            this.f22909c = bundle.getInt(iz3.J, iz3Var.f22906c);
            this.d = bundle.getInt(iz3.K, iz3Var.d);
            this.e = bundle.getInt(iz3.L, iz3Var.e);
            this.f = bundle.getInt(iz3.M, iz3Var.f);
            this.g = bundle.getInt(iz3.N, iz3Var.g);
            this.h = bundle.getInt(iz3.O, iz3Var.h);
            this.i = bundle.getInt(iz3.P, iz3Var.i);
            this.j = bundle.getInt(iz3.Q, iz3Var.j);
            this.k = bundle.getBoolean(iz3.R, iz3Var.k);
            this.l = ImmutableList.copyOf((String[]) d.a(bundle.getStringArray(iz3.S), new String[0]));
            this.m = bundle.getInt(iz3.k0, iz3Var.m);
            this.n = C((String[]) d.a(bundle.getStringArray(iz3.C), new String[0]));
            this.o = bundle.getInt(iz3.D, iz3Var.o);
            this.p = bundle.getInt(iz3.T, iz3Var.p);
            this.q = bundle.getInt(iz3.U, iz3Var.q);
            this.r = ImmutableList.copyOf((String[]) d.a(bundle.getStringArray(iz3.V), new String[0]));
            this.s = C((String[]) d.a(bundle.getStringArray(iz3.E), new String[0]));
            this.t = bundle.getInt(iz3.F, iz3Var.t);
            this.u = bundle.getInt(iz3.n0, iz3Var.u);
            this.v = bundle.getBoolean(iz3.G, iz3Var.v);
            this.w = bundle.getBoolean(iz3.W, iz3Var.w);
            this.x = bundle.getBoolean(iz3.X, iz3Var.x);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(iz3.Y);
            if (parcelableArrayList == null) {
                immutableListB = ImmutableList.of();
            } else {
                immutableListB = pq.b(gz3.e, parcelableArrayList);
            }
            this.y = new HashMap<>();
            for (int i = 0; i < immutableListB.size(); i++) {
                gz3 gz3Var = (gz3) immutableListB.get(i);
                this.y.put(gz3Var.f21695a, gz3Var);
            }
            int[] iArr = (int[]) d.a(bundle.getIntArray(iz3.Z), new int[0]);
            this.z = new HashSet<>();
            for (int i2 : iArr) {
                this.z.add(Integer.valueOf(i2));
            }
        }
    }
}
