package o2;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.s0;
import com.google.common.collect.c1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import o2.a;
import o2.h;
import o2.j;
import o2.l;
import okhttp3.internal.http2.Http2;
import w1.x0;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f12581g = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c1 f12582h = c1.from(new Comparator() { // from class: o2.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.w((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c1 f12583i = c1.from(new Comparator() { // from class: o2.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.x((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.b f12584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference f12585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12586f;

    protected static final class a implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f12588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f12589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12591e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f12592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f12594h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f12595k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f12596l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f12597m;

        public a(s0 s0Var, c cVar, int i6) {
            this.f12589c = cVar;
            this.f12588b = f.z(s0Var.f4175c);
            int i7 = 0;
            this.f12590d = f.t(i6, false);
            this.f12591e = f.q(s0Var, cVar.f12677a, false);
            boolean z5 = true;
            this.f12594h = (s0Var.f4176d & 1) != 0;
            int i8 = s0Var.A;
            this.f12595k = i8;
            this.f12596l = s0Var.B;
            int i9 = s0Var.f4180h;
            this.f12597m = i9;
            if ((i9 != -1 && i9 > cVar.f12615y) || (i8 != -1 && i8 > cVar.f12614x)) {
                z5 = false;
            }
            this.f12587a = z5;
            String[] strArrD0 = com.google.android.exoplayer2.util.s0.d0();
            int i10 = 0;
            while (true) {
                if (i10 >= strArrD0.length) {
                    i10 = Integer.MAX_VALUE;
                    break;
                }
                int iQ = f.q(s0Var, strArrD0[i10], false);
                if (iQ > 0) {
                    i7 = iQ;
                    break;
                }
                i10++;
            }
            this.f12592f = i10;
            this.f12593g = i7;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            c1 c1VarReverse = (this.f12587a && this.f12590d) ? f.f12582h : f.f12582h.reverse();
            com.google.common.collect.n nVarE = com.google.common.collect.n.i().f(this.f12590d, aVar.f12590d).d(this.f12591e, aVar.f12591e).f(this.f12587a, aVar.f12587a).e(Integer.valueOf(this.f12597m), Integer.valueOf(aVar.f12597m), this.f12589c.D ? f.f12582h.reverse() : f.f12583i).f(this.f12594h, aVar.f12594h).e(Integer.valueOf(this.f12592f), Integer.valueOf(aVar.f12592f), c1.natural().reverse()).d(this.f12593g, aVar.f12593g).e(Integer.valueOf(this.f12595k), Integer.valueOf(aVar.f12595k), c1VarReverse).e(Integer.valueOf(this.f12596l), Integer.valueOf(aVar.f12596l), c1VarReverse);
            Integer numValueOf = Integer.valueOf(this.f12597m);
            Integer numValueOf2 = Integer.valueOf(aVar.f12597m);
            if (!com.google.android.exoplayer2.util.s0.c(this.f12588b, aVar.f12588b)) {
                c1VarReverse = f.f12583i;
            }
            return nVarE.e(numValueOf, numValueOf2, c1VarReverse).h();
        }
    }

    protected static final class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f12598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12599b;

        public b(s0 s0Var, int i6) {
            this.f12598a = (s0Var.f4176d & 1) != 0;
            this.f12599b = f.t(i6, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return com.google.common.collect.n.i().f(this.f12599b, bVar.f12599b).f(this.f12598a, bVar.f12598a).h();
        }
    }

    public static final class c extends l {
        public final boolean A;
        public final boolean B;
        public final boolean C;
        public final boolean D;
        public final boolean E;
        public final boolean F;
        public final int G;
        private final SparseArray H;
        private final SparseBooleanArray I;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f12600h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f12601k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f12602l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f12603m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f12604n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f12605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f12606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f12607q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f12608r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final boolean f12609s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final boolean f12610t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final int f12611u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f12612v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final boolean f12613w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f12614x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f12615y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final boolean f12616z;
        public static final c J = new d().a();
        public static final Parcelable.Creator<c> CREATOR = new a();

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i6) {
                return new c[i6];
            }
        }

        c(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z5, boolean z6, boolean z7, int i14, int i15, boolean z8, String str, int i16, int i17, boolean z9, boolean z10, boolean z11, boolean z12, String str2, int i18, boolean z13, int i19, boolean z14, boolean z15, boolean z16, int i20, SparseArray sparseArray, SparseBooleanArray sparseBooleanArray) {
            super(str, str2, i18, z13, i19);
            this.f12600h = i6;
            this.f12601k = i7;
            this.f12602l = i8;
            this.f12603m = i9;
            this.f12604n = i10;
            this.f12605o = i11;
            this.f12606p = i12;
            this.f12607q = i13;
            this.f12608r = z5;
            this.f12609s = z6;
            this.f12610t = z7;
            this.f12611u = i14;
            this.f12612v = i15;
            this.f12613w = z8;
            this.f12614x = i16;
            this.f12615y = i17;
            this.f12616z = z9;
            this.A = z10;
            this.B = z11;
            this.C = z12;
            this.D = z14;
            this.E = z15;
            this.F = z16;
            this.G = i20;
            this.H = sparseArray;
            this.I = sparseBooleanArray;
        }

        private static boolean e(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i6 = 0; i6 < size; i6++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i6)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean f(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i6 = 0; i6 < size; i6++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i6));
                if (iIndexOfKey < 0 || !g((Map) sparseArray.valueAt(i6), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean g(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                y0 y0Var = (y0) entry.getKey();
                if (!map2.containsKey(y0Var) || !com.google.android.exoplayer2.util.s0.c(entry.getValue(), map2.get(y0Var))) {
                    return false;
                }
            }
            return true;
        }

        public static c h(Context context) {
            return new d(context).a();
        }

        private static SparseArray l(Parcel parcel) {
            int i6 = parcel.readInt();
            SparseArray sparseArray = new SparseArray(i6);
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                HashMap map = new HashMap(i9);
                for (int i10 = 0; i10 < i9; i10++) {
                    map.put((y0) com.google.android.exoplayer2.util.a.e((y0) parcel.readParcelable(y0.class.getClassLoader())), (e) parcel.readParcelable(e.class.getClassLoader()));
                }
                sparseArray.put(i8, map);
            }
            return sparseArray;
        }

        private static void m(Parcel parcel, SparseArray sparseArray) {
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i6 = 0; i6 < size; i6++) {
                int iKeyAt = sparseArray.keyAt(i6);
                Map map = (Map) sparseArray.valueAt(i6);
                int size2 = map.size();
                parcel.writeInt(iKeyAt);
                parcel.writeInt(size2);
                for (Map.Entry entry : map.entrySet()) {
                    parcel.writeParcelable((Parcelable) entry.getKey(), 0);
                    parcel.writeParcelable((Parcelable) entry.getValue(), 0);
                }
            }
        }

        @Override // o2.l, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // o2.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return super.equals(obj) && this.f12600h == cVar.f12600h && this.f12601k == cVar.f12601k && this.f12602l == cVar.f12602l && this.f12603m == cVar.f12603m && this.f12604n == cVar.f12604n && this.f12605o == cVar.f12605o && this.f12606p == cVar.f12606p && this.f12607q == cVar.f12607q && this.f12608r == cVar.f12608r && this.f12609s == cVar.f12609s && this.f12610t == cVar.f12610t && this.f12613w == cVar.f12613w && this.f12611u == cVar.f12611u && this.f12612v == cVar.f12612v && this.f12614x == cVar.f12614x && this.f12615y == cVar.f12615y && this.f12616z == cVar.f12616z && this.A == cVar.A && this.B == cVar.B && this.C == cVar.C && this.D == cVar.D && this.E == cVar.E && this.F == cVar.F && this.G == cVar.G && e(this.I, cVar.I) && f(this.H, cVar.H);
        }

        @Override // o2.l
        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.f12600h) * 31) + this.f12601k) * 31) + this.f12602l) * 31) + this.f12603m) * 31) + this.f12604n) * 31) + this.f12605o) * 31) + this.f12606p) * 31) + this.f12607q) * 31) + (this.f12608r ? 1 : 0)) * 31) + (this.f12609s ? 1 : 0)) * 31) + (this.f12610t ? 1 : 0)) * 31) + (this.f12613w ? 1 : 0)) * 31) + this.f12611u) * 31) + this.f12612v) * 31) + this.f12614x) * 31) + this.f12615y) * 31) + (this.f12616z ? 1 : 0)) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + this.G;
        }

        public final boolean i(int i6) {
            return this.I.get(i6);
        }

        public final e j(int i6, y0 y0Var) {
            Map map = (Map) this.H.get(i6);
            if (map != null) {
                return (e) map.get(y0Var);
            }
            return null;
        }

        public final boolean k(int i6, y0 y0Var) {
            Map map = (Map) this.H.get(i6);
            return map != null && map.containsKey(y0Var);
        }

        @Override // o2.l, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f12600h);
            parcel.writeInt(this.f12601k);
            parcel.writeInt(this.f12602l);
            parcel.writeInt(this.f12603m);
            parcel.writeInt(this.f12604n);
            parcel.writeInt(this.f12605o);
            parcel.writeInt(this.f12606p);
            parcel.writeInt(this.f12607q);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.f12608r);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.f12609s);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.f12610t);
            parcel.writeInt(this.f12611u);
            parcel.writeInt(this.f12612v);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.f12613w);
            parcel.writeInt(this.f12614x);
            parcel.writeInt(this.f12615y);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.f12616z);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.A);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.B);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.C);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.D);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.E);
            com.google.android.exoplayer2.util.s0.X0(parcel, this.F);
            parcel.writeInt(this.G);
            m(parcel, this.H);
            parcel.writeSparseBooleanArray(this.I);
        }

        c(Parcel parcel) {
            super(parcel);
            this.f12600h = parcel.readInt();
            this.f12601k = parcel.readInt();
            this.f12602l = parcel.readInt();
            this.f12603m = parcel.readInt();
            this.f12604n = parcel.readInt();
            this.f12605o = parcel.readInt();
            this.f12606p = parcel.readInt();
            this.f12607q = parcel.readInt();
            this.f12608r = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.f12609s = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.f12610t = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.f12611u = parcel.readInt();
            this.f12612v = parcel.readInt();
            this.f12613w = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.f12614x = parcel.readInt();
            this.f12615y = parcel.readInt();
            this.f12616z = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.A = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.B = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.C = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.D = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.E = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.F = com.google.android.exoplayer2.util.s0.D0(parcel);
            this.G = parcel.readInt();
            this.H = l(parcel);
            this.I = (SparseBooleanArray) com.google.android.exoplayer2.util.s0.j(parcel.readSparseBooleanArray());
        }
    }

    public static final class d extends l.b {
        private boolean A;
        private boolean B;
        private int C;
        private final SparseArray D;
        private final SparseBooleanArray E;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12617f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f12618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f12619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f12621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f12622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f12623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f12624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f12625n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f12626o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f12627p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f12628q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f12629r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f12630s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12631t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f12632u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f12633v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f12634w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f12635x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f12636y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f12637z;

        public d() {
            e();
            this.D = new SparseArray();
            this.E = new SparseBooleanArray();
        }

        private void e() {
            this.f12617f = Integer.MAX_VALUE;
            this.f12618g = Integer.MAX_VALUE;
            this.f12619h = Integer.MAX_VALUE;
            this.f12620i = Integer.MAX_VALUE;
            this.f12625n = true;
            this.f12626o = false;
            this.f12627p = true;
            this.f12628q = Integer.MAX_VALUE;
            this.f12629r = Integer.MAX_VALUE;
            this.f12630s = true;
            this.f12631t = Integer.MAX_VALUE;
            this.f12632u = Integer.MAX_VALUE;
            this.f12633v = true;
            this.f12634w = false;
            this.f12635x = false;
            this.f12636y = false;
            this.f12637z = false;
            this.A = false;
            this.B = true;
            this.C = 0;
        }

        @Override // o2.l.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public c a() {
            return new c(this.f12617f, this.f12618g, this.f12619h, this.f12620i, this.f12621j, this.f12622k, this.f12623l, this.f12624m, this.f12625n, this.f12626o, this.f12627p, this.f12628q, this.f12629r, this.f12630s, this.f12682a, this.f12631t, this.f12632u, this.f12633v, this.f12634w, this.f12635x, this.f12636y, this.f12683b, this.f12684c, this.f12685d, this.f12686e, this.f12637z, this.A, this.B, this.C, this.D, this.E);
        }

        @Override // o2.l.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public d b(Context context) {
            super.b(context);
            return this;
        }

        public d g(int i6, int i7, boolean z5) {
            this.f12628q = i6;
            this.f12629r = i7;
            this.f12630s = z5;
            return this;
        }

        public d h(Context context, boolean z5) {
            Point pointM = com.google.android.exoplayer2.util.s0.M(context);
            return g(pointM.x, pointM.y, z5);
        }

        public d(Context context) {
            super(context);
            e();
            this.D = new SparseArray();
            this.E = new SparseBooleanArray();
            h(context, true);
        }
    }

    public static final class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f12639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f12641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12642e;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i6) {
                return new e[i6];
            }
        }

        public e(int i6, int... iArr) {
            this(i6, iArr, 2, 0);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean e(int i6) {
            for (int i7 : this.f12639b) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f12638a == eVar.f12638a && Arrays.equals(this.f12639b, eVar.f12639b) && this.f12641d == eVar.f12641d && this.f12642e == eVar.f12642e;
        }

        public int hashCode() {
            return (((((this.f12638a * 31) + Arrays.hashCode(this.f12639b)) * 31) + this.f12641d) * 31) + this.f12642e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f12638a);
            parcel.writeInt(this.f12639b.length);
            parcel.writeIntArray(this.f12639b);
            parcel.writeInt(this.f12641d);
            parcel.writeInt(this.f12642e);
        }

        public e(int i6, int[] iArr, int i7, int i8) {
            this.f12638a = i6;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f12639b = iArrCopyOf;
            this.f12640c = iArr.length;
            this.f12641d = i7;
            this.f12642e = i8;
            Arrays.sort(iArrCopyOf);
        }

        e(Parcel parcel) {
            this.f12638a = parcel.readInt();
            int i6 = parcel.readByte();
            this.f12640c = i6;
            int[] iArr = new int[i6];
            this.f12639b = iArr;
            parcel.readIntArray(iArr);
            this.f12641d = parcel.readInt();
            this.f12642e = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: o2.f$f, reason: collision with other inner class name */
    protected static final class C0201f implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f12648f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12649g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f12650h;

        public C0201f(s0 s0Var, c cVar, int i6, String str) {
            boolean z5 = false;
            this.f12644b = f.t(i6, false);
            int i7 = s0Var.f4176d & (~cVar.f12681e);
            boolean z6 = (i7 & 1) != 0;
            this.f12645c = z6;
            boolean z7 = (i7 & 2) != 0;
            this.f12646d = z7;
            int iQ = f.q(s0Var, cVar.f12678b, cVar.f12680d);
            this.f12647e = iQ;
            int iBitCount = Integer.bitCount(s0Var.f4177e & cVar.f12679c);
            this.f12648f = iBitCount;
            this.f12650h = (s0Var.f4177e & 1088) != 0;
            int iQ2 = f.q(s0Var, str, f.z(str) == null);
            this.f12649g = iQ2;
            if (iQ > 0 || ((cVar.f12678b == null && iBitCount > 0) || z6 || (z7 && iQ2 > 0))) {
                z5 = true;
            }
            this.f12643a = z5;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0201f c0201f) {
            com.google.common.collect.n nVarD = com.google.common.collect.n.i().f(this.f12644b, c0201f.f12644b).d(this.f12647e, c0201f.f12647e).d(this.f12648f, c0201f.f12648f).f(this.f12645c, c0201f.f12645c).e(Boolean.valueOf(this.f12646d), Boolean.valueOf(c0201f.f12646d), this.f12647e == 0 ? c1.natural() : c1.natural().reverse()).d(this.f12649g, c0201f.f12649g);
            if (this.f12648f == 0) {
                nVarD = nVarD.g(this.f12650h, c0201f.f12650h);
            }
            return nVarD.h();
        }
    }

    protected static final class g implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f12652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f12654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f12656f;

        /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public g(s0 s0Var, c cVar, int i6, boolean z5) {
            boolean z6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            this.f12652b = cVar;
            boolean z7 = true;
            if (!z5 || (((i10 = s0Var.f4189s) != -1 && i10 > cVar.f12600h) || ((i11 = s0Var.f4190t) != -1 && i11 > cVar.f12601k))) {
                z6 = false;
            } else {
                float f6 = s0Var.f4191u;
                if ((f6 == -1.0f || f6 <= cVar.f12602l) && ((i12 = s0Var.f4180h) == -1 || i12 <= cVar.f12603m)) {
                    z6 = true;
                }
            }
            this.f12651a = z6;
            if (!z5 || (((i7 = s0Var.f4189s) != -1 && i7 < cVar.f12604n) || ((i8 = s0Var.f4190t) != -1 && i8 < cVar.f12605o))) {
                z7 = false;
            } else {
                float f7 = s0Var.f4191u;
                if ((f7 != -1.0f && f7 < cVar.f12606p) || ((i9 = s0Var.f4180h) != -1 && i9 < cVar.f12607q)) {
                }
            }
            this.f12653c = z7;
            this.f12654d = f.t(i6, false);
            this.f12655e = s0Var.f4180h;
            this.f12656f = s0Var.g();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            c1 c1VarReverse = (this.f12651a && this.f12654d) ? f.f12582h : f.f12582h.reverse();
            return com.google.common.collect.n.i().f(this.f12654d, gVar.f12654d).f(this.f12651a, gVar.f12651a).f(this.f12653c, gVar.f12653c).e(Integer.valueOf(this.f12655e), Integer.valueOf(gVar.f12655e), this.f12652b.D ? f.f12582h.reverse() : f.f12583i).e(Integer.valueOf(this.f12656f), Integer.valueOf(gVar.f12656f), c1VarReverse).e(Integer.valueOf(this.f12655e), Integer.valueOf(gVar.f12655e), c1VarReverse).h();
        }
    }

    public f(Context context) {
        this(context, new a.d());
    }

    private static boolean A(int[][] iArr, y0 y0Var, j jVar) {
        if (jVar == null) {
            return false;
        }
        int iF = y0Var.f(jVar.k());
        for (int i6 = 0; i6 < jVar.length(); i6++) {
            if (o1.f(iArr[iF][jVar.f(i6)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private static j.a B(y0 y0Var, int[][] iArr, int i6, c cVar) {
        y0 y0Var2 = y0Var;
        c cVar2 = cVar;
        int i7 = cVar2.f12610t ? 24 : 16;
        boolean z5 = cVar2.f12609s && (i6 & i7) != 0;
        int i8 = 0;
        while (i8 < y0Var2.f14514a) {
            x0 x0VarE = y0Var2.e(i8);
            int i9 = i8;
            int[] iArrP = p(x0VarE, iArr[i8], z5, i7, cVar2.f12600h, cVar2.f12601k, cVar2.f12602l, cVar2.f12603m, cVar2.f12604n, cVar2.f12605o, cVar2.f12606p, cVar2.f12607q, cVar2.f12611u, cVar2.f12612v, cVar2.f12613w);
            if (iArrP.length > 0) {
                return new j.a(x0VarE, iArrP);
            }
            i8 = i9 + 1;
            y0Var2 = y0Var;
            cVar2 = cVar;
        }
        return null;
    }

    private static j.a E(y0 y0Var, int[][] iArr, c cVar) {
        int i6 = -1;
        x0 x0Var = null;
        g gVar = null;
        for (int i7 = 0; i7 < y0Var.f14514a; i7++) {
            x0 x0VarE = y0Var.e(i7);
            List listS = s(x0VarE, cVar.f12611u, cVar.f12612v, cVar.f12613w);
            int[] iArr2 = iArr[i7];
            for (int i8 = 0; i8 < x0VarE.f14506a; i8++) {
                s0 s0VarE = x0VarE.e(i8);
                if ((s0VarE.f4177e & Http2.INITIAL_MAX_FRAME_SIZE) == 0 && t(iArr2[i8], cVar.F)) {
                    g gVar2 = new g(s0VarE, cVar, iArr2[i8], listS.contains(Integer.valueOf(i8)));
                    if ((gVar2.f12651a || cVar.f12608r) && (gVar == null || gVar2.compareTo(gVar) > 0)) {
                        x0Var = x0VarE;
                        i6 = i8;
                        gVar = gVar2;
                    }
                }
            }
        }
        if (x0Var == null) {
            return null;
        }
        return new j.a(x0Var, i6);
    }

    private static void m(x0 x0Var, int[] iArr, int i6, String str, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) list.get(size)).intValue();
            if (!v(x0Var.e(iIntValue), str, iArr[iIntValue], i6, i7, i8, i9, i10, i11, i12, i13, i14)) {
                list.remove(size);
            }
        }
    }

    private static int[] n(x0 x0Var, int[] iArr, int i6, int i7, boolean z5, boolean z6, boolean z7) {
        s0 s0VarE = x0Var.e(i6);
        int[] iArr2 = new int[x0Var.f14506a];
        int i8 = 0;
        for (int i9 = 0; i9 < x0Var.f14506a; i9++) {
            if (i9 == i6 || u(x0Var.e(i9), iArr[i9], s0VarE, i7, z5, z6, z7)) {
                iArr2[i8] = i9;
                i8++;
            }
        }
        return Arrays.copyOf(iArr2, i8);
    }

    private static int o(x0 x0Var, int[] iArr, int i6, String str, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, List list) {
        int i15 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            int iIntValue = ((Integer) list.get(i16)).intValue();
            if (v(x0Var.e(iIntValue), str, iArr[iIntValue], i6, i7, i8, i9, i10, i11, i12, i13, i14)) {
                i15++;
            }
        }
        return i15;
    }

    private static int[] p(x0 x0Var, int[] iArr, boolean z5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z6) {
        String str;
        int i17;
        int i18;
        HashSet hashSet;
        if (x0Var.f14506a < 2) {
            return f12581g;
        }
        List listS = s(x0Var, i15, i16, z6);
        if (listS.size() < 2) {
            return f12581g;
        }
        if (z5) {
            str = null;
        } else {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i19 = 0;
            int i20 = 0;
            while (i20 < listS.size()) {
                String str3 = x0Var.e(((Integer) listS.get(i20)).intValue()).f4184n;
                if (hashSet2.add(str3)) {
                    i17 = i19;
                    i18 = i20;
                    hashSet = hashSet2;
                    int iO = o(x0Var, iArr, i6, str3, i7, i8, i9, i10, i11, i12, i13, i14, listS);
                    if (iO > i17) {
                        i19 = iO;
                        str2 = str3;
                    }
                    i20 = i18 + 1;
                    hashSet2 = hashSet;
                } else {
                    i17 = i19;
                    i18 = i20;
                    hashSet = hashSet2;
                }
                i19 = i17;
                i20 = i18 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        }
        m(x0Var, iArr, i6, str, i7, i8, i9, i10, i11, i12, i13, i14, listS);
        return listS.size() < 2 ? f12581g : com.google.common.primitives.b.h(listS);
    }

    protected static int q(s0 s0Var, String str, boolean z5) {
        if (!TextUtils.isEmpty(str) && str.equals(s0Var.f4175c)) {
            return 4;
        }
        String strZ = z(str);
        String strZ2 = z(s0Var.f4175c);
        if (strZ2 == null || strZ == null) {
            return (z5 && strZ2 == null) ? 1 : 0;
        }
        if (strZ2.startsWith(strZ) || strZ.startsWith(strZ2)) {
            return 3;
        }
        return com.google.android.exoplayer2.util.s0.L0(strZ2, "-")[0].equals(com.google.android.exoplayer2.util.s0.L0(strZ, "-")[0]) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Point r(boolean z5, int i6, int i7, int i8, int i9) {
        if (z5) {
            if ((i8 > i9) == (i6 > i7)) {
                i7 = i6;
                i6 = i7;
            }
        }
        int i10 = i8 * i6;
        int i11 = i9 * i7;
        return i10 >= i11 ? new Point(i7, com.google.android.exoplayer2.util.s0.l(i11, i8)) : new Point(com.google.android.exoplayer2.util.s0.l(i10, i9), i6);
    }

    private static List s(x0 x0Var, int i6, int i7, boolean z5) {
        int i8;
        ArrayList arrayList = new ArrayList(x0Var.f14506a);
        for (int i9 = 0; i9 < x0Var.f14506a; i9++) {
            arrayList.add(Integer.valueOf(i9));
        }
        if (i6 != Integer.MAX_VALUE && i7 != Integer.MAX_VALUE) {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < x0Var.f14506a; i11++) {
                s0 s0VarE = x0Var.e(i11);
                int i12 = s0VarE.f4189s;
                if (i12 > 0 && (i8 = s0VarE.f4190t) > 0) {
                    Point pointR = r(z5, i6, i7, i12, i8);
                    int i13 = s0VarE.f4189s;
                    int i14 = s0VarE.f4190t;
                    int i15 = i13 * i14;
                    if (i13 >= ((int) (pointR.x * 0.98f)) && i14 >= ((int) (pointR.y * 0.98f)) && i15 < i10) {
                        i10 = i15;
                    }
                }
            }
            if (i10 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iG = x0Var.e(((Integer) arrayList.get(size)).intValue()).g();
                    if (iG == -1 || iG > i10) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    protected static boolean t(int i6, boolean z5) {
        int iD = o1.d(i6);
        return iD == 4 || (z5 && iD == 3);
    }

    private static boolean u(s0 s0Var, int i6, s0 s0Var2, int i7, boolean z5, boolean z6, boolean z7) {
        int i8;
        String str;
        int i9;
        if (!t(i6, false)) {
            return false;
        }
        int i10 = s0Var.f4180h;
        if (i10 != -1 && i10 > i7) {
            return false;
        }
        if (!z7 && ((i9 = s0Var.A) == -1 || i9 != s0Var2.A)) {
            return false;
        }
        if (z5 || ((str = s0Var.f4184n) != null && TextUtils.equals(str, s0Var2.f4184n))) {
            return z6 || ((i8 = s0Var.B) != -1 && i8 == s0Var2.B);
        }
        return false;
    }

    private static boolean v(s0 s0Var, String str, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        if ((s0Var.f4177e & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !t(i6, false) || (i6 & i7) == 0) {
            return false;
        }
        if (str != null && !com.google.android.exoplayer2.util.s0.c(s0Var.f4184n, str)) {
            return false;
        }
        int i16 = s0Var.f4189s;
        if (i16 != -1 && (i12 > i16 || i16 > i8)) {
            return false;
        }
        int i17 = s0Var.f4190t;
        if (i17 != -1 && (i13 > i17 || i17 > i9)) {
            return false;
        }
        float f6 = s0Var.f4191u;
        if (f6 != -1.0f && (i14 > f6 || f6 > i10)) {
            return false;
        }
        int i18 = s0Var.f4180h;
        return i18 == -1 || (i15 <= i18 && i18 <= i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int w(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int x(Integer num, Integer num2) {
        return 0;
    }

    private static void y(h.a aVar, int[][][] iArr, q1[] q1VarArr, j[] jVarArr, int i6) {
        boolean z5;
        if (i6 == 0) {
            return;
        }
        boolean z6 = false;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < aVar.c(); i9++) {
            int iD = aVar.d(i9);
            j jVar = jVarArr[i9];
            if ((iD == 1 || iD == 2) && jVar != null && A(iArr[i9], aVar.e(i9), jVar)) {
                if (iD == 1) {
                    if (i8 != -1) {
                        z5 = false;
                        break;
                    }
                    i8 = i9;
                } else {
                    if (i7 != -1) {
                        z5 = false;
                        break;
                    }
                    i7 = i9;
                }
            }
        }
        z5 = true;
        if (i8 != -1 && i7 != -1) {
            z6 = true;
        }
        if (z5 && z6) {
            q1 q1Var = new q1(i6);
            q1VarArr[i8] = q1Var;
            q1VarArr[i7] = q1Var;
        }
    }

    protected static String z(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    protected j.a[] C(h.a aVar, int[][][] iArr, int[] iArr2, c cVar) {
        int i6;
        String str;
        int i7;
        a aVar2;
        String str2;
        int i8;
        int iC = aVar.c();
        j.a[] aVarArr = new j.a[iC];
        int i9 = 0;
        boolean z5 = false;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= iC) {
                break;
            }
            if (2 == aVar.d(i10)) {
                if (!z5) {
                    j.a aVarH = H(aVar.e(i10), iArr[i10], iArr2[i10], cVar, true);
                    aVarArr[i10] = aVarH;
                    z5 = aVarH != null;
                }
                i11 |= aVar.e(i10).f14514a <= 0 ? 0 : 1;
            }
            i10++;
        }
        a aVar3 = null;
        String str3 = null;
        int i12 = -1;
        int i13 = 0;
        while (i13 < iC) {
            if (i6 == aVar.d(i13)) {
                i7 = i12;
                aVar2 = aVar3;
                str2 = str3;
                i8 = i13;
                Pair pairD = D(aVar.e(i13), iArr[i13], iArr2[i13], cVar, this.f12586f || i11 == 0);
                if (pairD != null && (aVar2 == null || ((a) pairD.second).compareTo(aVar2) > 0)) {
                    if (i7 != -1) {
                        aVarArr[i7] = null;
                    }
                    j.a aVar4 = (j.a) pairD.first;
                    aVarArr[i8] = aVar4;
                    str3 = aVar4.f12668a.e(aVar4.f12669b[0]).f4175c;
                    aVar3 = (a) pairD.second;
                    i12 = i8;
                }
                i13 = i8 + 1;
                i6 = 1;
            } else {
                i7 = i12;
                aVar2 = aVar3;
                str2 = str3;
                i8 = i13;
            }
            i12 = i7;
            aVar3 = aVar2;
            str3 = str2;
            i13 = i8 + 1;
            i6 = 1;
        }
        String str4 = str3;
        C0201f c0201f = null;
        int i14 = -1;
        while (i9 < iC) {
            int iD = aVar.d(i9);
            if (iD == 1) {
                str = str4;
            } else if (iD == 2) {
                str = str4;
            } else if (iD != 3) {
                aVarArr[i9] = F(iD, aVar.e(i9), iArr[i9], cVar);
                str = str4;
            } else {
                str = str4;
                Pair pairG = G(aVar.e(i9), iArr[i9], cVar, str);
                if (pairG != null && (c0201f == null || ((C0201f) pairG.second).compareTo(c0201f) > 0)) {
                    if (i14 != -1) {
                        aVarArr[i14] = null;
                    }
                    aVarArr[i9] = (j.a) pairG.first;
                    c0201f = (C0201f) pairG.second;
                    i14 = i9;
                }
            }
            i9++;
            str4 = str;
        }
        return aVarArr;
    }

    protected Pair D(y0 y0Var, int[][] iArr, int i6, c cVar, boolean z5) {
        j.a aVar = null;
        a aVar2 = null;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < y0Var.f14514a; i9++) {
            x0 x0VarE = y0Var.e(i9);
            int[] iArr2 = iArr[i9];
            for (int i10 = 0; i10 < x0VarE.f14506a; i10++) {
                if (t(iArr2[i10], cVar.F)) {
                    a aVar3 = new a(x0VarE.e(i10), cVar, iArr2[i10]);
                    if ((aVar3.f12587a || cVar.f12616z) && (aVar2 == null || aVar3.compareTo(aVar2) > 0)) {
                        i7 = i9;
                        i8 = i10;
                        aVar2 = aVar3;
                    }
                }
            }
        }
        if (i7 == -1) {
            return null;
        }
        x0 x0VarE2 = y0Var.e(i7);
        if (!cVar.E && !cVar.D && z5) {
            int[] iArrN = n(x0VarE2, iArr[i7], i8, cVar.f12615y, cVar.A, cVar.B, cVar.C);
            if (iArrN.length > 1) {
                aVar = new j.a(x0VarE2, iArrN);
            }
        }
        if (aVar == null) {
            aVar = new j.a(x0VarE2, i8);
        }
        return Pair.create(aVar, (a) com.google.android.exoplayer2.util.a.e(aVar2));
    }

    protected j.a F(int i6, y0 y0Var, int[][] iArr, c cVar) {
        x0 x0Var = null;
        b bVar = null;
        int i7 = 0;
        for (int i8 = 0; i8 < y0Var.f14514a; i8++) {
            x0 x0VarE = y0Var.e(i8);
            int[] iArr2 = iArr[i8];
            for (int i9 = 0; i9 < x0VarE.f14506a; i9++) {
                if (t(iArr2[i9], cVar.F)) {
                    b bVar2 = new b(x0VarE.e(i9), iArr2[i9]);
                    if (bVar == null || bVar2.compareTo(bVar) > 0) {
                        x0Var = x0VarE;
                        i7 = i9;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (x0Var == null) {
            return null;
        }
        return new j.a(x0Var, i7);
    }

    protected Pair G(y0 y0Var, int[][] iArr, c cVar, String str) {
        int i6 = -1;
        x0 x0Var = null;
        C0201f c0201f = null;
        for (int i7 = 0; i7 < y0Var.f14514a; i7++) {
            x0 x0VarE = y0Var.e(i7);
            int[] iArr2 = iArr[i7];
            for (int i8 = 0; i8 < x0VarE.f14506a; i8++) {
                if (t(iArr2[i8], cVar.F)) {
                    C0201f c0201f2 = new C0201f(x0VarE.e(i8), cVar, iArr2[i8], str);
                    if (c0201f2.f12643a && (c0201f == null || c0201f2.compareTo(c0201f) > 0)) {
                        x0Var = x0VarE;
                        i6 = i8;
                        c0201f = c0201f2;
                    }
                }
            }
        }
        if (x0Var == null) {
            return null;
        }
        return Pair.create(new j.a(x0Var, i6), (C0201f) com.google.android.exoplayer2.util.a.e(c0201f));
    }

    protected j.a H(y0 y0Var, int[][] iArr, int i6, c cVar, boolean z5) {
        j.a aVarB = (cVar.E || cVar.D || !z5) ? null : B(y0Var, iArr, i6, cVar);
        return aVarB == null ? E(y0Var, iArr, cVar) : aVarB;
    }

    @Override // o2.h
    protected final Pair h(h.a aVar, int[][][] iArr, int[] iArr2) {
        c cVar = (c) this.f12585e.get();
        int iC = aVar.c();
        j.a[] aVarArrC = C(aVar, iArr, iArr2, cVar);
        int i6 = 0;
        while (true) {
            if (i6 >= iC) {
                break;
            }
            if (cVar.i(i6)) {
                aVarArrC[i6] = null;
            } else {
                y0 y0VarE = aVar.e(i6);
                if (cVar.k(i6, y0VarE)) {
                    e eVarJ = cVar.j(i6, y0VarE);
                    aVarArrC[i6] = eVarJ != null ? new j.a(y0VarE.e(eVarJ.f12638a), eVarJ.f12639b, eVarJ.f12641d, Integer.valueOf(eVarJ.f12642e)) : null;
                }
            }
            i6++;
        }
        j[] jVarArrA = this.f12584d.a(aVarArrC, a());
        q1[] q1VarArr = new q1[iC];
        for (int i7 = 0; i7 < iC; i7++) {
            q1VarArr[i7] = !cVar.i(i7) && (aVar.d(i7) == 6 || jVarArrA[i7] != null) ? q1.f4152b : null;
        }
        y(aVar, iArr, q1VarArr, jVarArrA, cVar.G);
        return Pair.create(q1VarArr, jVarArrA);
    }

    public f(Context context, j.b bVar) {
        this(c.h(context), bVar);
    }

    public f(c cVar, j.b bVar) {
        this.f12584d = bVar;
        this.f12585e = new AtomicReference(cVar);
    }
}
