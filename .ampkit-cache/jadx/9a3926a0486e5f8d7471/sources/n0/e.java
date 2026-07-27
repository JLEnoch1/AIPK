package n0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import n0.l;

/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.o {

    class a extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f12298a;

        a(Rect rect) {
            this.f12298a = rect;
        }
    }

    class b implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f12300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f12301b;

        b(View view, ArrayList arrayList) {
            this.f12300a = view;
            this.f12301b = arrayList;
        }

        @Override // n0.l.f
        public void a(l lVar) {
        }

        @Override // n0.l.f
        public void b(l lVar) {
            lVar.O(this);
            this.f12300a.setVisibility(8);
            int size = this.f12301b.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((View) this.f12301b.get(i6)).setVisibility(0);
            }
        }

        @Override // n0.l.f
        public void c(l lVar) {
        }

        @Override // n0.l.f
        public void d(l lVar) {
        }

        @Override // n0.l.f
        public void e(l lVar) {
        }
    }

    class c extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f12303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f12304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f12305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f12306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f12307e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f12308f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f12303a = obj;
            this.f12304b = arrayList;
            this.f12305c = obj2;
            this.f12306d = arrayList2;
            this.f12307e = obj3;
            this.f12308f = arrayList3;
        }

        @Override // n0.l.f
        public void b(l lVar) {
            lVar.O(this);
        }

        @Override // n0.m, n0.l.f
        public void d(l lVar) {
            Object obj = this.f12303a;
            if (obj != null) {
                e.this.q(obj, this.f12304b, null);
            }
            Object obj2 = this.f12305c;
            if (obj2 != null) {
                e.this.q(obj2, this.f12306d, null);
            }
            Object obj3 = this.f12307e;
            if (obj3 != null) {
                e.this.q(obj3, this.f12308f, null);
            }
        }
    }

    class d extends l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f12310a;

        d(Rect rect) {
            this.f12310a = rect;
        }
    }

    private static boolean B(l lVar) {
        return (androidx.fragment.app.o.l(lVar.y()) && androidx.fragment.app.o.l(lVar.z()) && androidx.fragment.app.o.l(lVar.A())) ? false : true;
    }

    @Override // androidx.fragment.app.o
    public Object A(Object obj) {
        if (obj == null) {
            return null;
        }
        p pVar = new p();
        pVar.d0((l) obj);
        return pVar;
    }

    @Override // androidx.fragment.app.o
    public void a(Object obj, View view) {
        if (obj != null) {
            ((l) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.o
    public void b(Object obj, ArrayList arrayList) {
        l lVar = (l) obj;
        if (lVar == null) {
            return;
        }
        int i6 = 0;
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            int iG0 = pVar.g0();
            while (i6 < iG0) {
                b(pVar.f0(i6), arrayList);
                i6++;
            }
            return;
        }
        if (B(lVar) || !androidx.fragment.app.o.l(lVar.B())) {
            return;
        }
        int size = arrayList.size();
        while (i6 < size) {
            lVar.b((View) arrayList.get(i6));
            i6++;
        }
    }

    @Override // androidx.fragment.app.o
    public void c(ViewGroup viewGroup, Object obj) {
        n.a(viewGroup, (l) obj);
    }

    @Override // androidx.fragment.app.o
    public boolean e(Object obj) {
        return obj instanceof l;
    }

    @Override // androidx.fragment.app.o
    public Object g(Object obj) {
        if (obj != null) {
            return ((l) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.o
    public Object m(Object obj, Object obj2, Object obj3) {
        l lVarL0 = (l) obj;
        l lVar = (l) obj2;
        l lVar2 = (l) obj3;
        if (lVarL0 != null && lVar != null) {
            lVarL0 = new p().d0(lVarL0).d0(lVar).l0(1);
        } else if (lVarL0 == null) {
            lVarL0 = lVar != null ? lVar : null;
        }
        if (lVar2 == null) {
            return lVarL0;
        }
        p pVar = new p();
        if (lVarL0 != null) {
            pVar.d0(lVarL0);
        }
        pVar.d0(lVar2);
        return pVar;
    }

    @Override // androidx.fragment.app.o
    public Object n(Object obj, Object obj2, Object obj3) {
        p pVar = new p();
        if (obj != null) {
            pVar.d0((l) obj);
        }
        if (obj2 != null) {
            pVar.d0((l) obj2);
        }
        if (obj3 != null) {
            pVar.d0((l) obj3);
        }
        return pVar;
    }

    @Override // androidx.fragment.app.o
    public void p(Object obj, View view) {
        if (obj != null) {
            ((l) obj).P(view);
        }
    }

    @Override // androidx.fragment.app.o
    public void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        l lVar = (l) obj;
        int i6 = 0;
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            int iG0 = pVar.g0();
            while (i6 < iG0) {
                q(pVar.f0(i6), arrayList, arrayList2);
                i6++;
            }
            return;
        }
        if (B(lVar)) {
            return;
        }
        List listB = lVar.B();
        if (listB.size() == arrayList.size() && listB.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i6 < size) {
                lVar.b((View) arrayList2.get(i6));
                i6++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                lVar.P((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.o
    public void r(Object obj, View view, ArrayList arrayList) {
        ((l) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.o
    public void t(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((l) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.o
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((l) obj).U(new d(rect));
        }
    }

    @Override // androidx.fragment.app.o
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((l) obj).U(new a(rect));
        }
    }

    @Override // androidx.fragment.app.o
    public void y(Object obj, View view, ArrayList arrayList) {
        p pVar = (p) obj;
        List listB = pVar.B();
        listB.clear();
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            androidx.fragment.app.o.d(listB, (View) arrayList.get(i6));
        }
        listB.add(view);
        arrayList.add(view);
        b(pVar, arrayList);
    }

    @Override // androidx.fragment.app.o
    public void z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        p pVar = (p) obj;
        if (pVar != null) {
            pVar.B().clear();
            pVar.B().addAll(arrayList2);
            q(pVar, arrayList, arrayList2);
        }
    }
}
