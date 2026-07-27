package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Cloneable {
    private static final int[] I = {2, 1, 3, 4};
    private static final g J = new a();
    private static ThreadLocal K = new ThreadLocal();
    private e F;
    private l.a G;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList f12338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList f12339w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12319a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12320b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12321c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f12322d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f12323e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f12324f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f12325g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f12326h = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f12327k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList f12328l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f12329m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList f12330n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList f12331o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f12332p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f12333q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t f12334r = new t();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t f12335s = new t();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    p f12336t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int[] f12337u = I;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ViewGroup f12340x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f12341y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    ArrayList f12342z = new ArrayList();
    private int A = 0;
    private boolean B = false;
    private boolean C = false;
    private ArrayList D = null;
    private ArrayList E = new ArrayList();
    private g H = J;

    static class a extends g {
        a() {
        }

        @Override // n0.g
        public Path a(float f6, float f7, float f8, float f9) {
            Path path = new Path();
            path.moveTo(f6, f7);
            path.lineTo(f8, f9);
            return path;
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l.a f12343a;

        b(l.a aVar) {
            this.f12343a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12343a.remove(animator);
            l.this.f12342z.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.f12342z.add(animator);
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.o();
            animator.removeListener(this);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f12346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f12347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f12348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p0 f12349d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l f12350e;

        d(View view, String str, l lVar, p0 p0Var, s sVar) {
            this.f12346a = view;
            this.f12347b = str;
            this.f12348c = sVar;
            this.f12349d = p0Var;
            this.f12350e = lVar;
        }
    }

    public static abstract class e {
    }

    public interface f {
        void a(l lVar);

        void b(l lVar);

        void c(l lVar);

        void d(l lVar);

        void e(l lVar);
    }

    private static boolean G(s sVar, s sVar2, String str) {
        Object obj = sVar.f12385a.get(str);
        Object obj2 = sVar2.f12385a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void H(l.a aVar, l.a aVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) sparseArray.valueAt(i6);
            if (view2 != null && F(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i6))) != null && F(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f12338v.add(sVar);
                    this.f12339w.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void I(l.a aVar, l.a aVar2) {
        s sVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.i(size);
            if (view != null && F(view) && (sVar = (s) aVar2.remove(view)) != null && F(sVar.f12386b)) {
                this.f12338v.add((s) aVar.k(size));
                this.f12339w.add(sVar);
            }
        }
    }

    private void J(l.a aVar, l.a aVar2, l.d dVar, l.d dVar2) {
        View view;
        int iL = dVar.l();
        for (int i6 = 0; i6 < iL; i6++) {
            View view2 = (View) dVar.m(i6);
            if (view2 != null && F(view2) && (view = (View) dVar2.e(dVar.h(i6))) != null && F(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f12338v.add(sVar);
                    this.f12339w.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void K(l.a aVar, l.a aVar2, l.a aVar3, l.a aVar4) {
        View view;
        int size = aVar3.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = (View) aVar3.m(i6);
            if (view2 != null && F(view2) && (view = (View) aVar4.get(aVar3.i(i6))) != null && F(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.f12338v.add(sVar);
                    this.f12339w.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void L(t tVar, t tVar2) {
        l.a aVar = new l.a(tVar.f12388a);
        l.a aVar2 = new l.a(tVar2.f12388a);
        int i6 = 0;
        while (true) {
            int[] iArr = this.f12337u;
            if (i6 >= iArr.length) {
                c(aVar, aVar2);
                return;
            }
            int i7 = iArr[i6];
            if (i7 == 1) {
                I(aVar, aVar2);
            } else if (i7 == 2) {
                K(aVar, aVar2, tVar.f12391d, tVar2.f12391d);
            } else if (i7 == 3) {
                H(aVar, aVar2, tVar.f12389b, tVar2.f12389b);
            } else if (i7 == 4) {
                J(aVar, aVar2, tVar.f12390c, tVar2.f12390c);
            }
            i6++;
        }
    }

    private void R(Animator animator, l.a aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(l.a aVar, l.a aVar2) {
        for (int i6 = 0; i6 < aVar.size(); i6++) {
            s sVar = (s) aVar.m(i6);
            if (F(sVar.f12386b)) {
                this.f12338v.add(sVar);
                this.f12339w.add(null);
            }
        }
        for (int i7 = 0; i7 < aVar2.size(); i7++) {
            s sVar2 = (s) aVar2.m(i7);
            if (F(sVar2.f12386b)) {
                this.f12339w.add(sVar2);
                this.f12338v.add(null);
            }
        }
    }

    private static void d(t tVar, View view, s sVar) {
        tVar.f12388a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f12389b.indexOfKey(id) >= 0) {
                tVar.f12389b.put(id, null);
            } else {
                tVar.f12389b.put(id, view);
            }
        }
        String strJ = e0.b0.J(view);
        if (strJ != null) {
            if (tVar.f12391d.containsKey(strJ)) {
                tVar.f12391d.put(strJ, null);
            } else {
                tVar.f12391d.put(strJ, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f12390c.g(itemIdAtPosition) < 0) {
                    e0.b0.t0(view, true);
                    tVar.f12390c.i(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) tVar.f12390c.e(itemIdAtPosition);
                if (view2 != null) {
                    e0.b0.t0(view2, false);
                    tVar.f12390c.i(itemIdAtPosition, null);
                }
            }
        }
    }

    private void g(View view, boolean z5) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f12327k;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f12328l;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f12329m;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        if (((Class) this.f12329m.get(i6)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z5) {
                        i(sVar);
                    } else {
                        f(sVar);
                    }
                    sVar.f12387c.add(this);
                    h(sVar);
                    d(z5 ? this.f12334r : this.f12335s, view, sVar);
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f12331o;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f12332p;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f12333q;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i7 = 0; i7 < size2; i7++) {
                                    if (((Class) this.f12333q.get(i7)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                                g(viewGroup.getChildAt(i8), z5);
                            }
                        }
                    }
                }
            }
        }
    }

    private static l.a w() {
        l.a aVar = (l.a) K.get();
        if (aVar != null) {
            return aVar;
        }
        l.a aVar2 = new l.a();
        K.set(aVar2);
        return aVar2;
    }

    public List A() {
        return this.f12326h;
    }

    public List B() {
        return this.f12324f;
    }

    public String[] C() {
        return null;
    }

    public s D(View view, boolean z5) {
        p pVar = this.f12336t;
        if (pVar != null) {
            return pVar.D(view, z5);
        }
        return (s) (z5 ? this.f12334r : this.f12335s).f12388a.get(view);
    }

    public boolean E(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] strArrC = C();
        if (strArrC == null) {
            Iterator it = sVar.f12385a.keySet().iterator();
            while (it.hasNext()) {
                if (G(sVar, sVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrC) {
            if (!G(sVar, sVar2, str)) {
            }
        }
        return false;
        return true;
    }

    boolean F(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f12327k;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f12328l;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f12329m;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((Class) this.f12329m.get(i6)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f12330n != null && e0.b0.J(view) != null && this.f12330n.contains(e0.b0.J(view))) {
            return false;
        }
        if ((this.f12323e.size() == 0 && this.f12324f.size() == 0 && (((arrayList = this.f12326h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f12325g) == null || arrayList2.isEmpty()))) || this.f12323e.contains(Integer.valueOf(id)) || this.f12324f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f12325g;
        if (arrayList6 != null && arrayList6.contains(e0.b0.J(view))) {
            return true;
        }
        if (this.f12326h != null) {
            for (int i7 = 0; i7 < this.f12326h.size(); i7++) {
                if (((Class) this.f12326h.get(i7)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void M(View view) {
        if (this.C) {
            return;
        }
        l.a aVarW = w();
        int size = aVarW.size();
        p0 p0VarD = a0.d(view);
        for (int i6 = size - 1; i6 >= 0; i6--) {
            d dVar = (d) aVarW.m(i6);
            if (dVar.f12346a != null && p0VarD.equals(dVar.f12349d)) {
                n0.a.b((Animator) aVarW.i(i6));
            }
        }
        ArrayList arrayList = this.D;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.D.clone();
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((f) arrayList2.get(i7)).c(this);
            }
        }
        this.B = true;
    }

    void N(ViewGroup viewGroup) {
        d dVar;
        this.f12338v = new ArrayList();
        this.f12339w = new ArrayList();
        L(this.f12334r, this.f12335s);
        l.a aVarW = w();
        int size = aVarW.size();
        p0 p0VarD = a0.d(viewGroup);
        for (int i6 = size - 1; i6 >= 0; i6--) {
            Animator animator = (Animator) aVarW.i(i6);
            if (animator != null && (dVar = (d) aVarW.get(animator)) != null && dVar.f12346a != null && p0VarD.equals(dVar.f12349d)) {
                s sVar = dVar.f12348c;
                View view = dVar.f12346a;
                s sVarD = D(view, true);
                s sVarS = s(view, true);
                if (sVarD == null && sVarS == null) {
                    sVarS = (s) this.f12335s.f12388a.get(view);
                }
                if (!(sVarD == null && sVarS == null) && dVar.f12350e.E(sVar, sVarS)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarW.remove(animator);
                    }
                }
            }
        }
        n(viewGroup, this.f12334r, this.f12335s, this.f12338v, this.f12339w);
        S();
    }

    public l O(f fVar) {
        ArrayList arrayList = this.D;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.D.size() == 0) {
            this.D = null;
        }
        return this;
    }

    public l P(View view) {
        this.f12324f.remove(view);
        return this;
    }

    public void Q(View view) {
        if (this.B) {
            if (!this.C) {
                l.a aVarW = w();
                int size = aVarW.size();
                p0 p0VarD = a0.d(view);
                for (int i6 = size - 1; i6 >= 0; i6--) {
                    d dVar = (d) aVarW.m(i6);
                    if (dVar.f12346a != null && p0VarD.equals(dVar.f12349d)) {
                        n0.a.c((Animator) aVarW.i(i6));
                    }
                }
                ArrayList arrayList = this.D;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.D.clone();
                    int size2 = arrayList2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        ((f) arrayList2.get(i7)).a(this);
                    }
                }
            }
            this.B = false;
        }
    }

    protected void S() {
        Z();
        l.a aVarW = w();
        for (Animator animator : this.E) {
            if (aVarW.containsKey(animator)) {
                Z();
                R(animator, aVarW);
            }
        }
        this.E.clear();
        o();
    }

    public l T(long j6) {
        this.f12321c = j6;
        return this;
    }

    public void U(e eVar) {
        this.F = eVar;
    }

    public l V(TimeInterpolator timeInterpolator) {
        this.f12322d = timeInterpolator;
        return this;
    }

    public void W(g gVar) {
        if (gVar == null) {
            gVar = J;
        }
        this.H = gVar;
    }

    public void X(o oVar) {
    }

    public l Y(long j6) {
        this.f12320b = j6;
        return this;
    }

    protected void Z() {
        if (this.A == 0) {
            ArrayList arrayList = this.D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.D.clone();
                int size = arrayList2.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((f) arrayList2.get(i6)).d(this);
                }
            }
            this.C = false;
        }
        this.A++;
    }

    public l a(f fVar) {
        if (this.D == null) {
            this.D = new ArrayList();
        }
        this.D.add(fVar);
        return this;
    }

    String a0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f12321c != -1) {
            str2 = str2 + "dur(" + this.f12321c + ") ";
        }
        if (this.f12320b != -1) {
            str2 = str2 + "dly(" + this.f12320b + ") ";
        }
        if (this.f12322d != null) {
            str2 = str2 + "interp(" + this.f12322d + ") ";
        }
        if (this.f12323e.size() <= 0 && this.f12324f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f12323e.size() > 0) {
            for (int i6 = 0; i6 < this.f12323e.size(); i6++) {
                if (i6 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f12323e.get(i6);
            }
        }
        if (this.f12324f.size() > 0) {
            for (int i7 = 0; i7 < this.f12324f.size(); i7++) {
                if (i7 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f12324f.get(i7);
            }
        }
        return str3 + ")";
    }

    public l b(View view) {
        this.f12324f.add(view);
        return this;
    }

    protected void cancel() {
        for (int size = this.f12342z.size() - 1; size >= 0; size--) {
            ((Animator) this.f12342z.get(size)).cancel();
        }
        ArrayList arrayList = this.D;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.D.clone();
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((f) arrayList2.get(i6)).e(this);
        }
    }

    protected void e(Animator animator) {
        if (animator == null) {
            o();
            return;
        }
        if (p() >= 0) {
            animator.setDuration(p());
        }
        if (x() >= 0) {
            animator.setStartDelay(x() + animator.getStartDelay());
        }
        if (r() != null) {
            animator.setInterpolator(r());
        }
        animator.addListener(new c());
        animator.start();
    }

    public abstract void f(s sVar);

    void h(s sVar) {
    }

    public abstract void i(s sVar);

    void j(ViewGroup viewGroup, boolean z5) {
        ArrayList arrayList;
        ArrayList arrayList2;
        l.a aVar;
        k(z5);
        if ((this.f12323e.size() > 0 || this.f12324f.size() > 0) && (((arrayList = this.f12325g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f12326h) == null || arrayList2.isEmpty()))) {
            for (int i6 = 0; i6 < this.f12323e.size(); i6++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f12323e.get(i6)).intValue());
                if (viewFindViewById != null) {
                    s sVar = new s(viewFindViewById);
                    if (z5) {
                        i(sVar);
                    } else {
                        f(sVar);
                    }
                    sVar.f12387c.add(this);
                    h(sVar);
                    d(z5 ? this.f12334r : this.f12335s, viewFindViewById, sVar);
                }
            }
            for (int i7 = 0; i7 < this.f12324f.size(); i7++) {
                View view = (View) this.f12324f.get(i7);
                s sVar2 = new s(view);
                if (z5) {
                    i(sVar2);
                } else {
                    f(sVar2);
                }
                sVar2.f12387c.add(this);
                h(sVar2);
                d(z5 ? this.f12334r : this.f12335s, view, sVar2);
            }
        } else {
            g(viewGroup, z5);
        }
        if (z5 || (aVar = this.G) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i8 = 0; i8 < size; i8++) {
            arrayList3.add(this.f12334r.f12391d.remove((String) this.G.i(i8)));
        }
        for (int i9 = 0; i9 < size; i9++) {
            View view2 = (View) arrayList3.get(i9);
            if (view2 != null) {
                this.f12334r.f12391d.put((String) this.G.m(i9), view2);
            }
        }
    }

    void k(boolean z5) {
        t tVar;
        if (z5) {
            this.f12334r.f12388a.clear();
            this.f12334r.f12389b.clear();
            tVar = this.f12334r;
        } else {
            this.f12335s.f12388a.clear();
            this.f12335s.f12389b.clear();
            tVar = this.f12335s;
        }
        tVar.f12390c.b();
    }

    @Override // 
    /* JADX INFO: renamed from: l */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.E = new ArrayList();
            lVar.f12334r = new t();
            lVar.f12335s = new t();
            lVar.f12338v = null;
            lVar.f12339w = null;
            return lVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n(ViewGroup viewGroup, t tVar, t tVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        s sVar;
        int i6;
        Animator animator2;
        s sVar2;
        l.a aVarW = w();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            s sVar3 = (s) arrayList.get(i7);
            s sVar4 = (s) arrayList2.get(i7);
            if (sVar3 != null && !sVar3.f12387c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f12387c.contains(this)) {
                sVar4 = null;
            }
            if (sVar3 != null || sVar4 != null) {
                if (sVar3 == null || sVar4 == null || E(sVar3, sVar4)) {
                    Animator animatorM = m(viewGroup, sVar3, sVar4);
                    if (animatorM != null) {
                        if (sVar4 != null) {
                            View view2 = sVar4.f12386b;
                            String[] strArrC = C();
                            if (strArrC != null && strArrC.length > 0) {
                                sVar2 = new s(view2);
                                s sVar5 = (s) tVar2.f12388a.get(view2);
                                if (sVar5 != null) {
                                    int i8 = 0;
                                    while (i8 < strArrC.length) {
                                        Map map = sVar2.f12385a;
                                        Animator animator3 = animatorM;
                                        String str = strArrC[i8];
                                        map.put(str, sVar5.f12385a.get(str));
                                        i8++;
                                        animatorM = animator3;
                                        strArrC = strArrC;
                                    }
                                }
                                Animator animator4 = animatorM;
                                int size2 = aVarW.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= size2) {
                                        animator2 = animator4;
                                        break;
                                    }
                                    d dVar = (d) aVarW.get((Animator) aVarW.i(i9));
                                    if (dVar.f12348c != null && dVar.f12346a == view2 && dVar.f12347b.equals(t()) && dVar.f12348c.equals(sVar2)) {
                                        animator2 = null;
                                        break;
                                    }
                                    i9++;
                                }
                            } else {
                                animator2 = animatorM;
                                sVar2 = null;
                            }
                            view = view2;
                            animator = animator2;
                            sVar = sVar2;
                        } else {
                            view = sVar3.f12386b;
                            animator = animatorM;
                            sVar = null;
                        }
                        if (animator != null) {
                            i6 = size;
                            aVarW.put(animator, new d(view, t(), this, a0.d(viewGroup), sVar));
                            this.E.add(animator);
                        }
                    }
                    i6 = size;
                }
                i6 = size;
            }
            i7++;
            size = i6;
        }
        if (sparseIntArray.size() != 0) {
            for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
                Animator animator5 = (Animator) this.E.get(sparseIntArray.keyAt(i10));
                animator5.setStartDelay((((long) sparseIntArray.valueAt(i10)) - Long.MAX_VALUE) + animator5.getStartDelay());
            }
        }
    }

    protected void o() {
        int i6 = this.A - 1;
        this.A = i6;
        if (i6 == 0) {
            ArrayList arrayList = this.D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.D.clone();
                int size = arrayList2.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((f) arrayList2.get(i7)).b(this);
                }
            }
            for (int i8 = 0; i8 < this.f12334r.f12390c.l(); i8++) {
                View view = (View) this.f12334r.f12390c.m(i8);
                if (view != null) {
                    e0.b0.t0(view, false);
                }
            }
            for (int i9 = 0; i9 < this.f12335s.f12390c.l(); i9++) {
                View view2 = (View) this.f12335s.f12390c.m(i9);
                if (view2 != null) {
                    e0.b0.t0(view2, false);
                }
            }
            this.C = true;
        }
    }

    public long p() {
        return this.f12321c;
    }

    public e q() {
        return this.F;
    }

    public TimeInterpolator r() {
        return this.f12322d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.f12339w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f12338v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return (n0.s) r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    s s(View view, boolean z5) {
        p pVar = this.f12336t;
        if (pVar != null) {
            return pVar.s(view, z5);
        }
        ArrayList arrayList = z5 ? this.f12338v : this.f12339w;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            }
            s sVar = (s) arrayList.get(i6);
            if (sVar == null) {
                return null;
            }
            if (sVar.f12386b == view) {
                break;
            }
            i6++;
        }
    }

    public String t() {
        return this.f12319a;
    }

    public String toString() {
        return a0(HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public g u() {
        return this.H;
    }

    public o v() {
        return null;
    }

    public long x() {
        return this.f12320b;
    }

    public List y() {
        return this.f12323e;
    }

    public List z() {
        return this.f12325g;
    }
}
