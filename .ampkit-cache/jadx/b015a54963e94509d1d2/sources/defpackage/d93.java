package defpackage;

import freemarker.core.Environment;
import freemarker.core.i8;
import freemarker.core.w4;
import freemarker.core.w7;
import freemarker.debug.Breakpoint;
import freemarker.debug.EnvironmentSuspendedEvent;
import freemarker.template.Template;
import freemarker.template.utility.UndeclaredThrowableException;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.rmi.RemoteException;
import java.rmi.server.RemoteObject;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class d93 extends r90 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f20057b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f20058c = new HashSet();
    private final Map d = new HashMap();
    private final ReferenceQueue e = new ReferenceQueue();
    private final c93 f;
    private q90 g;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f20059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List f20060b;

        private b() {
            this.f20059a = new ArrayList();
            this.f20060b = new ArrayList();
        }

        boolean a() {
            return this.f20059a.isEmpty() && this.f20060b.isEmpty();
        }
    }

    private static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f20061a;

        c(String str, Template template, ReferenceQueue referenceQueue) {
            super(template, referenceQueue);
            this.f20061a = str;
        }
    }

    d93() {
        try {
            c93 c93Var = new c93(this);
            this.f = c93Var;
            q90 q90Var = new q90(RemoteObject.toStub(c93Var));
            this.g = q90Var;
            q90Var.f();
        } catch (RemoteException e) {
            e.printStackTrace();
            throw new UndeclaredThrowableException(e);
        }
    }

    private b f(String str) {
        b bVarG = g(str);
        if (bVarG != null) {
            return bVarG;
        }
        b bVar = new b();
        this.f20057b.put(str, bVar);
        return bVar;
    }

    private b g(String str) {
        j();
        return (b) this.f20057b.get(str);
    }

    private static w7 h(w7 w7Var, int i) {
        w7 w7Var2 = null;
        if (w7Var.h() > i || w7Var.p() < i) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Enumeration enumerationI = w7Var.I();
        while (enumerationI.hasMoreElements()) {
            w7 w7VarH = h((w7) enumerationI.nextElement(), i);
            if (w7VarH != null) {
                arrayList.add(w7VarH);
            }
        }
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                break;
            }
            w7 w7Var3 = (w7) arrayList.get(i2);
            if (w7Var2 == null) {
                w7Var2 = w7Var3;
            }
            if (w7Var3.h() == i && w7Var3.p() > i) {
                w7Var2 = w7Var3;
            }
            if (w7Var3.h() == w7Var3.p() && w7Var3.h() == i) {
                w7Var2 = w7Var3;
                break;
            }
            i2++;
        }
        return w7Var2 != null ? w7Var2 : w7Var;
    }

    private static void i(Template template, Breakpoint breakpoint) {
        w7 w7VarH = h(template.b2(), breakpoint.getLine());
        if (w7VarH == null) {
            return;
        }
        w7 w7VarF = i8.f(w7VarH);
        w7VarF.l0(w7VarF.W(w7VarH), new w4(w7VarH));
    }

    private void j() {
        while (true) {
            c cVar = (c) this.e.poll();
            if (cVar == null) {
                return;
            }
            b bVarG = g(cVar.f20061a);
            if (bVarG != null) {
                bVarG.f20059a.remove(cVar);
                if (bVarG.a()) {
                    this.f20057b.remove(cVar.f20061a);
                }
            }
        }
    }

    @Override // defpackage.r90
    void c(Template template) {
        String strW1 = template.W1();
        synchronized (this.f20057b) {
            b bVarF = f(strW1);
            bVarF.f20059a.add(new c(strW1, template, this.e));
            Iterator it = bVarF.f20060b.iterator();
            while (it.hasNext()) {
                i(template, (Breakpoint) it.next());
            }
        }
    }

    @Override // defpackage.r90
    boolean e(Environment environment, String str, int i) throws RemoteException {
        b93 b93Var = (b93) b93.b(environment);
        synchronized (this.f20058c) {
            this.f20058c.add(b93Var);
        }
        try {
            EnvironmentSuspendedEvent environmentSuspendedEvent = new EnvironmentSuspendedEvent(this, str, i, b93Var);
            synchronized (this.d) {
                Iterator it = this.d.values().iterator();
                while (it.hasNext()) {
                    ((p90) it.next()).a(environmentSuspendedEvent);
                }
            }
            synchronized (b93Var) {
                try {
                    b93Var.wait();
                } catch (InterruptedException unused) {
                }
            }
            boolean zC = b93Var.c();
            synchronized (this.f20058c) {
                this.f20058c.remove(b93Var);
            }
            return zC;
        } catch (Throwable th) {
            synchronized (this.f20058c) {
                this.f20058c.remove(b93Var);
                throw th;
            }
        }
    }
}
