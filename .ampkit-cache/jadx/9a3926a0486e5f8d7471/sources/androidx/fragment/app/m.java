package androidx.fragment.app;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import e0.b0;
import e0.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f1890a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f1891b = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f1892c = w();

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f1893a;

        a(ArrayList arrayList) {
            this.f1893a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.A(this.f1893a, 4);
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f1894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f1895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f1896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Fragment f1897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList f1898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f1899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ArrayList f1900g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Object f1901h;

        b(Object obj, o oVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f1894a = obj;
            this.f1895b = oVar;
            this.f1896c = view;
            this.f1897d = fragment;
            this.f1898e = arrayList;
            this.f1899f = arrayList2;
            this.f1900g = arrayList3;
            this.f1901h = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f1894a;
            if (obj != null) {
                this.f1895b.p(obj, this.f1896c);
                this.f1899f.addAll(m.k(this.f1895b, this.f1894a, this.f1897d, this.f1898e, this.f1896c));
            }
            if (this.f1900g != null) {
                if (this.f1901h != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f1896c);
                    this.f1895b.q(this.f1901h, this.f1900g, arrayList);
                }
                this.f1900g.clear();
                this.f1900g.add(this.f1896c);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f1902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f1903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l.a f1905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ View f1906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ o f1907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Rect f1908g;

        c(Fragment fragment, Fragment fragment2, boolean z5, l.a aVar, View view, o oVar, Rect rect) {
            this.f1902a = fragment;
            this.f1903b = fragment2;
            this.f1904c = z5;
            this.f1905d = aVar;
            this.f1906e = view;
            this.f1907f = oVar;
            this.f1908g = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.f(this.f1902a, this.f1903b, this.f1904c, this.f1905d, false);
            View view = this.f1906e;
            if (view != null) {
                this.f1907f.k(view, this.f1908g);
            }
        }
    }

    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f1909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l.a f1910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f1911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f1912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList f1913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f1914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Fragment f1915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Fragment f1916h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f1917k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ ArrayList f1918l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f1919m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Rect f1920n;

        d(o oVar, l.a aVar, Object obj, e eVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z5, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f1909a = oVar;
            this.f1910b = aVar;
            this.f1911c = obj;
            this.f1912d = eVar;
            this.f1913e = arrayList;
            this.f1914f = view;
            this.f1915g = fragment;
            this.f1916h = fragment2;
            this.f1917k = z5;
            this.f1918l = arrayList2;
            this.f1919m = obj2;
            this.f1920n = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.a aVarH = m.h(this.f1909a, this.f1910b, this.f1911c, this.f1912d);
            if (aVarH != null) {
                this.f1913e.addAll(aVarH.values());
                this.f1913e.add(this.f1914f);
            }
            m.f(this.f1915g, this.f1916h, this.f1917k, aVarH, false);
            Object obj = this.f1911c;
            if (obj != null) {
                this.f1909a.z(obj, this.f1918l, this.f1913e);
                View viewS = m.s(aVarH, this.f1912d, this.f1919m, this.f1917k);
                if (viewS != null) {
                    this.f1909a.k(viewS, this.f1920n);
                }
            }
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fragment f1921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f1923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f1924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1925e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1926f;

        e() {
        }
    }

    static void A(ArrayList arrayList, int i6) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i6);
        }
    }

    static void B(h hVar, ArrayList arrayList, ArrayList arrayList2, int i6, int i7, boolean z5) {
        if (hVar.f1798q < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i8 = i6; i8 < i7; i8++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i8);
            if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                e(aVar, sparseArray, z5);
            } else {
                c(aVar, sparseArray, z5);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(hVar.f1799r.i());
            int size = sparseArray.size();
            for (int i9 = 0; i9 < size; i9++) {
                int iKeyAt = sparseArray.keyAt(i9);
                l.a aVarD = d(iKeyAt, arrayList, arrayList2, i6, i7);
                e eVar = (e) sparseArray.valueAt(i9);
                if (z5) {
                    o(hVar, iKeyAt, eVar, view, aVarD);
                } else {
                    n(hVar, iKeyAt, eVar, view, aVarD);
                }
            }
        }
    }

    private static void a(ArrayList arrayList, l.a aVar, Collection collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.m(size);
            if (collection.contains(b0.J(view))) {
                arrayList.add(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(androidx.fragment.app.a aVar, l.a aVar2, SparseArray sparseArray, boolean z5, boolean z6) {
        int i6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        View view;
        Fragment fragment = aVar2.f1883b;
        if (fragment == null || (i6 = fragment.f1712x) == 0) {
            return;
        }
        int i7 = z5 ? f1890a[aVar2.f1882a] : aVar2.f1882a;
        boolean z11 = false;
        if (i7 == 1) {
            if (z6) {
                z7 = (fragment.f1700l || fragment.f1714z) ? false : true;
                z11 = z7;
                z8 = true;
                z10 = false;
                z9 = false;
            } else {
                z7 = fragment.N;
                z11 = z7;
                z8 = true;
                z10 = false;
                z9 = false;
            }
        } else if (i7 == 3) {
            boolean z12 = fragment.f1700l;
            boolean z13 = z6 ? !(!z12 || fragment.f1714z) : !(z12 || (view = fragment.H) == null || view.getVisibility() != 0 || fragment.P < 0.0f);
            z9 = z13;
            z8 = false;
            z10 = true;
        } else if (i7 == 4) {
            if (!z6 ? !fragment.f1700l || fragment.f1714z : !fragment.O || !fragment.f1700l || !fragment.f1714z) {
            }
            z9 = z13;
            z8 = false;
            z10 = true;
        } else if (i7 != 5) {
            if (i7 != 6) {
                if (i7 != 7) {
                    z8 = false;
                    z10 = false;
                    z9 = false;
                }
                if (z6) {
                }
            }
            boolean z122 = fragment.f1700l;
            if (z6) {
            }
            z9 = z13;
            z8 = false;
            z10 = true;
        } else if (z6) {
            if (!fragment.O || fragment.f1714z || !fragment.f1700l) {
            }
            z11 = z7;
            z8 = true;
            z10 = false;
            z9 = false;
        } else {
            z7 = fragment.f1714z;
            z11 = z7;
            z8 = true;
            z10 = false;
            z9 = false;
        }
        e eVarP = (e) sparseArray.get(i6);
        if (z11) {
            eVarP = p(eVarP, sparseArray, i6);
            eVarP.f1921a = fragment;
            eVarP.f1922b = z5;
            eVarP.f1923c = aVar;
        }
        e eVarP2 = eVarP;
        if (!z6 && z8) {
            if (eVarP2 != null && eVarP2.f1924d == fragment) {
                eVarP2.f1924d = null;
            }
            h hVar = aVar.f1758s;
            if (fragment.f1690b < 1 && hVar.f1798q >= 1 && !aVar.f1880q) {
                hVar.J0(fragment);
                hVar.R0(fragment, 1, 0, 0, false);
            }
        }
        if (z9 && (eVarP2 == null || eVarP2.f1924d == null)) {
            eVarP2 = p(eVarP2, sparseArray, i6);
            eVarP2.f1924d = fragment;
            eVarP2.f1925e = z5;
            eVarP2.f1926f = aVar;
        }
        if (z6 || !z10 || eVarP2 == null || eVarP2.f1921a != fragment) {
            return;
        }
        eVarP2.f1921a = null;
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray sparseArray, boolean z5) {
        int size = aVar.f1864a.size();
        for (int i6 = 0; i6 < size; i6++) {
            b(aVar, (l.a) aVar.f1864a.get(i6), sparseArray, false, z5);
        }
    }

    private static l.a d(int i6, ArrayList arrayList, ArrayList arrayList2, int i7, int i8) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        l.a aVar = new l.a();
        for (int i9 = i8 - 1; i9 >= i7; i9--) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i9);
            if (aVar2.s(i6)) {
                boolean zBooleanValue = ((Boolean) arrayList2.get(i9)).booleanValue();
                ArrayList arrayList5 = aVar2.f1878o;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.f1878o;
                        arrayList4 = aVar2.f1879p;
                    } else {
                        ArrayList arrayList6 = aVar2.f1878o;
                        arrayList3 = aVar2.f1879p;
                        arrayList4 = arrayList6;
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        String str = (String) arrayList4.get(i10);
                        String str2 = (String) arrayList3.get(i10);
                        String str3 = (String) aVar.remove(str2);
                        if (str3 != null) {
                            aVar.put(str, str3);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray sparseArray, boolean z5) {
        if (aVar.f1758s.f1800s.e()) {
            for (int size = aVar.f1864a.size() - 1; size >= 0; size--) {
                b(aVar, (l.a) aVar.f1864a.get(size), sparseArray, true, z5);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z5, l.a aVar, boolean z6) {
        if (z5) {
            fragment2.r();
        } else {
            fragment.r();
        }
    }

    private static boolean g(o oVar, List list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!oVar.e(list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    static l.a h(o oVar, l.a aVar, Object obj, e eVar) {
        ArrayList arrayList;
        Fragment fragment = eVar.f1921a;
        View viewK = fragment.K();
        if (aVar.isEmpty() || obj == null || viewK == null) {
            aVar.clear();
            return null;
        }
        l.a aVar2 = new l.a();
        oVar.j(aVar2, viewK);
        androidx.fragment.app.a aVar3 = eVar.f1923c;
        if (eVar.f1922b) {
            fragment.t();
            arrayList = aVar3.f1878o;
        } else {
            fragment.r();
            arrayList = aVar3.f1879p;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        x(aVar, aVar2);
        return aVar2;
    }

    private static l.a i(o oVar, l.a aVar, Object obj, e eVar) {
        ArrayList arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = eVar.f1924d;
        l.a aVar2 = new l.a();
        oVar.j(aVar2, fragment.a1());
        androidx.fragment.app.a aVar3 = eVar.f1926f;
        if (eVar.f1925e) {
            fragment.r();
            arrayList = aVar3.f1879p;
        } else {
            fragment.t();
            arrayList = aVar3.f1878o;
        }
        aVar2.o(arrayList);
        aVar.o(aVar2.keySet());
        return aVar2;
    }

    private static o j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object objS = fragment.s();
            if (objS != null) {
                arrayList.add(objS);
            }
            Object objE = fragment.E();
            if (objE != null) {
                arrayList.add(objE);
            }
            Object objG = fragment.G();
            if (objG != null) {
                arrayList.add(objG);
            }
        }
        if (fragment2 != null) {
            Object objQ = fragment2.q();
            if (objQ != null) {
                arrayList.add(objQ);
            }
            Object objB = fragment2.B();
            if (objB != null) {
                arrayList.add(objB);
            }
            Object objF = fragment2.F();
            if (objF != null) {
                arrayList.add(objF);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        o oVar = f1891b;
        if (oVar != null && g(oVar, arrayList)) {
            return oVar;
        }
        o oVar2 = f1892c;
        if (oVar2 != null && g(oVar2, arrayList)) {
            return oVar2;
        }
        if (oVar == null && oVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList k(o oVar, Object obj, Fragment fragment, ArrayList arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        View viewK = fragment.K();
        if (viewK != null) {
            oVar.f(arrayList2, viewK);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        oVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(o oVar, ViewGroup viewGroup, View view, l.a aVar, e eVar, ArrayList arrayList, ArrayList arrayList2, Object obj, Object obj2) {
        Object objT;
        l.a aVar2;
        Object obj3;
        Rect rect;
        Fragment fragment = eVar.f1921a;
        Fragment fragment2 = eVar.f1924d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z5 = eVar.f1922b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            objT = null;
        } else {
            objT = t(oVar, fragment, fragment2, z5);
            aVar2 = aVar;
        }
        l.a aVarI = i(oVar, aVar2, objT, eVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarI.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z5, aVarI, true);
        if (obj3 != null) {
            rect = new Rect();
            oVar.y(obj3, view, arrayList);
            z(oVar, obj3, obj2, aVarI, eVar.f1925e, eVar.f1926f);
            if (obj != null) {
                oVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        w.a(viewGroup, new d(oVar, aVar, obj3, eVar, arrayList2, view, fragment, fragment2, z5, arrayList, obj, rect));
        return obj3;
    }

    private static Object m(o oVar, ViewGroup viewGroup, View view, l.a aVar, e eVar, ArrayList arrayList, ArrayList arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = eVar.f1921a;
        Fragment fragment2 = eVar.f1924d;
        if (fragment != null) {
            fragment.a1().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z5 = eVar.f1922b;
        Object objT = aVar.isEmpty() ? null : t(oVar, fragment, fragment2, z5);
        l.a aVarI = i(oVar, aVar, objT, eVar);
        l.a aVarH = h(oVar, aVar, objT, eVar);
        if (aVar.isEmpty()) {
            if (aVarI != null) {
                aVarI.clear();
            }
            if (aVarH != null) {
                aVarH.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarI, aVar.keySet());
            a(arrayList2, aVarH, aVar.values());
            obj3 = objT;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z5, aVarI, true);
        if (obj3 != null) {
            arrayList2.add(view);
            oVar.y(obj3, view, arrayList);
            z(oVar, obj3, obj2, aVarI, eVar.f1925e, eVar.f1926f);
            Rect rect2 = new Rect();
            View viewS = s(aVarH, eVar, obj, z5);
            if (viewS != null) {
                oVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = viewS;
        } else {
            view2 = null;
            rect = null;
        }
        w.a(viewGroup, new c(fragment, fragment2, z5, aVarH, view2, oVar, rect));
        return obj3;
    }

    private static void n(h hVar, int i6, e eVar, View view, l.a aVar) {
        Fragment fragment;
        Fragment fragment2;
        o oVarJ;
        Object obj;
        ViewGroup viewGroup = hVar.f1800s.e() ? (ViewGroup) hVar.f1800s.d(i6) : null;
        if (viewGroup == null || (oVarJ = j((fragment2 = eVar.f1924d), (fragment = eVar.f1921a))) == null) {
            return;
        }
        boolean z5 = eVar.f1922b;
        boolean z6 = eVar.f1925e;
        Object objQ = q(oVarJ, fragment, z5);
        Object objR = r(oVarJ, fragment2, z6);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object objL = l(oVarJ, viewGroup, view, aVar, eVar, arrayList, arrayList2, objQ, objR);
        if (objQ == null && objL == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList arrayListK = k(oVarJ, obj, fragment2, arrayList, view);
        Object obj2 = (arrayListK == null || arrayListK.isEmpty()) ? null : obj;
        oVarJ.a(objQ, view);
        Object objU = u(oVarJ, objQ, obj2, objL, fragment, eVar.f1922b);
        if (objU != null) {
            ArrayList arrayList3 = new ArrayList();
            oVarJ.t(objU, objQ, arrayList3, obj2, arrayListK, objL, arrayList2);
            y(oVarJ, viewGroup, fragment, view, arrayList2, objQ, arrayList3, obj2, arrayListK);
            oVarJ.w(viewGroup, arrayList2, aVar);
            oVarJ.c(viewGroup, objU);
            oVarJ.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(h hVar, int i6, e eVar, View view, l.a aVar) {
        Fragment fragment;
        Fragment fragment2;
        o oVarJ;
        Object obj;
        ViewGroup viewGroup = hVar.f1800s.e() ? (ViewGroup) hVar.f1800s.d(i6) : null;
        if (viewGroup == null || (oVarJ = j((fragment2 = eVar.f1924d), (fragment = eVar.f1921a))) == null) {
            return;
        }
        boolean z5 = eVar.f1922b;
        boolean z6 = eVar.f1925e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object objQ = q(oVarJ, fragment, z5);
        Object objR = r(oVarJ, fragment2, z6);
        Object objM = m(oVarJ, viewGroup, view, aVar, eVar, arrayList2, arrayList, objQ, objR);
        if (objQ == null && objM == null) {
            obj = objR;
            if (obj == null) {
                return;
            }
        } else {
            obj = objR;
        }
        ArrayList arrayListK = k(oVarJ, obj, fragment2, arrayList2, view);
        ArrayList arrayListK2 = k(oVarJ, objQ, fragment, arrayList, view);
        A(arrayListK2, 4);
        Object objU = u(oVarJ, objQ, obj, objM, fragment, z5);
        if (objU != null) {
            v(oVarJ, obj, fragment2, arrayListK);
            ArrayList arrayListO = oVarJ.o(arrayList);
            oVarJ.t(objU, objQ, arrayListK2, obj, arrayListK, objM, arrayList);
            oVarJ.c(viewGroup, objU);
            oVarJ.x(viewGroup, arrayList2, arrayList, arrayListO, aVar);
            A(arrayListK2, 0);
            oVarJ.z(objM, arrayList2, arrayList);
        }
    }

    private static e p(e eVar, SparseArray sparseArray, int i6) {
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        sparseArray.put(i6, eVar2);
        return eVar2;
    }

    private static Object q(o oVar, Fragment fragment, boolean z5) {
        if (fragment == null) {
            return null;
        }
        return oVar.g(z5 ? fragment.B() : fragment.q());
    }

    private static Object r(o oVar, Fragment fragment, boolean z5) {
        if (fragment == null) {
            return null;
        }
        return oVar.g(z5 ? fragment.E() : fragment.s());
    }

    static View s(l.a aVar, e eVar, Object obj, boolean z5) {
        ArrayList arrayList;
        androidx.fragment.app.a aVar2 = eVar.f1923c;
        if (obj == null || aVar == null || (arrayList = aVar2.f1878o) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) aVar.get((String) (z5 ? aVar2.f1878o : aVar2.f1879p).get(0));
    }

    private static Object t(o oVar, Fragment fragment, Fragment fragment2, boolean z5) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return oVar.A(oVar.g(z5 ? fragment2.G() : fragment.F()));
    }

    private static Object u(o oVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z5) {
        return (obj == null || obj2 == null || fragment == null) ? true : z5 ? fragment.k() : fragment.j() ? oVar.n(obj2, obj, obj3) : oVar.m(obj2, obj, obj3);
    }

    private static void v(o oVar, Object obj, Fragment fragment, ArrayList arrayList) {
        if (fragment != null && obj != null && fragment.f1700l && fragment.f1714z && fragment.O) {
            fragment.g1(true);
            oVar.r(obj, fragment.K(), arrayList);
            w.a(fragment.G, new a(arrayList));
        }
    }

    private static o w() {
        try {
            return (o) n0.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void x(l.a aVar, l.a aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey((String) aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void y(o oVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList arrayList, Object obj, ArrayList arrayList2, Object obj2, ArrayList arrayList3) {
        w.a(viewGroup, new b(obj, oVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }

    private static void z(o oVar, Object obj, Object obj2, l.a aVar, boolean z5, androidx.fragment.app.a aVar2) {
        ArrayList arrayList = aVar2.f1878o;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = (View) aVar.get((String) (z5 ? aVar2.f1879p : aVar2.f1878o).get(0));
        oVar.v(obj, view);
        if (obj2 != null) {
            oVar.v(obj2, view);
        }
    }
}
