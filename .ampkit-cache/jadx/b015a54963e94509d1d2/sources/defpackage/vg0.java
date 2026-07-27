package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.PointerIconCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.bs0;
import defpackage.f5;
import defpackage.h12;
import defpackage.iz3;
import defpackage.vg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public class vg0 extends h12 {
    private static final Ordering<Integer> k = Ordering.from(new Comparator() { // from class: og0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return vg0.M((Integer) obj, (Integer) obj2);
        }
    });
    private static final Ordering<Integer> l = Ordering.from(new Comparator() { // from class: pg0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return vg0.N((Integer) obj, (Integer) obj2);
        }
    });
    private final Object d;

    @Nullable
    public final Context e;
    private final bs0.b f;
    private final boolean g;

    @GuardedBy("lock")
    private d h;

    @Nullable
    @GuardedBy("lock")
    private f i;

    @GuardedBy("lock")
    private com.google.android.exoplayer2.audio.a j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends h<b> implements Comparable<b> {
        private final int e;
        private final boolean f;

        @Nullable
        private final String g;
        private final d h;
        private final boolean i;
        private final int j;
        private final int k;
        private final int l;
        private final boolean m;
        private final int n;
        private final int o;
        private final boolean p;
        private final int q;
        private final int r;
        private final int s;
        private final int t;
        private final boolean u;
        private final boolean v;

        public b(int i, xy3 xy3Var, int i2, d dVar, int i3, boolean z, xz2<v0> xz2Var) {
            int i4;
            int iB;
            int iB2;
            super(i, xy3Var, i2);
            this.h = dVar;
            this.g = vg0.Q(this.d.f10201c);
            this.i = vg0.I(i3, false);
            int i5 = 0;
            while (true) {
                i4 = Integer.MAX_VALUE;
                if (i5 >= dVar.n.size()) {
                    i5 = Integer.MAX_VALUE;
                    iB = 0;
                    break;
                } else {
                    iB = vg0.B(this.d, dVar.n.get(i5), false);
                    if (iB > 0) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.k = i5;
            this.j = iB;
            this.l = vg0.E(this.d.e, dVar.o);
            v0 v0Var = this.d;
            int i6 = v0Var.e;
            this.m = i6 == 0 || (i6 & 1) != 0;
            this.p = (v0Var.d & 1) != 0;
            int i7 = v0Var.y;
            this.q = i7;
            this.r = v0Var.z;
            int i8 = v0Var.h;
            this.s = i8;
            this.f = (i8 == -1 || i8 <= dVar.q) && (i7 == -1 || i7 <= dVar.p) && xz2Var.apply(v0Var);
            String[] strArrI0 = p54.i0();
            int i9 = 0;
            while (true) {
                if (i9 >= strArrI0.length) {
                    i9 = Integer.MAX_VALUE;
                    iB2 = 0;
                    break;
                } else {
                    iB2 = vg0.B(this.d, strArrI0[i9], false);
                    if (iB2 > 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.n = i9;
            this.o = iB2;
            int i10 = 0;
            while (true) {
                if (i10 < dVar.r.size()) {
                    String str = this.d.l;
                    if (str != null && str.equals(dVar.r.get(i10))) {
                        i4 = i10;
                        break;
                    }
                    i10++;
                } else {
                    break;
                }
            }
            this.t = i4;
            this.u = w53.e(i3) == 128;
            this.v = w53.g(i3) == 64;
            this.e = g(i3, z);
        }

        public static int d(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static ImmutableList<b> f(int i, xy3 xy3Var, d dVar, int[] iArr, boolean z, xz2<v0> xz2Var) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i2 = 0; i2 < xy3Var.f27904a; i2++) {
                aVarBuilder.a(new b(i, xy3Var, i2, dVar, iArr[i2], z, xz2Var));
            }
            return aVarBuilder.l();
        }

        private int g(int i, boolean z) {
            if (!vg0.I(i, this.h.z0)) {
                return 0;
            }
            if (!this.f && !this.h.t0) {
                return 0;
            }
            if (vg0.I(i, false) && this.f && this.d.h != -1) {
                d dVar = this.h;
                if (!dVar.x && !dVar.w && (dVar.B0 || !z)) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // vg0.h
        public int a() {
            return this.e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            Ordering orderingReverse = (this.f && this.i) ? vg0.k : vg0.k.reverse();
            zz zzVarG = zz.k().h(this.i, bVar.i).g(Integer.valueOf(this.k), Integer.valueOf(bVar.k), Ordering.natural().reverse()).d(this.j, bVar.j).d(this.l, bVar.l).h(this.p, bVar.p).h(this.m, bVar.m).g(Integer.valueOf(this.n), Integer.valueOf(bVar.n), Ordering.natural().reverse()).d(this.o, bVar.o).h(this.f, bVar.f).g(Integer.valueOf(this.t), Integer.valueOf(bVar.t), Ordering.natural().reverse()).g(Integer.valueOf(this.s), Integer.valueOf(bVar.s), this.h.w ? vg0.k.reverse() : vg0.l).h(this.u, bVar.u).h(this.v, bVar.v).g(Integer.valueOf(this.q), Integer.valueOf(bVar.q), orderingReverse).g(Integer.valueOf(this.r), Integer.valueOf(bVar.r), orderingReverse);
            Integer numValueOf = Integer.valueOf(this.s);
            Integer numValueOf2 = Integer.valueOf(bVar.s);
            if (!p54.c(this.g, bVar.g)) {
                orderingReverse = vg0.l;
            }
            return zzVarG.g(numValueOf, numValueOf2, orderingReverse).j();
        }

        @Override // vg0.h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean c(b bVar) {
            int i;
            String str;
            int i2;
            d dVar = this.h;
            if ((dVar.w0 || ((i2 = this.d.y) != -1 && i2 == bVar.d.y)) && (dVar.u0 || ((str = this.d.l) != null && TextUtils.equals(str, bVar.d.l)))) {
                d dVar2 = this.h;
                if ((dVar2.v0 || ((i = this.d.z) != -1 && i == bVar.d.z)) && (dVar2.x0 || (this.u == bVar.u && this.v == bVar.v))) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f27087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27088b;

        public c(v0 v0Var, int i) {
            this.f27087a = (v0Var.d & 1) != 0;
            this.f27088b = vg0.I(i, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return zz.k().h(this.f27088b, cVar.f27088b).h(this.f27087a, cVar.f27087a).j();
        }
    }

    public static final class d extends iz3 {
        public static final d E0;

        @Deprecated
        public static final d F0;
        private static final String G0;
        private static final String H0;
        private static final String I0;
        private static final String J0;
        private static final String K0;
        private static final String L0;
        private static final String M0;
        private static final String N0;
        private static final String O0;
        private static final String P0;
        private static final String Q0;
        private static final String R0;
        private static final String S0;
        private static final String T0;
        private static final String U0;
        private static final String V0;
        private static final String W0;
        public static final g.a<d> X0;
        public final boolean A0;
        public final boolean B0;
        private final SparseArray<Map<zy3, e>> C0;
        private final SparseBooleanArray D0;
        public final boolean p0;
        public final boolean q0;
        public final boolean r0;
        public final boolean s0;
        public final boolean t0;
        public final boolean u0;
        public final boolean v0;
        public final boolean w0;
        public final boolean x0;
        public final boolean y0;
        public final boolean z0;

        static {
            d dVarA = new a().A();
            E0 = dVarA;
            F0 = dVarA;
            G0 = p54.t0(1000);
            H0 = p54.t0(1001);
            I0 = p54.t0(1002);
            J0 = p54.t0(1003);
            K0 = p54.t0(1004);
            L0 = p54.t0(1005);
            M0 = p54.t0(1006);
            N0 = p54.t0(1007);
            O0 = p54.t0(PointerIconCompat.TYPE_TEXT);
            P0 = p54.t0(PointerIconCompat.TYPE_VERTICAL_TEXT);
            Q0 = p54.t0(1010);
            R0 = p54.t0(1011);
            S0 = p54.t0(PointerIconCompat.TYPE_NO_DROP);
            T0 = p54.t0(PointerIconCompat.TYPE_ALL_SCROLL);
            U0 = p54.t0(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            V0 = p54.t0(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW);
            W0 = p54.t0(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW);
            X0 = new g.a() { // from class: wg0
                @Override // com.google.android.exoplayer2.g.a
                public final g a(Bundle bundle) {
                    return vg0.d.N(bundle);
                }
            };
        }

        private static boolean E(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean F(SparseArray<Map<zy3, e>> sparseArray, SparseArray<Map<zy3, e>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !G(sparseArray.valueAt(i), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean G(Map<zy3, e> map, Map<zy3, e> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<zy3, e> entry : map.entrySet()) {
                zy3 key = entry.getKey();
                if (!map2.containsKey(key) || !p54.c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static d I(Context context) {
            return new a(context).A();
        }

        private static int[] J(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i = 0; i < sparseBooleanArray.size(); i++) {
                iArr[i] = sparseBooleanArray.keyAt(i);
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ d N(Bundle bundle) {
            return new a(bundle).A();
        }

        private static void O(Bundle bundle, SparseArray<Map<zy3, e>> sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i = 0; i < sparseArray.size(); i++) {
                int iKeyAt = sparseArray.keyAt(i);
                for (Map.Entry<zy3, e> entry : sparseArray.valueAt(i).entrySet()) {
                    e value = entry.getValue();
                    if (value != null) {
                        sparseArray2.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(Q0, Ints.n(arrayList));
                bundle.putParcelableArrayList(R0, pq.d(arrayList2));
                bundle.putSparseParcelableArray(S0, pq.e(sparseArray2));
            }
        }

        public a H() {
            return new a();
        }

        public boolean K(int i) {
            return this.D0.get(i);
        }

        @Nullable
        @Deprecated
        public e L(int i, zy3 zy3Var) {
            Map<zy3, e> map = this.C0.get(i);
            if (map != null) {
                return map.get(zy3Var);
            }
            return null;
        }

        @Deprecated
        public boolean M(int i, zy3 zy3Var) {
            Map<zy3, e> map = this.C0.get(i);
            return map != null && map.containsKey(zy3Var);
        }

        @Override // defpackage.iz3
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return super.equals(dVar) && this.p0 == dVar.p0 && this.q0 == dVar.q0 && this.r0 == dVar.r0 && this.s0 == dVar.s0 && this.t0 == dVar.t0 && this.u0 == dVar.u0 && this.v0 == dVar.v0 && this.w0 == dVar.w0 && this.x0 == dVar.x0 && this.y0 == dVar.y0 && this.z0 == dVar.z0 && this.A0 == dVar.A0 && this.B0 == dVar.B0 && E(this.D0, dVar.D0) && F(this.C0, dVar.C0);
        }

        @Override // defpackage.iz3
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.p0 ? 1 : 0)) * 31) + (this.q0 ? 1 : 0)) * 31) + (this.r0 ? 1 : 0)) * 31) + (this.s0 ? 1 : 0)) * 31) + (this.t0 ? 1 : 0)) * 31) + (this.u0 ? 1 : 0)) * 31) + (this.v0 ? 1 : 0)) * 31) + (this.w0 ? 1 : 0)) * 31) + (this.x0 ? 1 : 0)) * 31) + (this.y0 ? 1 : 0)) * 31) + (this.z0 ? 1 : 0)) * 31) + (this.A0 ? 1 : 0)) * 31) + (this.B0 ? 1 : 0);
        }

        @Override // defpackage.iz3, com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(G0, this.p0);
            bundle.putBoolean(H0, this.q0);
            bundle.putBoolean(I0, this.r0);
            bundle.putBoolean(U0, this.s0);
            bundle.putBoolean(J0, this.t0);
            bundle.putBoolean(K0, this.u0);
            bundle.putBoolean(L0, this.v0);
            bundle.putBoolean(M0, this.w0);
            bundle.putBoolean(V0, this.x0);
            bundle.putBoolean(W0, this.y0);
            bundle.putBoolean(N0, this.z0);
            bundle.putBoolean(O0, this.A0);
            bundle.putBoolean(P0, this.B0);
            O(bundle, this.C0);
            bundle.putIntArray(T0, J(this.D0));
            return bundle;
        }

        public static final class a extends iz3.a {
            private boolean A;
            private boolean B;
            private boolean C;
            private boolean D;
            private boolean E;
            private boolean F;
            private boolean G;
            private boolean H;
            private boolean I;
            private boolean J;
            private boolean K;
            private boolean L;
            private boolean M;
            private final SparseArray<Map<zy3, e>> N;
            private final SparseBooleanArray O;

            private static SparseArray<Map<zy3, e>> Y(SparseArray<Map<zy3, e>> sparseArray) {
                SparseArray<Map<zy3, e>> sparseArray2 = new SparseArray<>();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap(sparseArray.valueAt(i)));
                }
                return sparseArray2;
            }

            private void Z() {
                this.A = true;
                this.B = false;
                this.C = true;
                this.D = false;
                this.E = true;
                this.F = false;
                this.G = false;
                this.H = false;
                this.I = false;
                this.J = true;
                this.K = true;
                this.L = false;
                this.M = true;
            }

            private SparseBooleanArray a0(@Nullable int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i : iArr) {
                    sparseBooleanArray.append(i, true);
                }
                return sparseBooleanArray;
            }

            /* JADX WARN: Multi-variable type inference failed */
            private void q0(Bundle bundle) {
                int[] intArray = bundle.getIntArray(d.Q0);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(d.R0);
                ImmutableList immutableListOf = parcelableArrayList == null ? ImmutableList.of() : pq.b(zy3.f, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(d.S0);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : pq.c(e.h, sparseParcelableArray);
                if (intArray == null || intArray.length != immutableListOf.size()) {
                    return;
                }
                for (int i = 0; i < intArray.length; i++) {
                    p0(intArray[i], (zy3) immutableListOf.get(i), (e) sparseArray.get(i));
                }
            }

            @Override // iz3.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public d A() {
                return new d(this);
            }

            @CanIgnoreReturnValue
            protected a b0(iz3 iz3Var) {
                super.D(iz3Var);
                return this;
            }

            @CanIgnoreReturnValue
            public a c0(boolean z) {
                this.H = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a d0(boolean z) {
                this.I = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a e0(boolean z) {
                this.F = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a f0(boolean z) {
                this.G = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a g0(boolean z) {
                this.M = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a h0(boolean z) {
                this.D = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a i0(boolean z) {
                this.B = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a j0(boolean z) {
                this.C = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a k0(boolean z) {
                this.J = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a l0(boolean z) {
                this.E = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a m0(boolean z) {
                this.K = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a n0(boolean z) {
                this.A = z;
                return this;
            }

            @Override // iz3.a
            @CanIgnoreReturnValue
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            public a E(Context context) {
                super.E(context);
                return this;
            }

            @CanIgnoreReturnValue
            @Deprecated
            public a p0(int i, zy3 zy3Var, @Nullable e eVar) {
                Map<zy3, e> map = this.N.get(i);
                if (map == null) {
                    map = new HashMap<>();
                    this.N.put(i, map);
                }
                if (map.containsKey(zy3Var) && p54.c(map.get(zy3Var), eVar)) {
                    return this;
                }
                map.put(zy3Var, eVar);
                return this;
            }

            @CanIgnoreReturnValue
            public a r0(boolean z) {
                this.L = z;
                return this;
            }

            @Override // iz3.a
            @CanIgnoreReturnValue
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public a G(int i, int i2, boolean z) {
                super.G(i, i2, z);
                return this;
            }

            @Override // iz3.a
            @CanIgnoreReturnValue
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public a H(Context context, boolean z) {
                super.H(context, z);
                return this;
            }

            @Deprecated
            public a() {
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                Z();
            }

            public a(Context context) {
                super(context);
                this.N = new SparseArray<>();
                this.O = new SparseBooleanArray();
                Z();
            }

            private a(d dVar) {
                super(dVar);
                this.A = dVar.p0;
                this.B = dVar.q0;
                this.C = dVar.r0;
                this.D = dVar.s0;
                this.E = dVar.t0;
                this.F = dVar.u0;
                this.G = dVar.v0;
                this.H = dVar.w0;
                this.I = dVar.x0;
                this.J = dVar.y0;
                this.K = dVar.z0;
                this.L = dVar.A0;
                this.M = dVar.B0;
                this.N = Y(dVar.C0);
                this.O = dVar.D0.clone();
            }

            private a(Bundle bundle) {
                super(bundle);
                Z();
                d dVar = d.E0;
                n0(bundle.getBoolean(d.G0, dVar.p0));
                i0(bundle.getBoolean(d.H0, dVar.q0));
                j0(bundle.getBoolean(d.I0, dVar.r0));
                h0(bundle.getBoolean(d.U0, dVar.s0));
                l0(bundle.getBoolean(d.J0, dVar.t0));
                e0(bundle.getBoolean(d.K0, dVar.u0));
                f0(bundle.getBoolean(d.L0, dVar.v0));
                c0(bundle.getBoolean(d.M0, dVar.w0));
                d0(bundle.getBoolean(d.V0, dVar.x0));
                k0(bundle.getBoolean(d.W0, dVar.y0));
                m0(bundle.getBoolean(d.N0, dVar.z0));
                r0(bundle.getBoolean(d.O0, dVar.A0));
                g0(bundle.getBoolean(d.P0, dVar.B0));
                this.N = new SparseArray<>();
                q0(bundle);
                this.O = a0(bundle.getIntArray(d.T0));
            }
        }

        private d(a aVar) {
            super(aVar);
            this.p0 = aVar.A;
            this.q0 = aVar.B;
            this.r0 = aVar.C;
            this.s0 = aVar.D;
            this.t0 = aVar.E;
            this.u0 = aVar.F;
            this.v0 = aVar.G;
            this.w0 = aVar.H;
            this.x0 = aVar.I;
            this.y0 = aVar.J;
            this.z0 = aVar.K;
            this.A0 = aVar.L;
            this.B0 = aVar.M;
            this.C0 = aVar.N;
            this.D0 = aVar.O;
        }
    }

    public static final class e implements com.google.android.exoplayer2.g {
        private static final String e = p54.t0(0);
        private static final String f = p54.t0(1);
        private static final String g = p54.t0(2);
        public static final g.a<e> h = new g.a() { // from class: xg0
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return vg0.e.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f27090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27091c;
        public final int d;

        public e(int i, int... iArr) {
            this(i, iArr, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e c(Bundle bundle) {
            int i = bundle.getInt(e, -1);
            int[] intArray = bundle.getIntArray(f);
            int i2 = bundle.getInt(g, -1);
            mf.a(i >= 0 && i2 >= 0);
            mf.e(intArray);
            return new e(i, intArray, i2);
        }

        public boolean b(int i) {
            for (int i2 : this.f27090b) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f27089a == eVar.f27089a && Arrays.equals(this.f27090b, eVar.f27090b) && this.d == eVar.d;
        }

        public int hashCode() {
            return (((this.f27089a * 31) + Arrays.hashCode(this.f27090b)) * 31) + this.d;
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(e, this.f27089a);
            bundle.putIntArray(f, this.f27090b);
            bundle.putInt(g, this.d);
            return bundle;
        }

        public e(int i, int[] iArr, int i2) {
            this.f27089a = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f27090b = iArrCopyOf;
            this.f27091c = iArr.length;
            this.d = i2;
            Arrays.sort(iArrCopyOf);
        }
    }

    @RequiresApi(32)
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f27092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f27093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Handler f27094c;

        @Nullable
        private Spatializer.OnSpatializerStateChangedListener d;

        class a implements Spatializer.OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ vg0 f27095a;

            a(f fVar, vg0 vg0Var) {
                this.f27095a = vg0Var;
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
                this.f27095a.P();
            }

            @Override // android.media.Spatializer.OnSpatializerStateChangedListener
            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
                this.f27095a.P();
            }
        }

        private f(Spatializer spatializer) {
            this.f27092a = spatializer;
            this.f27093b = spatializer.getImmersiveAudioLevel() != 0;
        }

        @Nullable
        public static f g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MediaFormat.KEY_AUDIO);
            if (audioManager == null) {
                return null;
            }
            return new f(audioManager.getSpatializer());
        }

        public boolean a(com.google.android.exoplayer2.audio.a aVar, v0 v0Var) {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(p54.G(("audio/eac3-joc".equals(v0Var.l) && v0Var.y == 16) ? 12 : v0Var.y));
            int i = v0Var.z;
            if (i != -1) {
                channelMask.setSampleRate(i);
            }
            return this.f27092a.canBeSpatialized(aVar.b().f9304a, channelMask.build());
        }

        public void b(vg0 vg0Var, Looper looper) {
            if (this.d == null && this.f27094c == null) {
                this.d = new a(this, vg0Var);
                Handler handler = new Handler(looper);
                this.f27094c = handler;
                Spatializer spatializer = this.f27092a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new x10(handler), this.d);
            }
        }

        public boolean c() {
            return this.f27092a.isAvailable();
        }

        public boolean d() {
            return this.f27092a.isEnabled();
        }

        public boolean e() {
            return this.f27093b;
        }

        public void f() {
            Spatializer.OnSpatializerStateChangedListener onSpatializerStateChangedListener = this.d;
            if (onSpatializerStateChangedListener == null || this.f27094c == null) {
                return;
            }
            this.f27092a.removeOnSpatializerStateChangedListener(onSpatializerStateChangedListener);
            ((Handler) p54.j(this.f27094c)).removeCallbacksAndMessages(null);
            this.f27094c = null;
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class g extends h<g> implements Comparable<g> {
        private final int e;
        private final boolean f;
        private final boolean g;
        private final boolean h;
        private final int i;
        private final int j;
        private final int k;
        private final int l;
        private final boolean m;

        public g(int i, xy3 xy3Var, int i2, d dVar, int i3, @Nullable String str) {
            int iB;
            super(i, xy3Var, i2);
            int i4 = 0;
            this.f = vg0.I(i3, false);
            int i5 = this.d.d & (~dVar.u);
            this.g = (i5 & 1) != 0;
            this.h = (i5 & 2) != 0;
            ImmutableList<String> immutableListOf = dVar.s.isEmpty() ? ImmutableList.of("") : dVar.s;
            int i6 = 0;
            while (true) {
                if (i6 >= immutableListOf.size()) {
                    i6 = Integer.MAX_VALUE;
                    iB = 0;
                    break;
                } else {
                    iB = vg0.B(this.d, immutableListOf.get(i6), dVar.v);
                    if (iB > 0) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.i = i6;
            this.j = iB;
            int iE = vg0.E(this.d.e, dVar.t);
            this.k = iE;
            this.m = (this.d.e & 1088) != 0;
            int iB2 = vg0.B(this.d, str, vg0.Q(str) == null);
            this.l = iB2;
            boolean z = iB > 0 || (dVar.s.isEmpty() && iE > 0) || this.g || (this.h && iB2 > 0);
            if (vg0.I(i3, dVar.z0) && z) {
                i4 = 1;
            }
            this.e = i4;
        }

        public static int d(List<g> list, List<g> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        public static ImmutableList<g> f(int i, xy3 xy3Var, d dVar, int[] iArr, @Nullable String str) {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i2 = 0; i2 < xy3Var.f27904a; i2++) {
                aVarBuilder.a(new g(i, xy3Var, i2, dVar, iArr[i2], str));
            }
            return aVarBuilder.l();
        }

        @Override // vg0.h
        public int a() {
            return this.e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(g gVar) {
            zz zzVarD = zz.k().h(this.f, gVar.f).g(Integer.valueOf(this.i), Integer.valueOf(gVar.i), Ordering.natural().reverse()).d(this.j, gVar.j).d(this.k, gVar.k).h(this.g, gVar.g).g(Boolean.valueOf(this.h), Boolean.valueOf(gVar.h), this.j == 0 ? Ordering.natural() : Ordering.natural().reverse()).d(this.l, gVar.l);
            if (this.k == 0) {
                zzVarD = zzVarD.i(this.m, gVar.m);
            }
            return zzVarD.j();
        }

        @Override // vg0.h
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean c(g gVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class h<T extends h<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final xy3 f27097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27098c;
        public final v0 d;

        public interface a<T extends h<T>> {
            List<T> a(int i, xy3 xy3Var, int[] iArr);
        }

        public h(int i, xy3 xy3Var, int i2) {
            this.f27096a = i;
            this.f27097b = xy3Var;
            this.f27098c = i2;
            this.d = xy3Var.c(i2);
        }

        public abstract int a();

        public abstract boolean c(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class i extends h<i> {
        private final boolean e;
        private final d f;
        private final boolean g;
        private final boolean h;
        private final int i;
        private final int j;
        private final int k;
        private final int l;
        private final boolean m;
        private final boolean n;
        private final int o;
        private final boolean p;
        private final boolean q;
        private final int r;

        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public i(int i, xy3 xy3Var, int i2, d dVar, int i3, int i4, boolean z) {
            boolean z2;
            boolean z3;
            v0 v0Var;
            int i5;
            int i6;
            int i7;
            v0 v0Var2;
            int i8;
            int i9;
            int i10;
            super(i, xy3Var, i2);
            this.f = dVar;
            int i11 = dVar.r0 ? 24 : 16;
            this.n = dVar.q0 && (i4 & i11) != 0;
            if (!z || (((i8 = (v0Var2 = this.d).q) != -1 && i8 > dVar.f22904a) || ((i9 = v0Var2.r) != -1 && i9 > dVar.f22905b))) {
                z2 = false;
            } else {
                float f = v0Var2.s;
                if ((f == -1.0f || f <= dVar.f22906c) && ((i10 = v0Var2.h) == -1 || i10 <= dVar.d)) {
                    z2 = true;
                }
            }
            this.e = z2;
            if (!z || (((i5 = (v0Var = this.d).q) != -1 && i5 < dVar.e) || ((i6 = v0Var.r) != -1 && i6 < dVar.f))) {
                z3 = false;
            } else {
                float f2 = v0Var.s;
                if ((f2 == -1.0f || f2 >= dVar.g) && ((i7 = v0Var.h) == -1 || i7 >= dVar.h)) {
                    z3 = true;
                }
            }
            this.g = z3;
            this.h = vg0.I(i3, false);
            v0 v0Var3 = this.d;
            this.i = v0Var3.h;
            this.j = v0Var3.f();
            this.l = vg0.E(this.d.e, dVar.m);
            int i12 = this.d.e;
            this.m = i12 == 0 || (i12 & 1) != 0;
            int i13 = 0;
            while (true) {
                if (i13 >= dVar.l.size()) {
                    i13 = Integer.MAX_VALUE;
                    break;
                }
                String str = this.d.l;
                if (str != null && str.equals(dVar.l.get(i13))) {
                    break;
                } else {
                    i13++;
                }
            }
            this.k = i13;
            this.p = w53.e(i3) == 128;
            this.q = w53.g(i3) == 64;
            this.r = vg0.F(this.d.l);
            this.o = j(i3, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int f(i iVar, i iVar2) {
            zz zzVarH = zz.k().h(iVar.h, iVar2.h).d(iVar.l, iVar2.l).h(iVar.m, iVar2.m).h(iVar.e, iVar2.e).h(iVar.g, iVar2.g).g(Integer.valueOf(iVar.k), Integer.valueOf(iVar2.k), Ordering.natural().reverse()).h(iVar.p, iVar2.p).h(iVar.q, iVar2.q);
            if (iVar.p && iVar.q) {
                zzVarH = zzVarH.d(iVar.r, iVar2.r);
            }
            return zzVarH.j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int g(i iVar, i iVar2) {
            Ordering orderingReverse = (iVar.e && iVar.h) ? vg0.k : vg0.k.reverse();
            return zz.k().g(Integer.valueOf(iVar.i), Integer.valueOf(iVar2.i), iVar.f.w ? vg0.k.reverse() : vg0.l).g(Integer.valueOf(iVar.j), Integer.valueOf(iVar2.j), orderingReverse).g(Integer.valueOf(iVar.i), Integer.valueOf(iVar2.i), orderingReverse).j();
        }

        public static int h(List<i> list, List<i> list2) {
            return zz.k().g((i) Collections.max(list, new Comparator() { // from class: yg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.f((vg0.i) obj, (vg0.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: yg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.f((vg0.i) obj, (vg0.i) obj2);
                }
            }), new Comparator() { // from class: yg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.f((vg0.i) obj, (vg0.i) obj2);
                }
            }).d(list.size(), list2.size()).g((i) Collections.max(list, new Comparator() { // from class: zg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.g((vg0.i) obj, (vg0.i) obj2);
                }
            }), (i) Collections.max(list2, new Comparator() { // from class: zg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.g((vg0.i) obj, (vg0.i) obj2);
                }
            }), new Comparator() { // from class: zg0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return vg0.i.g((vg0.i) obj, (vg0.i) obj2);
                }
            }).j();
        }

        public static ImmutableList<i> i(int i, xy3 xy3Var, d dVar, int[] iArr, int i2) {
            int iC = vg0.C(xy3Var, dVar.i, dVar.j, dVar.k);
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i3 = 0; i3 < xy3Var.f27904a; i3++) {
                int iF = xy3Var.c(i3).f();
                aVarBuilder.a(new i(i, xy3Var, i3, dVar, iArr[i3], i2, iC == Integer.MAX_VALUE || (iF != -1 && iF <= iC)));
            }
            return aVarBuilder.l();
        }

        private int j(int i, int i2) {
            if ((this.d.e & 16384) != 0 || !vg0.I(i, this.f.z0)) {
                return 0;
            }
            if (!this.e && !this.f.p0) {
                return 0;
            }
            if (vg0.I(i, false) && this.g && this.e && this.d.h != -1) {
                d dVar = this.f;
                if (!dVar.x && !dVar.w && (i & i2) != 0) {
                    return 2;
                }
            }
            return 1;
        }

        @Override // vg0.h
        public int a() {
            return this.o;
        }

        @Override // vg0.h
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean c(i iVar) {
            return (this.n || p54.c(this.d.l, iVar.d.l)) && (this.f.s0 || (this.p == iVar.p && this.q == iVar.q));
        }
    }

    public vg0(Context context) {
        this(context, new f5.b());
    }

    private static void A(zy3 zy3Var, iz3 iz3Var, Map<Integer, gz3> map) {
        gz3 gz3Var;
        for (int i2 = 0; i2 < zy3Var.f28813a; i2++) {
            gz3 gz3Var2 = iz3Var.y.get(zy3Var.b(i2));
            if (gz3Var2 != null && ((gz3Var = map.get(Integer.valueOf(gz3Var2.getType()))) == null || (gz3Var.f21696b.isEmpty() && !gz3Var2.f21696b.isEmpty()))) {
                map.put(Integer.valueOf(gz3Var2.getType()), gz3Var2);
            }
        }
    }

    protected static int B(v0 v0Var, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(v0Var.f10201c)) {
            return 4;
        }
        String strQ = Q(str);
        String strQ2 = Q(v0Var.f10201c);
        if (strQ2 == null || strQ == null) {
            return (z && strQ2 == null) ? 1 : 0;
        }
        if (strQ2.startsWith(strQ) || strQ.startsWith(strQ2)) {
            return 3;
        }
        return p54.X0(strQ2, Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0].equals(p54.X0(strQ, Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int C(xy3 xy3Var, int i2, int i3, boolean z) {
        int i4;
        int i5 = Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE && i3 != Integer.MAX_VALUE) {
            for (int i6 = 0; i6 < xy3Var.f27904a; i6++) {
                v0 v0VarC = xy3Var.c(i6);
                int i7 = v0VarC.q;
                if (i7 > 0 && (i4 = v0VarC.r) > 0) {
                    Point pointD = D(z, i2, i3, i7, i4);
                    int i8 = v0VarC.q;
                    int i9 = v0VarC.r;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (pointD.x * 0.98f)) && i9 >= ((int) (pointD.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Point D(boolean z, int i2, int i3, int i4, int i5) {
        if (z) {
            if ((i4 > i5) == (i2 > i3)) {
                i3 = i2;
                i2 = i3;
            }
        }
        int i6 = i4 * i2;
        int i7 = i5 * i3;
        return i6 >= i7 ? new Point(i3, p54.l(i7, i4)) : new Point(p54.l(i6, i5), i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int E(int i2, int i3) {
        if (i2 == 0 || i2 != i3) {
            return Integer.bitCount(i2 & i3);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int F(@Nullable String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(v0 v0Var) {
        boolean z;
        f fVar;
        f fVar2;
        synchronized (this.d) {
            z = !this.h.y0 || this.g || v0Var.y <= 2 || (H(v0Var) && (p54.f25124a < 32 || (fVar2 = this.i) == null || !fVar2.e())) || (p54.f25124a >= 32 && (fVar = this.i) != null && fVar.e() && this.i.c() && this.i.d() && this.i.a(this.j, v0Var));
        }
        return z;
    }

    private static boolean H(v0 v0Var) {
        String str = v0Var.l;
        if (str == null) {
            return false;
        }
        str.hashCode();
        switch (str) {
        }
        return false;
    }

    protected static boolean I(int i2, boolean z) {
        int iF = w53.f(i2);
        return iF == 4 || (z && iF == 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List J(d dVar, boolean z, int i2, xy3 xy3Var, int[] iArr) {
        return b.f(i2, xy3Var, dVar, iArr, z, new xz2() { // from class: ug0
            @Override // defpackage.xz2
            public final boolean apply(Object obj) {
                return this.f26787a.G((v0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List K(d dVar, String str, int i2, xy3 xy3Var, int[] iArr) {
        return g.f(i2, xy3Var, dVar, iArr, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List L(d dVar, int[] iArr, int i2, xy3 xy3Var, int[] iArr2) {
        return i.i(i2, xy3Var, dVar, iArr2, iArr[i2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int M(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int N(Integer num, Integer num2) {
        return 0;
    }

    private static void O(h12.a aVar, int[][][] iArr, y53[] y53VarArr, bs0[] bs0VarArr) {
        boolean z;
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < aVar.d(); i4++) {
            int iE = aVar.e(i4);
            bs0 bs0Var = bs0VarArr[i4];
            if ((iE == 1 || iE == 2) && bs0Var != null && R(iArr[i4], aVar.f(i4), bs0Var)) {
                if (iE == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z && z2) {
            y53 y53Var = new y53(true);
            y53VarArr[i3] = y53Var;
            y53VarArr[i2] = y53Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        boolean z;
        f fVar;
        synchronized (this.d) {
            z = this.h.y0 && !this.g && p54.f25124a >= 32 && (fVar = this.i) != null && fVar.e();
        }
        if (z) {
            c();
        }
    }

    @Nullable
    protected static String Q(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    private static boolean R(int[][] iArr, zy3 zy3Var, bs0 bs0Var) {
        if (bs0Var == null) {
            return false;
        }
        int iC = zy3Var.c(bs0Var.d());
        for (int i2 = 0; i2 < bs0Var.length(); i2++) {
            if (w53.h(iArr[iC][bs0Var.b(i2)]) != 32) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    private <T extends h<T>> Pair<bs0.a, Integer> W(int i2, h12.a aVar, int[][][] iArr, h.a<T> aVar2, Comparator<List<T>> comparator) {
        int i3;
        RandomAccess randomAccessOf;
        h12.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar.d();
        int i4 = 0;
        while (i4 < iD) {
            if (i2 == aVar3.e(i4)) {
                zy3 zy3VarF = aVar3.f(i4);
                for (int i5 = 0; i5 < zy3VarF.f28813a; i5++) {
                    xy3 xy3VarB = zy3VarF.b(i5);
                    List<T> listA = aVar2.a(i4, xy3VarB, iArr[i4][i5]);
                    boolean[] zArr = new boolean[xy3VarB.f27904a];
                    int i6 = 0;
                    while (i6 < xy3VarB.f27904a) {
                        T t = listA.get(i6);
                        int iA = t.a();
                        if (zArr[i6] || iA == 0) {
                            i3 = iD;
                        } else {
                            if (iA == 1) {
                                randomAccessOf = ImmutableList.of(t);
                                i3 = iD;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t);
                                int i7 = i6 + 1;
                                while (i7 < xy3VarB.f27904a) {
                                    T t2 = listA.get(i7);
                                    int i8 = iD;
                                    if (t2.a() == 2 && t.c(t2)) {
                                        arrayList2.add(t2);
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    iD = i8;
                                }
                                i3 = iD;
                                randomAccessOf = arrayList2;
                            }
                            arrayList.add(randomAccessOf);
                        }
                        i6++;
                        iD = i3;
                    }
                }
            }
            i4++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((h) list.get(i9)).f27098c;
        }
        h hVar = (h) list.get(0);
        return Pair.create(new bs0.a(hVar.f27097b, iArr2), Integer.valueOf(hVar.f27096a));
    }

    private static void y(h12.a aVar, d dVar, bs0.a[] aVarArr) {
        int iD = aVar.d();
        for (int i2 = 0; i2 < iD; i2++) {
            zy3 zy3VarF = aVar.f(i2);
            if (dVar.M(i2, zy3VarF)) {
                e eVarL = dVar.L(i2, zy3VarF);
                aVarArr[i2] = (eVarL == null || eVarL.f27090b.length == 0) ? null : new bs0.a(zy3VarF.b(eVarL.f27089a), eVarL.f27090b, eVarL.d);
            }
        }
    }

    private static void z(h12.a aVar, iz3 iz3Var, bs0.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < iD; i2++) {
            A(aVar.f(i2), iz3Var, map);
        }
        A(aVar.h(), iz3Var, map);
        for (int i3 = 0; i3 < iD; i3++) {
            gz3 gz3Var = (gz3) map.get(Integer.valueOf(aVar.e(i3)));
            if (gz3Var != null) {
                aVarArr[i3] = (gz3Var.f21696b.isEmpty() || aVar.f(i3).c(gz3Var.f21695a) == -1) ? null : new bs0.a(gz3Var.f21695a, Ints.n(gz3Var.f21696b));
            }
        }
    }

    protected bs0.a[] S(h12.a aVar, int[][][] iArr, int[] iArr2, d dVar) throws ExoPlaybackException {
        String str;
        int iD = aVar.d();
        bs0.a[] aVarArr = new bs0.a[iD];
        Pair<bs0.a, Integer> pairX = X(aVar, iArr, iArr2, dVar);
        if (pairX != null) {
            aVarArr[((Integer) pairX.second).intValue()] = (bs0.a) pairX.first;
        }
        Pair<bs0.a, Integer> pairT = T(aVar, iArr, iArr2, dVar);
        if (pairT != null) {
            aVarArr[((Integer) pairT.second).intValue()] = (bs0.a) pairT.first;
        }
        if (pairT == null) {
            str = null;
        } else {
            Object obj = pairT.first;
            str = ((bs0.a) obj).f2234a.c(((bs0.a) obj).f2235b[0]).f10201c;
        }
        Pair<bs0.a, Integer> pairV = V(aVar, iArr, dVar, str);
        if (pairV != null) {
            aVarArr[((Integer) pairV.second).intValue()] = (bs0.a) pairV.first;
        }
        for (int i2 = 0; i2 < iD; i2++) {
            int iE = aVar.e(i2);
            if (iE != 2 && iE != 1 && iE != 3) {
                aVarArr[i2] = U(iE, aVar.f(i2), iArr[i2], dVar);
            }
        }
        return aVarArr;
    }

    @Nullable
    protected Pair<bs0.a, Integer> T(h12.a aVar, int[][][] iArr, int[] iArr2, final d dVar) throws ExoPlaybackException {
        final boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < aVar.d()) {
                if (2 == aVar.e(i2) && aVar.f(i2).f28813a > 0) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        return W(1, aVar, iArr, new h.a() { // from class: sg0
            @Override // vg0.h.a
            public final List a(int i3, xy3 xy3Var, int[] iArr3) {
                return this.f26186a.J(dVar, z, i3, xy3Var, iArr3);
            }
        }, new Comparator() { // from class: tg0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return vg0.b.d((List) obj, (List) obj2);
            }
        });
    }

    @Nullable
    protected bs0.a U(int i2, zy3 zy3Var, int[][] iArr, d dVar) throws ExoPlaybackException {
        xy3 xy3Var = null;
        c cVar = null;
        int i3 = 0;
        for (int i4 = 0; i4 < zy3Var.f28813a; i4++) {
            xy3 xy3VarB = zy3Var.b(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < xy3VarB.f27904a; i5++) {
                if (I(iArr2[i5], dVar.z0)) {
                    c cVar2 = new c(xy3VarB.c(i5), iArr2[i5]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        xy3Var = xy3VarB;
                        i3 = i5;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (xy3Var == null) {
            return null;
        }
        return new bs0.a(xy3Var, i3);
    }

    @Nullable
    protected Pair<bs0.a, Integer> V(h12.a aVar, int[][][] iArr, final d dVar, @Nullable final String str) throws ExoPlaybackException {
        return W(3, aVar, iArr, new h.a() { // from class: mg0
            @Override // vg0.h.a
            public final List a(int i2, xy3 xy3Var, int[] iArr2) {
                return vg0.K(dVar, str, i2, xy3Var, iArr2);
            }
        }, new Comparator() { // from class: ng0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return vg0.g.d((List) obj, (List) obj2);
            }
        });
    }

    @Nullable
    protected Pair<bs0.a, Integer> X(h12.a aVar, int[][][] iArr, final int[] iArr2, final d dVar) throws ExoPlaybackException {
        return W(2, aVar, iArr, new h.a() { // from class: qg0
            @Override // vg0.h.a
            public final List a(int i2, xy3 xy3Var, int[] iArr3) {
                return vg0.L(dVar, iArr2, i2, xy3Var, iArr3);
            }
        }, new Comparator() { // from class: rg0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return vg0.i.h((List) obj, (List) obj2);
            }
        });
    }

    @Override // defpackage.kz3
    public boolean d() {
        return true;
    }

    @Override // defpackage.kz3
    public void f() {
        f fVar;
        synchronized (this.d) {
            if (p54.f25124a >= 32 && (fVar = this.i) != null) {
                fVar.f();
            }
        }
        super.f();
    }

    @Override // defpackage.kz3
    public void h(com.google.android.exoplayer2.audio.a aVar) {
        boolean z;
        synchronized (this.d) {
            z = !this.j.equals(aVar);
            this.j = aVar;
        }
        if (z) {
            P();
        }
    }

    @Override // defpackage.h12
    protected final Pair<y53[], bs0[]> l(h12.a aVar, int[][][] iArr, int[] iArr2, o.b bVar, h2 h2Var) throws ExoPlaybackException {
        d dVar;
        f fVar;
        synchronized (this.d) {
            dVar = this.h;
            if (dVar.y0 && p54.f25124a >= 32 && (fVar = this.i) != null) {
                fVar.b(this, (Looper) mf.i(Looper.myLooper()));
            }
        }
        int iD = aVar.d();
        bs0.a[] aVarArrS = S(aVar, iArr, iArr2, dVar);
        z(aVar, dVar, aVarArrS);
        y(aVar, dVar, aVarArrS);
        for (int i2 = 0; i2 < iD; i2++) {
            int iE = aVar.e(i2);
            if (dVar.K(i2) || dVar.z.contains(Integer.valueOf(iE))) {
                aVarArrS[i2] = null;
            }
        }
        bs0[] bs0VarArrA = this.f.a(aVarArrS, a(), bVar, h2Var);
        y53[] y53VarArr = new y53[iD];
        for (int i3 = 0; i3 < iD; i3++) {
            boolean z = true;
            if ((dVar.K(i3) || dVar.z.contains(Integer.valueOf(aVar.e(i3)))) || (aVar.e(i3) != -2 && bs0VarArrA[i3] == null)) {
                z = false;
            }
            y53VarArr[i3] = z ? y53.f28301b : null;
        }
        if (dVar.A0) {
            O(aVar, iArr, y53VarArr, bs0VarArrA);
        }
        return Pair.create(y53VarArr, bs0VarArrA);
    }

    public vg0(Context context, bs0.b bVar) {
        this(context, d.I(context), bVar);
    }

    public vg0(Context context, iz3 iz3Var, bs0.b bVar) {
        this(iz3Var, bVar, context);
    }

    private vg0(iz3 iz3Var, bs0.b bVar, @Nullable Context context) {
        this.d = new Object();
        this.e = context != null ? context.getApplicationContext() : null;
        this.f = bVar;
        if (iz3Var instanceof d) {
            this.h = (d) iz3Var;
        } else {
            this.h = (context == null ? d.E0 : d.I(context)).H().b0(iz3Var).A();
        }
        this.j = com.google.android.exoplayer2.audio.a.g;
        boolean z = context != null && p54.z0(context);
        this.g = z;
        if (!z && context != null && p54.f25124a >= 32) {
            this.i = f.g(context);
        }
        if (this.h.y0 && context == null) {
            yy1.i("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }
}
