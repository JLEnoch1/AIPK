package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class w80 implements u80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f27324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f27325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f27326c;
    private final LinkedList<q80> d = new LinkedList<>();
    private final Set<s80> e = new HashSet();
    private final Set<s80> f = new HashSet();
    private final Map<Integer, s80> g = new HashMap();

    w80(String str, int i, int i2) {
        this.f27324a = str;
        this.f27325b = i;
        this.f27326c = i2;
    }

    private synchronized q80 f(s80 s80Var) {
        q80 next;
        s80 s80Var2;
        ListIterator<q80> listIterator = this.d.listIterator();
        do {
            if (!listIterator.hasNext()) {
                return null;
            }
            next = listIterator.next();
            s80Var2 = next.a() != null ? this.g.get(next.a()) : null;
            if (s80Var2 == null) {
                break;
            }
        } while (s80Var2 != s80Var);
        listIterator.remove();
        return next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public synchronized void g(s80 s80Var) {
        HashSet hashSet = new HashSet(this.e);
        this.f.remove(s80Var);
        this.e.add(s80Var);
        if (!s80Var.b() && s80Var.d() != null) {
            this.g.remove(s80Var.d());
        }
        i(s80Var);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            i((s80) it.next());
        }
    }

    private synchronized void i(s80 s80Var) {
        q80 q80VarF = f(s80Var);
        if (q80VarF != null) {
            this.f.add(s80Var);
            this.e.remove(s80Var);
            if (q80VarF.a() != null) {
                this.g.put(q80VarF.a(), s80Var);
            }
            s80Var.e(q80VarF);
        }
    }

    @Override // defpackage.u80
    public synchronized void a(q80 q80Var) {
        this.d.add(q80Var);
        Iterator it = new HashSet(this.e).iterator();
        while (it.hasNext()) {
            i((s80) it.next());
        }
    }

    @Override // defpackage.u80
    public /* synthetic */ void b(l80 l80Var, Runnable runnable) {
        t80.a(this, l80Var, runnable);
    }

    @Override // defpackage.u80
    public synchronized void c() {
        Iterator<s80> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        Iterator<s80> it2 = this.f.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
    }

    protected s80 e(String str, int i) {
        return new s80(str, i);
    }

    @Override // defpackage.u80
    public synchronized void start() {
        for (int i = 0; i < this.f27325b; i++) {
            final s80 s80VarE = e(this.f27324a + i, this.f27326c);
            s80VarE.g(new Runnable() { // from class: v80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27000a.g(s80VarE);
                }
            });
            this.e.add(s80VarE);
        }
    }
}
