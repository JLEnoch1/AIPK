package n0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f12355a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal f12356b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList f12357c = new ArrayList();

    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l f12358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ViewGroup f12359c;

        /* JADX INFO: renamed from: n0.n$a$a, reason: collision with other inner class name */
        class C0197a extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l.a f12360a;

            C0197a(l.a aVar) {
                this.f12360a = aVar;
            }

            @Override // n0.l.f
            public void b(l lVar) {
                ((ArrayList) this.f12360a.get(a.this.f12359c)).remove(lVar);
                lVar.O(this);
            }
        }

        a(l lVar, ViewGroup viewGroup) {
            this.f12358b = lVar;
            this.f12359c = viewGroup;
        }

        private void a() {
            this.f12359c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f12359c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!n.f12357c.remove(this.f12359c)) {
                return true;
            }
            l.a aVarB = n.b();
            ArrayList arrayList = (ArrayList) aVarB.get(this.f12359c);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarB.put(this.f12359c, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f12358b);
            this.f12358b.a(new C0197a(aVarB));
            this.f12358b.j(this.f12359c, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).Q(this.f12359c);
                }
            }
            this.f12358b.N(this.f12359c);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            n.f12357c.remove(this.f12359c);
            ArrayList arrayList = (ArrayList) n.b().get(this.f12359c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).Q(this.f12359c);
                }
            }
            this.f12358b.k(true);
        }
    }

    public static void a(ViewGroup viewGroup, l lVar) {
        if (f12357c.contains(viewGroup) || !e0.b0.R(viewGroup)) {
            return;
        }
        f12357c.add(viewGroup);
        if (lVar == null) {
            lVar = f12355a;
        }
        l lVarClone = lVar.clone();
        d(viewGroup, lVarClone);
        k.b(viewGroup, null);
        c(viewGroup, lVarClone);
    }

    static l.a b() {
        l.a aVar;
        WeakReference weakReference = (WeakReference) f12356b.get();
        if (weakReference != null && (aVar = (l.a) weakReference.get()) != null) {
            return aVar;
        }
        l.a aVar2 = new l.a();
        f12356b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, l lVar) {
        if (lVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(lVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, l lVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l) it.next()).M(viewGroup);
            }
        }
        if (lVar != null) {
            lVar.j(viewGroup, true);
        }
        k.a(viewGroup);
    }
}
