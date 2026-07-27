package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import f0.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.y.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f2332t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f2333u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    i f2334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2335w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2336x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f2337y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2331s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f2338z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.S1();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f2344e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f2345f;

        b() {
            c();
        }

        void a() {
            this.f2341b = this.f2342c ? StaggeredGridLayoutManager.this.f2333u.i() : StaggeredGridLayoutManager.this.f2333u.m();
        }

        void b(int i6) {
            this.f2341b = this.f2342c ? StaggeredGridLayoutManager.this.f2333u.i() - i6 : StaggeredGridLayoutManager.this.f2333u.m() + i6;
        }

        void c() {
            this.f2340a = -1;
            this.f2341b = Integer.MIN_VALUE;
            this.f2342c = false;
            this.f2343d = false;
            this.f2344e = false;
            int[] iArr = this.f2345f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f2345f;
            if (iArr == null || iArr.length < length) {
                this.f2345f = new int[StaggeredGridLayoutManager.this.f2332t.length];
            }
            for (int i6 = 0; i6 < length; i6++) {
                this.f2345f[i6] = fVarArr[i6].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f2347e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f2348f;

        public c(int i6, int i7) {
            super(i6, i7);
        }

        public final int e() {
            f fVar = this.f2347e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f2369e;
        }

        public boolean f() {
            return this.f2348f;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f2349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f2350b;

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0020a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f2351a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f2352b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f2353c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f2354d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            static class C0020a implements Parcelable.Creator {
                C0020a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i6) {
                    return new a[i6];
                }
            }

            a() {
            }

            a(Parcel parcel) {
                this.f2351a = parcel.readInt();
                this.f2352b = parcel.readInt();
                this.f2354d = parcel.readInt() == 1;
                int i6 = parcel.readInt();
                if (i6 > 0) {
                    int[] iArr = new int[i6];
                    this.f2353c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int e(int i6) {
                int[] iArr = this.f2353c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i6];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f2351a + ", mGapDir=" + this.f2352b + ", mHasUnwantedGapAfter=" + this.f2354d + ", mGapPerSpan=" + Arrays.toString(this.f2353c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                parcel.writeInt(this.f2351a);
                parcel.writeInt(this.f2352b);
                parcel.writeInt(this.f2354d ? 1 : 0);
                int[] iArr = this.f2353c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f2353c);
                }
            }
        }

        d() {
        }

        private int i(int i6) {
            if (this.f2350b == null) {
                return -1;
            }
            a aVarF = f(i6);
            if (aVarF != null) {
                this.f2350b.remove(aVarF);
            }
            int size = this.f2350b.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    i7 = -1;
                    break;
                }
                if (((a) this.f2350b.get(i7)).f2351a >= i6) {
                    break;
                }
                i7++;
            }
            if (i7 == -1) {
                return -1;
            }
            a aVar = (a) this.f2350b.get(i7);
            this.f2350b.remove(i7);
            return aVar.f2351a;
        }

        private void l(int i6, int i7) {
            List list = this.f2350b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f2350b.get(size);
                int i8 = aVar.f2351a;
                if (i8 >= i6) {
                    aVar.f2351a = i8 + i7;
                }
            }
        }

        private void m(int i6, int i7) {
            List list = this.f2350b;
            if (list == null) {
                return;
            }
            int i8 = i6 + i7;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f2350b.get(size);
                int i9 = aVar.f2351a;
                if (i9 >= i6) {
                    if (i9 < i8) {
                        this.f2350b.remove(size);
                    } else {
                        aVar.f2351a = i9 - i7;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f2350b == null) {
                this.f2350b = new ArrayList();
            }
            int size = this.f2350b.size();
            for (int i6 = 0; i6 < size; i6++) {
                a aVar2 = (a) this.f2350b.get(i6);
                if (aVar2.f2351a == aVar.f2351a) {
                    this.f2350b.remove(i6);
                }
                if (aVar2.f2351a >= aVar.f2351a) {
                    this.f2350b.add(i6, aVar);
                    return;
                }
            }
            this.f2350b.add(aVar);
        }

        void b() {
            int[] iArr = this.f2349a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f2350b = null;
        }

        void c(int i6) {
            int[] iArr = this.f2349a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i6, 10) + 1];
                this.f2349a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[o(i6)];
                this.f2349a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f2349a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i6) {
            List list = this.f2350b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f2350b.get(size)).f2351a >= i6) {
                        this.f2350b.remove(size);
                    }
                }
            }
            return h(i6);
        }

        public a e(int i6, int i7, int i8, boolean z5) {
            List list = this.f2350b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                a aVar = (a) this.f2350b.get(i9);
                int i10 = aVar.f2351a;
                if (i10 >= i7) {
                    return null;
                }
                if (i10 >= i6 && (i8 == 0 || aVar.f2352b == i8 || (z5 && aVar.f2354d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i6) {
            List list = this.f2350b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f2350b.get(size);
                if (aVar.f2351a == i6) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i6) {
            int[] iArr = this.f2349a;
            if (iArr == null || i6 >= iArr.length) {
                return -1;
            }
            return iArr[i6];
        }

        int h(int i6) {
            int[] iArr = this.f2349a;
            if (iArr == null || i6 >= iArr.length) {
                return -1;
            }
            int i7 = i(i6);
            if (i7 == -1) {
                int[] iArr2 = this.f2349a;
                Arrays.fill(iArr2, i6, iArr2.length, -1);
                return this.f2349a.length;
            }
            int i8 = i7 + 1;
            Arrays.fill(this.f2349a, i6, i8, -1);
            return i8;
        }

        void j(int i6, int i7) {
            int[] iArr = this.f2349a;
            if (iArr == null || i6 >= iArr.length) {
                return;
            }
            int i8 = i6 + i7;
            c(i8);
            int[] iArr2 = this.f2349a;
            System.arraycopy(iArr2, i6, iArr2, i8, (iArr2.length - i6) - i7);
            Arrays.fill(this.f2349a, i6, i8, -1);
            l(i6, i7);
        }

        void k(int i6, int i7) {
            int[] iArr = this.f2349a;
            if (iArr == null || i6 >= iArr.length) {
                return;
            }
            int i8 = i6 + i7;
            c(i8);
            int[] iArr2 = this.f2349a;
            System.arraycopy(iArr2, i8, iArr2, i6, (iArr2.length - i6) - i7);
            int[] iArr3 = this.f2349a;
            Arrays.fill(iArr3, iArr3.length - i7, iArr3.length, -1);
            m(i6, i7);
        }

        void n(int i6, f fVar) {
            c(i6);
            this.f2349a[i6] = fVar.f2369e;
        }

        int o(int i6) {
            int length = this.f2349a.length;
            while (length <= i6) {
                length *= 2;
            }
            return length;
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f2358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f2359e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f2360f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List f2361g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f2362h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f2363k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f2364l;

        static class a implements Parcelable.Creator {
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

        public e() {
        }

        e(Parcel parcel) {
            this.f2355a = parcel.readInt();
            this.f2356b = parcel.readInt();
            int i6 = parcel.readInt();
            this.f2357c = i6;
            if (i6 > 0) {
                int[] iArr = new int[i6];
                this.f2358d = iArr;
                parcel.readIntArray(iArr);
            }
            int i7 = parcel.readInt();
            this.f2359e = i7;
            if (i7 > 0) {
                int[] iArr2 = new int[i7];
                this.f2360f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f2362h = parcel.readInt() == 1;
            this.f2363k = parcel.readInt() == 1;
            this.f2364l = parcel.readInt() == 1;
            this.f2361g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void e() {
            this.f2358d = null;
            this.f2357c = 0;
            this.f2355a = -1;
            this.f2356b = -1;
        }

        void f() {
            this.f2358d = null;
            this.f2357c = 0;
            this.f2359e = 0;
            this.f2360f = null;
            this.f2361g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f2355a);
            parcel.writeInt(this.f2356b);
            parcel.writeInt(this.f2357c);
            if (this.f2357c > 0) {
                parcel.writeIntArray(this.f2358d);
            }
            parcel.writeInt(this.f2359e);
            if (this.f2359e > 0) {
                parcel.writeIntArray(this.f2360f);
            }
            parcel.writeInt(this.f2362h ? 1 : 0);
            parcel.writeInt(this.f2363k ? 1 : 0);
            parcel.writeInt(this.f2364l ? 1 : 0);
            parcel.writeList(this.f2361g);
        }

        public e(e eVar) {
            this.f2357c = eVar.f2357c;
            this.f2355a = eVar.f2355a;
            this.f2356b = eVar.f2356b;
            this.f2358d = eVar.f2358d;
            this.f2359e = eVar.f2359e;
            this.f2360f = eVar.f2360f;
            this.f2362h = eVar.f2362h;
            this.f2363k = eVar.f2363k;
            this.f2364l = eVar.f2364l;
            this.f2361g = eVar.f2361g;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList f2365a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2366b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2367c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2368d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f2369e;

        f(int i6) {
            this.f2369e = i6;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f2347e = this;
            this.f2365a.add(view);
            this.f2367c = Integer.MIN_VALUE;
            if (this.f2365a.size() == 1) {
                this.f2366b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f2368d += StaggeredGridLayoutManager.this.f2333u.e(view);
            }
        }

        void b(boolean z5, int i6) {
            int iL = z5 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z5 || iL >= StaggeredGridLayoutManager.this.f2333u.i()) {
                if (z5 || iL <= StaggeredGridLayoutManager.this.f2333u.m()) {
                    if (i6 != Integer.MIN_VALUE) {
                        iL += i6;
                    }
                    this.f2367c = iL;
                    this.f2366b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList arrayList = this.f2365a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f2367c = StaggeredGridLayoutManager.this.f2333u.d(view);
            if (cVarN.f2348f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f2352b == 1) {
                this.f2367c += aVarF.e(this.f2369e);
            }
        }

        void d() {
            d.a aVarF;
            View view = (View) this.f2365a.get(0);
            c cVarN = n(view);
            this.f2366b = StaggeredGridLayoutManager.this.f2333u.g(view);
            if (cVarN.f2348f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f2352b == -1) {
                this.f2366b -= aVarF.e(this.f2369e);
            }
        }

        void e() {
            this.f2365a.clear();
            q();
            this.f2368d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f2338z ? i(this.f2365a.size() - 1, -1, true) : i(0, this.f2365a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f2338z ? i(0, this.f2365a.size(), true) : i(this.f2365a.size() - 1, -1, true);
        }

        int h(int i6, int i7, boolean z5, boolean z6, boolean z7) {
            int iM = StaggeredGridLayoutManager.this.f2333u.m();
            int i8 = StaggeredGridLayoutManager.this.f2333u.i();
            int i9 = i7 > i6 ? 1 : -1;
            while (i6 != i7) {
                View view = (View) this.f2365a.get(i6);
                int iG = StaggeredGridLayoutManager.this.f2333u.g(view);
                int iD = StaggeredGridLayoutManager.this.f2333u.d(view);
                boolean z8 = false;
                boolean z9 = !z7 ? iG >= i8 : iG > i8;
                if (!z7 ? iD > iM : iD >= iM) {
                    z8 = true;
                }
                if (z9 && z8) {
                    if (z5 && z6) {
                        if (iG >= iM && iD <= i8) {
                            return StaggeredGridLayoutManager.this.h0(view);
                        }
                    } else if (z6 || iG < iM || iD > i8) {
                        return StaggeredGridLayoutManager.this.h0(view);
                    }
                }
                i6 += i9;
            }
            return -1;
        }

        int i(int i6, int i7, boolean z5) {
            return h(i6, i7, false, false, z5);
        }

        public int j() {
            return this.f2368d;
        }

        int k() {
            int i6 = this.f2367c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            c();
            return this.f2367c;
        }

        int l(int i6) {
            int i7 = this.f2367c;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f2365a.size() == 0) {
                return i6;
            }
            c();
            return this.f2367c;
        }

        public View m(int i6, int i7) {
            View view = null;
            if (i7 != -1) {
                int size = this.f2365a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f2365a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f2338z && staggeredGridLayoutManager.h0(view2) >= i6) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f2338z && staggeredGridLayoutManager2.h0(view2) <= i6) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f2365a.size();
                int i8 = 0;
                while (i8 < size2) {
                    View view3 = (View) this.f2365a.get(i8);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f2338z && staggeredGridLayoutManager3.h0(view3) <= i6) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f2338z && staggeredGridLayoutManager4.h0(view3) >= i6) || !view3.hasFocusable()) {
                        break;
                    }
                    i8++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i6 = this.f2366b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            d();
            return this.f2366b;
        }

        int p(int i6) {
            int i7 = this.f2366b;
            if (i7 != Integer.MIN_VALUE) {
                return i7;
            }
            if (this.f2365a.size() == 0) {
                return i6;
            }
            d();
            return this.f2366b;
        }

        void q() {
            this.f2366b = Integer.MIN_VALUE;
            this.f2367c = Integer.MIN_VALUE;
        }

        void r(int i6) {
            int i7 = this.f2366b;
            if (i7 != Integer.MIN_VALUE) {
                this.f2366b = i7 + i6;
            }
            int i8 = this.f2367c;
            if (i8 != Integer.MIN_VALUE) {
                this.f2367c = i8 + i6;
            }
        }

        void s() {
            int size = this.f2365a.size();
            View view = (View) this.f2365a.remove(size - 1);
            c cVarN = n(view);
            cVarN.f2347e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f2368d -= StaggeredGridLayoutManager.this.f2333u.e(view);
            }
            if (size == 1) {
                this.f2366b = Integer.MIN_VALUE;
            }
            this.f2367c = Integer.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f2365a.remove(0);
            c cVarN = n(view);
            cVarN.f2347e = null;
            if (this.f2365a.size() == 0) {
                this.f2367c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f2368d -= StaggeredGridLayoutManager.this.f2333u.e(view);
            }
            this.f2366b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f2347e = this;
            this.f2365a.add(0, view);
            this.f2366b = Integer.MIN_VALUE;
            if (this.f2365a.size() == 1) {
                this.f2367c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f2368d += StaggeredGridLayoutManager.this.f2333u.e(view);
            }
        }

        void v(int i6) {
            this.f2366b = i6;
            this.f2367c = i6;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        RecyclerView.o.d dVarI0 = RecyclerView.o.i0(context, attributeSet, i6, i7);
        H2(dVarI0.f2275a);
        J2(dVarI0.f2276b);
        I2(dVarI0.f2277c);
        this.f2337y = new androidx.recyclerview.widget.f();
        a2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0010, code lost:
    
        if (r4.f2489e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A2(RecyclerView.u uVar, androidx.recyclerview.widget.f fVar) {
        if (!fVar.f2485a || fVar.f2493i) {
            return;
        }
        if (fVar.f2486b != 0) {
            if (fVar.f2489e != -1) {
                int iN2 = n2(fVar.f2491g) - fVar.f2491g;
                int iMin = iN2 < 0 ? fVar.f2490f : Math.min(iN2, fVar.f2486b) + fVar.f2490f;
                C2(uVar, iMin);
            } else {
                int i6 = fVar.f2490f;
                int iM2 = i6 - m2(i6);
                int iMin2 = iM2 < 0 ? fVar.f2491g : fVar.f2491g - Math.min(iM2, fVar.f2486b);
                B2(uVar, iMin2);
            }
        }
    }

    private void B2(RecyclerView.u uVar, int i6) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            if (this.f2333u.g(viewI) < i6 || this.f2333u.q(viewI) < i6) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f2348f) {
                for (int i7 = 0; i7 < this.f2331s; i7++) {
                    if (this.f2332t[i7].f2365a.size() == 1) {
                        return;
                    }
                }
                for (int i8 = 0; i8 < this.f2331s; i8++) {
                    this.f2332t[i8].s();
                }
            } else if (cVar.f2347e.f2365a.size() == 1) {
                return;
            } else {
                cVar.f2347e.s();
            }
            m1(viewI, uVar);
        }
    }

    private void C2(RecyclerView.u uVar, int i6) {
        while (J() > 0) {
            View viewI = I(0);
            if (this.f2333u.d(viewI) > i6 || this.f2333u.p(viewI) > i6) {
                return;
            }
            c cVar = (c) viewI.getLayoutParams();
            if (cVar.f2348f) {
                for (int i7 = 0; i7 < this.f2331s; i7++) {
                    if (this.f2332t[i7].f2365a.size() == 1) {
                        return;
                    }
                }
                for (int i8 = 0; i8 < this.f2331s; i8++) {
                    this.f2332t[i8].t();
                }
            } else if (cVar.f2347e.f2365a.size() == 1) {
                return;
            } else {
                cVar.f2347e.t();
            }
            m1(viewI, uVar);
        }
    }

    private void D2() {
        if (this.f2334v.k() == 1073741824) {
            return;
        }
        int iJ = J();
        float fMax = 0.0f;
        for (int i6 = 0; i6 < iJ; i6++) {
            View viewI = I(i6);
            float fE = this.f2334v.e(viewI);
            if (fE >= fMax) {
                if (((c) viewI.getLayoutParams()).f()) {
                    fE = (fE * 1.0f) / this.f2331s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i7 = this.f2336x;
        int iRound = Math.round(fMax * this.f2331s);
        if (this.f2334v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f2334v.n());
        }
        P2(iRound);
        if (this.f2336x == i7) {
            return;
        }
        for (int i8 = 0; i8 < iJ; i8++) {
            View viewI2 = I(i8);
            c cVar = (c) viewI2.getLayoutParams();
            if (!cVar.f2348f) {
                if (t2() && this.f2335w == 1) {
                    int i9 = this.f2331s;
                    int i10 = cVar.f2347e.f2369e;
                    viewI2.offsetLeftAndRight(((-((i9 - 1) - i10)) * this.f2336x) - ((-((i9 - 1) - i10)) * i7));
                } else {
                    int i11 = cVar.f2347e.f2369e;
                    int i12 = this.f2335w;
                    int i13 = (this.f2336x * i11) - (i11 * i7);
                    if (i12 == 1) {
                        viewI2.offsetLeftAndRight(i13);
                    } else {
                        viewI2.offsetTopAndBottom(i13);
                    }
                }
            }
        }
    }

    private void E2() {
        this.A = (this.f2335w == 1 || !t2()) ? this.f2338z : !this.f2338z;
    }

    private void G2(int i6) {
        androidx.recyclerview.widget.f fVar = this.f2337y;
        fVar.f2489e = i6;
        fVar.f2488d = this.A != (i6 == -1) ? -1 : 1;
    }

    private void K2(int i6, int i7) {
        for (int i8 = 0; i8 < this.f2331s; i8++) {
            if (!this.f2332t[i8].f2365a.isEmpty()) {
                Q2(this.f2332t[i8], i6, i7);
            }
        }
    }

    private boolean L2(RecyclerView.z zVar, b bVar) {
        boolean z5 = this.G;
        int iB = zVar.b();
        bVar.f2340a = z5 ? g2(iB) : c2(iB);
        bVar.f2341b = Integer.MIN_VALUE;
        return true;
    }

    private void M1(View view) {
        for (int i6 = this.f2331s - 1; i6 >= 0; i6--) {
            this.f2332t[i6].a(view);
        }
    }

    private void N1(b bVar) {
        boolean z5;
        e eVar = this.I;
        int i6 = eVar.f2357c;
        if (i6 > 0) {
            if (i6 == this.f2331s) {
                for (int i7 = 0; i7 < this.f2331s; i7++) {
                    this.f2332t[i7].e();
                    e eVar2 = this.I;
                    int i8 = eVar2.f2358d[i7];
                    if (i8 != Integer.MIN_VALUE) {
                        i8 += eVar2.f2363k ? this.f2333u.i() : this.f2333u.m();
                    }
                    this.f2332t[i7].v(i8);
                }
            } else {
                eVar.f();
                e eVar3 = this.I;
                eVar3.f2355a = eVar3.f2356b;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f2364l;
        I2(eVar4.f2362h);
        E2();
        e eVar5 = this.I;
        int i9 = eVar5.f2355a;
        if (i9 != -1) {
            this.C = i9;
            z5 = eVar5.f2363k;
        } else {
            z5 = this.A;
        }
        bVar.f2342c = z5;
        if (eVar5.f2359e > 1) {
            d dVar = this.E;
            dVar.f2349a = eVar5.f2360f;
            dVar.f2350b = eVar5.f2361g;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void O2(int i6, RecyclerView.z zVar) {
        int iN;
        int iN2;
        int iC;
        androidx.recyclerview.widget.f fVar = this.f2337y;
        boolean z5 = false;
        fVar.f2486b = 0;
        fVar.f2487c = i6;
        if (!x0() || (iC = zVar.c()) == -1) {
            iN = 0;
        } else {
            if (this.A != (iC < i6)) {
                iN2 = this.f2333u.n();
                iN = 0;
                if (M()) {
                    this.f2337y.f2491g = this.f2333u.h() + iN;
                    this.f2337y.f2490f = -iN2;
                } else {
                    this.f2337y.f2490f = this.f2333u.m() - iN2;
                    this.f2337y.f2491g = this.f2333u.i() + iN;
                }
                androidx.recyclerview.widget.f fVar2 = this.f2337y;
                fVar2.f2492h = false;
                fVar2.f2485a = true;
                if (this.f2333u.k() == 0 && this.f2333u.h() == 0) {
                    z5 = true;
                }
                fVar2.f2493i = z5;
            }
            iN = this.f2333u.n();
        }
        iN2 = 0;
        if (M()) {
        }
        androidx.recyclerview.widget.f fVar22 = this.f2337y;
        fVar22.f2492h = false;
        fVar22.f2485a = true;
        if (this.f2333u.k() == 0) {
            z5 = true;
        }
        fVar22.f2493i = z5;
    }

    private void Q1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f2489e == 1) {
            if (cVar.f2348f) {
                M1(view);
                return;
            } else {
                cVar.f2347e.a(view);
                return;
            }
        }
        if (cVar.f2348f) {
            z2(view);
        } else {
            cVar.f2347e.u(view);
        }
    }

    private void Q2(f fVar, int i6, int i7) {
        int iJ = fVar.j();
        if (i6 == -1) {
            if (fVar.o() + iJ > i7) {
                return;
            }
        } else if (fVar.k() - iJ < i7) {
            return;
        }
        this.B.set(fVar.f2369e, false);
    }

    private int R1(int i6) {
        if (J() == 0) {
            return this.A ? 1 : -1;
        }
        return (i6 < j2()) != this.A ? -1 : 1;
    }

    private int R2(int i6, int i7, int i8) {
        if (i7 == 0 && i8 == 0) {
            return i6;
        }
        int mode = View.MeasureSpec.getMode(i6);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - i7) - i8), mode) : i6;
    }

    private boolean T1(f fVar) {
        if (this.A) {
            if (fVar.k() < this.f2333u.i()) {
                ArrayList arrayList = fVar.f2365a;
                return !fVar.n((View) arrayList.get(arrayList.size() - 1)).f2348f;
            }
        } else if (fVar.o() > this.f2333u.m()) {
            return !fVar.n((View) fVar.f2365a.get(0)).f2348f;
        }
        return false;
    }

    private int U1(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        return l.a(zVar, this.f2333u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int V1(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        return l.b(zVar, this.f2333u, e2(!this.N), d2(!this.N), this, this.N, this.A);
    }

    private int W1(RecyclerView.z zVar) {
        if (J() == 0) {
            return 0;
        }
        return l.c(zVar, this.f2333u, e2(!this.N), d2(!this.N), this, this.N);
    }

    private int X1(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 17 ? i6 != 33 ? i6 != 66 ? (i6 == 130 && this.f2335w == 1) ? 1 : Integer.MIN_VALUE : this.f2335w == 0 ? 1 : Integer.MIN_VALUE : this.f2335w == 1 ? -1 : Integer.MIN_VALUE : this.f2335w == 0 ? -1 : Integer.MIN_VALUE : (this.f2335w != 1 && t2()) ? -1 : 1 : (this.f2335w != 1 && t2()) ? 1 : -1;
    }

    private d.a Y1(int i6) {
        d.a aVar = new d.a();
        aVar.f2353c = new int[this.f2331s];
        for (int i7 = 0; i7 < this.f2331s; i7++) {
            aVar.f2353c[i7] = i6 - this.f2332t[i7].l(i6);
        }
        return aVar;
    }

    private d.a Z1(int i6) {
        d.a aVar = new d.a();
        aVar.f2353c = new int[this.f2331s];
        for (int i7 = 0; i7 < this.f2331s; i7++) {
            aVar.f2353c[i7] = this.f2332t[i7].p(i6) - i6;
        }
        return aVar;
    }

    private void a2() {
        this.f2333u = i.b(this, this.f2335w);
        this.f2334v = i.b(this, 1 - this.f2335w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int b2(RecyclerView.u uVar, androidx.recyclerview.widget.f fVar, RecyclerView.z zVar) {
        int i6;
        f fVarP2;
        int iE;
        int i7;
        int iE2;
        int iE3;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View view;
        int i8;
        int i9;
        ?? r9 = 0;
        this.B.set(0, this.f2331s, true);
        if (this.f2337y.f2493i) {
            i6 = fVar.f2489e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i6 = fVar.f2489e == 1 ? fVar.f2491g + fVar.f2486b : fVar.f2490f - fVar.f2486b;
        }
        K2(fVar.f2489e, i6);
        int i10 = this.A ? this.f2333u.i() : this.f2333u.m();
        boolean z5 = false;
        while (fVar.a(zVar) && (this.f2337y.f2493i || !this.B.isEmpty())) {
            View viewB = fVar.b(uVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = this.E.g(iA);
            boolean z6 = iG == -1;
            if (z6) {
                fVarP2 = cVar.f2348f ? this.f2332t[r9] : p2(fVar);
                this.E.n(iA, fVarP2);
            } else {
                fVarP2 = this.f2332t[iG];
            }
            f fVar2 = fVarP2;
            cVar.f2347e = fVar2;
            if (fVar.f2489e == 1) {
                d(viewB);
            } else {
                e(viewB, r9);
            }
            v2(viewB, cVar, r9);
            if (fVar.f2489e == 1) {
                int iL2 = cVar.f2348f ? l2(i10) : fVar2.l(i10);
                int iE4 = this.f2333u.e(viewB) + iL2;
                if (z6 && cVar.f2348f) {
                    d.a aVarY1 = Y1(iL2);
                    aVarY1.f2352b = -1;
                    aVarY1.f2351a = iA;
                    this.E.a(aVarY1);
                }
                i7 = iE4;
                iE = iL2;
            } else {
                int iO2 = cVar.f2348f ? o2(i10) : fVar2.p(i10);
                iE = iO2 - this.f2333u.e(viewB);
                if (z6 && cVar.f2348f) {
                    d.a aVarZ1 = Z1(iO2);
                    aVarZ1.f2352b = 1;
                    aVarZ1.f2351a = iA;
                    this.E.a(aVarZ1);
                }
                i7 = iO2;
            }
            if (cVar.f2348f && fVar.f2488d == -1) {
                if (z6) {
                    this.M = true;
                } else {
                    if (!(fVar.f2489e == 1 ? O1() : P1())) {
                        d.a aVarF = this.E.f(iA);
                        if (aVarF != null) {
                            aVarF.f2354d = true;
                        }
                        this.M = true;
                    }
                }
            }
            Q1(viewB, cVar, fVar);
            if (t2() && this.f2335w == 1) {
                int i11 = cVar.f2348f ? this.f2334v.i() : this.f2334v.i() - (((this.f2331s - 1) - fVar2.f2369e) * this.f2336x);
                iE3 = i11;
                iE2 = i11 - this.f2334v.e(viewB);
            } else {
                int iM = cVar.f2348f ? this.f2334v.m() : (fVar2.f2369e * this.f2336x) + this.f2334v.m();
                iE2 = iM;
                iE3 = this.f2334v.e(viewB) + iM;
            }
            if (this.f2335w == 1) {
                staggeredGridLayoutManager = this;
                view = viewB;
                i8 = iE2;
                iE2 = iE;
                i9 = iE3;
            } else {
                staggeredGridLayoutManager = this;
                view = viewB;
                i8 = iE;
                i9 = i7;
                i7 = iE3;
            }
            staggeredGridLayoutManager.z0(view, i8, iE2, i9, i7);
            if (cVar.f2348f) {
                K2(this.f2337y.f2489e, i6);
            } else {
                Q2(fVar2, this.f2337y.f2489e, i6);
            }
            A2(uVar, this.f2337y);
            if (this.f2337y.f2492h && viewB.hasFocusable()) {
                if (cVar.f2348f) {
                    this.B.clear();
                } else {
                    this.B.set(fVar2.f2369e, false);
                }
            }
            z5 = true;
            r9 = 0;
        }
        if (!z5) {
            A2(uVar, this.f2337y);
        }
        int iM2 = this.f2337y.f2489e == -1 ? this.f2333u.m() - o2(this.f2333u.m()) : l2(this.f2333u.i()) - this.f2333u.i();
        if (iM2 > 0) {
            return Math.min(fVar.f2486b, iM2);
        }
        return 0;
    }

    private int c2(int i6) {
        int iJ = J();
        for (int i7 = 0; i7 < iJ; i7++) {
            int iH0 = h0(I(i7));
            if (iH0 >= 0 && iH0 < i6) {
                return iH0;
            }
        }
        return 0;
    }

    private int g2(int i6) {
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            int iH0 = h0(I(iJ));
            if (iH0 >= 0 && iH0 < i6) {
                return iH0;
            }
        }
        return 0;
    }

    private void h2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z5) {
        int i6;
        int iL2 = l2(Integer.MIN_VALUE);
        if (iL2 != Integer.MIN_VALUE && (i6 = this.f2333u.i() - iL2) > 0) {
            int i7 = i6 - (-F2(-i6, uVar, zVar));
            if (!z5 || i7 <= 0) {
                return;
            }
            this.f2333u.r(i7);
        }
    }

    private void i2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z5) {
        int iM;
        int iO2 = o2(Integer.MAX_VALUE);
        if (iO2 != Integer.MAX_VALUE && (iM = iO2 - this.f2333u.m()) > 0) {
            int iF2 = iM - F2(iM, uVar, zVar);
            if (!z5 || iF2 <= 0) {
                return;
            }
            this.f2333u.r(-iF2);
        }
    }

    private int l2(int i6) {
        int iL = this.f2332t[0].l(i6);
        for (int i7 = 1; i7 < this.f2331s; i7++) {
            int iL2 = this.f2332t[i7].l(i6);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int m2(int i6) {
        int iP = this.f2332t[0].p(i6);
        for (int i7 = 1; i7 < this.f2331s; i7++) {
            int iP2 = this.f2332t[i7].p(i6);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int n2(int i6) {
        int iL = this.f2332t[0].l(i6);
        for (int i7 = 1; i7 < this.f2331s; i7++) {
            int iL2 = this.f2332t[i7].l(i6);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int o2(int i6) {
        int iP = this.f2332t[0].p(i6);
        for (int i7 = 1; i7 < this.f2331s; i7++) {
            int iP2 = this.f2332t[i7].p(i6);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f p2(androidx.recyclerview.widget.f fVar) {
        int i6;
        int i7;
        int i8;
        if (x2(fVar.f2489e)) {
            i7 = this.f2331s - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = this.f2331s;
            i7 = 0;
            i8 = 1;
        }
        f fVar2 = null;
        if (fVar.f2489e == 1) {
            int iM = this.f2333u.m();
            int i9 = Integer.MAX_VALUE;
            while (i7 != i6) {
                f fVar3 = this.f2332t[i7];
                int iL = fVar3.l(iM);
                if (iL < i9) {
                    fVar2 = fVar3;
                    i9 = iL;
                }
                i7 += i8;
            }
            return fVar2;
        }
        int i10 = this.f2333u.i();
        int i11 = Integer.MIN_VALUE;
        while (i7 != i6) {
            f fVar4 = this.f2332t[i7];
            int iP = fVar4.p(i10);
            if (iP > i11) {
                fVar2 = fVar4;
                i11 = iP;
            }
            i7 += i8;
        }
        return fVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void q2(int i6, int i7, int i8) {
        int i9;
        int i10;
        int iK2 = this.A ? k2() : j2();
        if (i8 != 8) {
            i9 = i6 + i7;
        } else {
            if (i6 >= i7) {
                i9 = i6 + 1;
                i10 = i7;
                this.E.h(i10);
                if (i8 != 1) {
                    this.E.j(i6, i7);
                } else if (i8 == 2) {
                    this.E.k(i6, i7);
                } else if (i8 == 8) {
                    this.E.k(i6, 1);
                    this.E.j(i7, 1);
                }
                if (i9 > iK2) {
                    return;
                }
                if (i10 <= (this.A ? j2() : k2())) {
                    t1();
                    return;
                }
                return;
            }
            i9 = i7 + 1;
        }
        i10 = i6;
        this.E.h(i10);
        if (i8 != 1) {
        }
        if (i9 > iK2) {
        }
    }

    private void u2(View view, int i6, int i7, boolean z5) {
        j(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int iR2 = R2(i6, i8 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i9 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int iR22 = R2(i7, i9 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z5 ? H1(view, iR2, iR22, cVar) : F1(view, iR2, iR22, cVar)) {
            view.measure(iR2, iR22);
        }
    }

    private void v2(View view, c cVar, boolean z5) {
        int iK;
        int iK2;
        if (cVar.f2348f) {
            if (this.f2335w != 1) {
                u2(view, RecyclerView.o.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z5);
                return;
            }
            iK = this.J;
        } else {
            if (this.f2335w != 1) {
                iK = RecyclerView.o.K(o0(), p0(), e0() + f0(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                iK2 = RecyclerView.o.K(this.f2336x, X(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
                u2(view, iK, iK2, z5);
            }
            iK = RecyclerView.o.K(this.f2336x, p0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false);
        }
        iK2 = RecyclerView.o.K(W(), X(), g0() + d0(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
        u2(view, iK, iK2, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z5) {
        e eVar;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && zVar.b() == 0) {
            k1(uVar);
            bVar.c();
            return;
        }
        boolean z6 = true;
        boolean z7 = (bVar.f2344e && this.C == -1 && this.I == null) ? false : true;
        if (z7) {
            bVar.c();
            if (this.I != null) {
                N1(bVar);
            } else {
                E2();
                bVar.f2342c = this.A;
            }
            N2(zVar, bVar);
            bVar.f2344e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f2342c != this.G || t2() != this.H)) {
            this.E.b();
            bVar.f2343d = true;
        }
        if (J() > 0 && ((eVar = this.I) == null || eVar.f2357c < 1)) {
            if (bVar.f2343d) {
                for (int i6 = 0; i6 < this.f2331s; i6++) {
                    this.f2332t[i6].e();
                    int i7 = bVar.f2341b;
                    if (i7 != Integer.MIN_VALUE) {
                        this.f2332t[i6].v(i7);
                    }
                }
            } else if (z7 || this.L.f2345f == null) {
                for (int i8 = 0; i8 < this.f2331s; i8++) {
                    this.f2332t[i8].b(this.A, bVar.f2341b);
                }
                this.L.d(this.f2332t);
            } else {
                for (int i9 = 0; i9 < this.f2331s; i9++) {
                    f fVar = this.f2332t[i9];
                    fVar.e();
                    fVar.v(this.L.f2345f[i9]);
                }
            }
        }
        w(uVar);
        this.f2337y.f2485a = false;
        this.M = false;
        P2(this.f2334v.n());
        O2(bVar.f2340a, zVar);
        if (bVar.f2342c) {
            G2(-1);
            b2(uVar, this.f2337y, zVar);
            G2(1);
        } else {
            G2(1);
            b2(uVar, this.f2337y, zVar);
            G2(-1);
        }
        androidx.recyclerview.widget.f fVar2 = this.f2337y;
        fVar2.f2487c = bVar.f2340a + fVar2.f2488d;
        b2(uVar, fVar2, zVar);
        D2();
        if (J() > 0) {
            if (this.A) {
                h2(uVar, zVar, true);
                i2(uVar, zVar, false);
            } else {
                i2(uVar, zVar, true);
                h2(uVar, zVar, false);
            }
        }
        if (!z5 || zVar.e()) {
            z6 = false;
        } else if (this.F != 0 && J() > 0 && (this.M || r2() != null)) {
            o1(this.P);
            if (!S1()) {
            }
        }
        if (zVar.e()) {
            this.L.c();
        }
        this.G = bVar.f2342c;
        this.H = t2();
        if (z6) {
            this.L.c();
            w2(uVar, zVar, false);
        }
    }

    private boolean x2(int i6) {
        if (this.f2335w == 0) {
            return (i6 == -1) != this.A;
        }
        return ((i6 == -1) == this.A) == t2();
    }

    private void z2(View view) {
        for (int i6 = this.f2331s - 1; i6 >= 0; i6--) {
            this.f2332t[i6].u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C0(int i6) {
        super.C0(i6);
        for (int i7 = 0; i7 < this.f2331s; i7++) {
            this.f2332t[i7].r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void C1(Rect rect, int i6, int i7) {
        int iN;
        int iN2;
        int iE0 = e0() + f0();
        int iG0 = g0() + d0();
        if (this.f2335w == 1) {
            iN2 = RecyclerView.o.n(i7, rect.height() + iG0, b0());
            iN = RecyclerView.o.n(i6, (this.f2336x * this.f2331s) + iE0, c0());
        } else {
            iN = RecyclerView.o.n(i6, rect.width() + iE0, c0());
            iN2 = RecyclerView.o.n(i7, (this.f2336x * this.f2331s) + iG0, b0());
        }
        B1(iN, iN2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p D() {
        return this.f2335w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D0(int i6) {
        super.D0(i6);
        for (int i7 = 0; i7 < this.f2331s; i7++) {
            this.f2332t[i7].r(i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    int F2(int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (J() == 0 || i6 == 0) {
            return 0;
        }
        y2(i6, zVar);
        int iB2 = b2(uVar, this.f2337y, zVar);
        if (this.f2337y.f2486b >= iB2) {
            i6 = i6 < 0 ? -iB2 : iB2;
        }
        this.f2333u.r(-i6);
        this.G = this.A;
        androidx.recyclerview.widget.f fVar = this.f2337y;
        fVar.f2486b = 0;
        A2(uVar, fVar);
        return i6;
    }

    public void H2(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        g(null);
        if (i6 == this.f2335w) {
            return;
        }
        this.f2335w = i6;
        i iVar = this.f2333u;
        this.f2333u = this.f2334v;
        this.f2334v = iVar;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.I0(recyclerView, uVar);
        o1(this.P);
        for (int i6 = 0; i6 < this.f2331s; i6++) {
            this.f2332t[i6].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I1(RecyclerView recyclerView, RecyclerView.z zVar, int i6) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i6);
        J1(gVar);
    }

    public void I2(boolean z5) {
        g(null);
        e eVar = this.I;
        if (eVar != null && eVar.f2362h != z5) {
            eVar.f2362h = z5;
        }
        this.f2338z = z5;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View J0(View view, int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        View viewB;
        View viewM;
        if (J() == 0 || (viewB = B(view)) == null) {
            return null;
        }
        E2();
        int iX1 = X1(i6);
        if (iX1 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewB.getLayoutParams();
        boolean z5 = cVar.f2348f;
        f fVar = cVar.f2347e;
        int iK2 = iX1 == 1 ? k2() : j2();
        O2(iK2, zVar);
        G2(iX1);
        androidx.recyclerview.widget.f fVar2 = this.f2337y;
        fVar2.f2487c = fVar2.f2488d + iK2;
        fVar2.f2486b = (int) (this.f2333u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f2337y;
        fVar3.f2492h = true;
        fVar3.f2485a = false;
        b2(uVar, fVar3, zVar);
        this.G = this.A;
        if (!z5 && (viewM = fVar.m(iK2, iX1)) != null && viewM != viewB) {
            return viewM;
        }
        if (x2(iX1)) {
            for (int i7 = this.f2331s - 1; i7 >= 0; i7--) {
                View viewM2 = this.f2332t[i7].m(iK2, iX1);
                if (viewM2 != null && viewM2 != viewB) {
                    return viewM2;
                }
            }
        } else {
            for (int i8 = 0; i8 < this.f2331s; i8++) {
                View viewM3 = this.f2332t[i8].m(iK2, iX1);
                if (viewM3 != null && viewM3 != viewB) {
                    return viewM3;
                }
            }
        }
        boolean z6 = (this.f2338z ^ true) == (iX1 == -1);
        if (!z5) {
            View viewC = C(z6 ? fVar.f() : fVar.g());
            if (viewC != null && viewC != viewB) {
                return viewC;
            }
        }
        if (x2(iX1)) {
            for (int i9 = this.f2331s - 1; i9 >= 0; i9--) {
                if (i9 != fVar.f2369e) {
                    f[] fVarArr = this.f2332t;
                    View viewC2 = C(z6 ? fVarArr[i9].f() : fVarArr[i9].g());
                    if (viewC2 != null && viewC2 != viewB) {
                        return viewC2;
                    }
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f2331s; i10++) {
                f[] fVarArr2 = this.f2332t;
                View viewC3 = C(z6 ? fVarArr2[i10].f() : fVarArr2[i10].g());
                if (viewC3 != null && viewC3 != viewB) {
                    return viewC3;
                }
            }
        }
        return null;
    }

    public void J2(int i6) {
        g(null);
        if (i6 != this.f2331s) {
            s2();
            this.f2331s = i6;
            this.B = new BitSet(this.f2331s);
            this.f2332t = new f[this.f2331s];
            for (int i7 = 0; i7 < this.f2331s; i7++) {
                this.f2332t[i7] = new f(i7);
            }
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            View viewE2 = e2(false);
            View viewD2 = d2(false);
            if (viewE2 == null || viewD2 == null) {
                return;
            }
            int iH0 = h0(viewE2);
            int iH02 = h0(viewD2);
            if (iH0 < iH02) {
                accessibilityEvent.setFromIndex(iH0);
                accessibilityEvent.setToIndex(iH02);
            } else {
                accessibilityEvent.setFromIndex(iH02);
                accessibilityEvent.setToIndex(iH0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean L1() {
        return this.I == null;
    }

    boolean M2(RecyclerView.z zVar, b bVar) {
        int i6;
        int iM;
        int iG;
        if (!zVar.e() && (i6 = this.C) != -1) {
            if (i6 >= 0 && i6 < zVar.b()) {
                e eVar = this.I;
                if (eVar == null || eVar.f2355a == -1 || eVar.f2357c < 1) {
                    View viewC = C(this.C);
                    if (viewC != null) {
                        bVar.f2340a = this.A ? k2() : j2();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f2342c) {
                                iM = this.f2333u.i() - this.D;
                                iG = this.f2333u.d(viewC);
                            } else {
                                iM = this.f2333u.m() + this.D;
                                iG = this.f2333u.g(viewC);
                            }
                            bVar.f2341b = iM - iG;
                            return true;
                        }
                        if (this.f2333u.e(viewC) > this.f2333u.n()) {
                            bVar.f2341b = bVar.f2342c ? this.f2333u.i() : this.f2333u.m();
                            return true;
                        }
                        int iG2 = this.f2333u.g(viewC) - this.f2333u.m();
                        if (iG2 < 0) {
                            bVar.f2341b = -iG2;
                            return true;
                        }
                        int i7 = this.f2333u.i() - this.f2333u.d(viewC);
                        if (i7 < 0) {
                            bVar.f2341b = i7;
                            return true;
                        }
                        bVar.f2341b = Integer.MIN_VALUE;
                    } else {
                        int i8 = this.C;
                        bVar.f2340a = i8;
                        int i9 = this.D;
                        if (i9 == Integer.MIN_VALUE) {
                            bVar.f2342c = R1(i8) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i9);
                        }
                        bVar.f2343d = true;
                    }
                } else {
                    bVar.f2341b = Integer.MIN_VALUE;
                    bVar.f2340a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int N(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f2335w == 1 ? this.f2331s : super.N(uVar, zVar);
    }

    void N2(RecyclerView.z zVar, b bVar) {
        if (M2(zVar, bVar) || L2(zVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.f2340a = 0;
    }

    boolean O1() {
        int iL = this.f2332t[0].l(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f2331s; i6++) {
            if (this.f2332t[i6].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void P0(RecyclerView.u uVar, RecyclerView.z zVar, View view, y yVar) {
        int iE;
        int i6;
        int iE2;
        int i7;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.O0(view, yVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f2335w == 0) {
            iE = cVar.e();
            i6 = cVar.f2348f ? this.f2331s : 1;
            iE2 = -1;
            i7 = -1;
        } else {
            iE = -1;
            i6 = -1;
            iE2 = cVar.e();
            i7 = cVar.f2348f ? this.f2331s : 1;
        }
        yVar.Z(y.c.a(iE, i6, iE2, i7, false, false));
    }

    boolean P1() {
        int iP = this.f2332t[0].p(Integer.MIN_VALUE);
        for (int i6 = 1; i6 < this.f2331s; i6++) {
            if (this.f2332t[i6].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void P2(int i6) {
        this.f2336x = i6 / this.f2331s;
        this.J = View.MeasureSpec.makeMeasureSpec(i6, this.f2334v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void R0(RecyclerView recyclerView, int i6, int i7) {
        q2(i6, i7, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView recyclerView) {
        this.E.b();
        t1();
    }

    boolean S1() {
        int iJ2;
        int iK2;
        if (J() == 0 || this.F == 0 || !r0()) {
            return false;
        }
        if (this.A) {
            iJ2 = k2();
            iK2 = j2();
        } else {
            iJ2 = j2();
            iK2 = k2();
        }
        if (iJ2 == 0 && r2() != null) {
            this.E.b();
        } else {
            if (!this.M) {
                return false;
            }
            int i6 = this.A ? -1 : 1;
            int i7 = iK2 + 1;
            d.a aVarE = this.E.e(iJ2, i7, i6, true);
            if (aVarE == null) {
                this.M = false;
                this.E.d(i7);
                return false;
            }
            d.a aVarE2 = this.E.e(iJ2, aVarE.f2351a, i6 * (-1), true);
            if (aVarE2 == null) {
                this.E.d(aVarE.f2351a);
            } else {
                this.E.d(aVarE2.f2351a + 1);
            }
        }
        u1();
        t1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        q2(i6, i7, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i6, int i7) {
        q2(i6, i7, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        q2(i6, i7, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.u uVar, RecyclerView.z zVar) {
        w2(uVar, zVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.z zVar) {
        super.Y0(zVar);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF a(int i6) {
        int iR1 = R1(i6);
        PointF pointF = new PointF();
        if (iR1 == 0) {
            return null;
        }
        if (this.f2335w == 0) {
            pointF.x = iR1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iR1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.I = (e) parcelable;
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable d1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f2362h = this.f2338z;
        eVar.f2363k = this.G;
        eVar.f2364l = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.f2349a) == null) {
            eVar.f2359e = 0;
        } else {
            eVar.f2360f = iArr;
            eVar.f2359e = iArr.length;
            eVar.f2361g = dVar.f2350b;
        }
        if (J() > 0) {
            eVar.f2355a = this.G ? k2() : j2();
            eVar.f2356b = f2();
            int i6 = this.f2331s;
            eVar.f2357c = i6;
            eVar.f2358d = new int[i6];
            for (int i7 = 0; i7 < this.f2331s; i7++) {
                if (this.G) {
                    iP = this.f2332t[i7].l(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f2333u.i();
                        iP -= iM;
                    }
                } else {
                    iP = this.f2332t[i7].p(Integer.MIN_VALUE);
                    if (iP != Integer.MIN_VALUE) {
                        iM = this.f2333u.m();
                        iP -= iM;
                    }
                }
                eVar.f2358d[i7] = iP;
            }
        } else {
            eVar.f2355a = -1;
            eVar.f2356b = -1;
            eVar.f2357c = 0;
        }
        return eVar;
    }

    View d2(boolean z5) {
        int iM = this.f2333u.m();
        int i6 = this.f2333u.i();
        View view = null;
        for (int iJ = J() - 1; iJ >= 0; iJ--) {
            View viewI = I(iJ);
            int iG = this.f2333u.g(viewI);
            int iD = this.f2333u.d(viewI);
            if (iD > iM && iG < i6) {
                if (iD <= i6 || !z5) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(int i6) {
        if (i6 == 0) {
            S1();
        }
    }

    View e2(boolean z5) {
        int iM = this.f2333u.m();
        int i6 = this.f2333u.i();
        int iJ = J();
        View view = null;
        for (int i7 = 0; i7 < iJ; i7++) {
            View viewI = I(i7);
            int iG = this.f2333u.g(viewI);
            if (this.f2333u.d(viewI) > iM && iG < i6) {
                if (iG >= iM || !z5) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    int f2() {
        View viewD2 = this.A ? d2(true) : e2(true);
        if (viewD2 == null) {
            return -1;
        }
        return h0(viewD2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(String str) {
        if (this.I == null) {
            super.g(str);
        }
    }

    int j2() {
        if (J() == 0) {
            return 0;
        }
        return h0(I(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean k() {
        return this.f2335w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int k0(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f2335w == 0 ? this.f2331s : super.k0(uVar, zVar);
    }

    int k2() {
        int iJ = J();
        if (iJ == 0) {
            return 0;
        }
        return h0(I(iJ - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.f2335w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void o(int i6, int i7, RecyclerView.z zVar, RecyclerView.o.c cVar) {
        int iL;
        int iP;
        if (this.f2335w != 0) {
            i6 = i7;
        }
        if (J() == 0 || i6 == 0) {
            return;
        }
        y2(i6, zVar);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.f2331s) {
            this.O = new int[this.f2331s];
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f2331s; i9++) {
            androidx.recyclerview.widget.f fVar = this.f2337y;
            if (fVar.f2488d == -1) {
                iL = fVar.f2490f;
                iP = this.f2332t[i9].p(iL);
            } else {
                iL = this.f2332t[i9].l(fVar.f2491g);
                iP = this.f2337y.f2491g;
            }
            int i10 = iL - iP;
            if (i10 >= 0) {
                this.O[i8] = i10;
                i8++;
            }
        }
        Arrays.sort(this.O, 0, i8);
        for (int i11 = 0; i11 < i8 && this.f2337y.a(zVar); i11++) {
            cVar.a(this.f2337y.f2487c, this.O[i11]);
            androidx.recyclerview.widget.f fVar2 = this.f2337y;
            fVar2.f2487c += fVar2.f2488d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int q(RecyclerView.z zVar) {
        return U1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.z zVar) {
        return V1(zVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View r2() {
        int i6;
        int i7;
        boolean z5;
        int iJ = J() - 1;
        BitSet bitSet = new BitSet(this.f2331s);
        bitSet.set(0, this.f2331s, true);
        byte b6 = (this.f2335w == 1 && t2()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            i6 = -1;
        } else {
            i6 = iJ + 1;
            iJ = 0;
        }
        int i8 = iJ < i6 ? 1 : -1;
        while (iJ != i6) {
            View viewI = I(iJ);
            c cVar = (c) viewI.getLayoutParams();
            if (bitSet.get(cVar.f2347e.f2369e)) {
                if (T1(cVar.f2347e)) {
                    return viewI;
                }
                bitSet.clear(cVar.f2347e.f2369e);
            }
            if (!cVar.f2348f && (i7 = iJ + i8) != i6) {
                View viewI2 = I(i7);
                if (this.A) {
                    int iD = this.f2333u.d(viewI);
                    int iD2 = this.f2333u.d(viewI2);
                    if (iD < iD2) {
                        return viewI;
                    }
                    z5 = iD == iD2;
                } else {
                    int iG = this.f2333u.g(viewI);
                    int iG2 = this.f2333u.g(viewI2);
                    if (iG > iG2) {
                        return viewI;
                    }
                    if (iG == iG2) {
                    }
                }
                if (z5) {
                    if ((cVar.f2347e.f2369e - ((c) viewI2.getLayoutParams()).f2347e.f2369e < 0) != (b6 < 0)) {
                        return viewI;
                    }
                } else {
                    continue;
                }
            }
            iJ += i8;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return W1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean s0() {
        return this.F != 0;
    }

    public void s2() {
        this.E.b();
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.z zVar) {
        return U1(zVar);
    }

    boolean t2() {
        return Z() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.z zVar) {
        return V1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return W1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w1(int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        return F2(i6, uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void x1(int i6) {
        e eVar = this.I;
        if (eVar != null && eVar.f2355a != i6) {
            eVar.e();
        }
        this.C = i6;
        this.D = Integer.MIN_VALUE;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y1(int i6, RecyclerView.u uVar, RecyclerView.z zVar) {
        return F2(i6, uVar, zVar);
    }

    void y2(int i6, RecyclerView.z zVar) {
        int iJ2;
        int i7;
        if (i6 > 0) {
            iJ2 = k2();
            i7 = 1;
        } else {
            iJ2 = j2();
            i7 = -1;
        }
        this.f2337y.f2485a = true;
        O2(iJ2, zVar);
        G2(i7);
        androidx.recyclerview.widget.f fVar = this.f2337y;
        fVar.f2487c = iJ2 + fVar.f2488d;
        fVar.f2486b = Math.abs(i6);
    }
}
