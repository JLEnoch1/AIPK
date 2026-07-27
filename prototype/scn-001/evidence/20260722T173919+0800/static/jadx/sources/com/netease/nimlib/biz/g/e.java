package com.netease.nimlib.biz.g;

import android.os.Handler;
import android.util.SparseArray;
import com.netease.nimlib.biz.c.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<a> f14845a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14846b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14847c = 1;
    private AtomicInteger d = new AtomicInteger(0);
    private Handler e = com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f14848a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14850c = false;

        a(d dVar) {
            this.f14848a = dVar;
        }

        public int a() {
            return this.f14848a.e();
        }

        public int b() {
            return this.f14848a.b().i().l();
        }

        public com.netease.nimlib.biz.d.a c() {
            return this.f14848a.b();
        }

        public boolean d() {
            return this.f14850c;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.a(this, false);
        }

        public void a(boolean z) {
            this.f14850c = z;
        }
    }

    private List<a> f() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f14845a) {
            for (int i = 0; i < this.f14845a.size(); i++) {
                arrayList.add(this.f14845a.valueAt(i));
            }
        }
        return arrayList;
    }

    public void b() {
        if (this.d.compareAndSet(1, 0)) {
            synchronized (this.f14845a) {
                this.f14845a.clear();
            }
        }
    }

    public com.netease.nimlib.biz.d.a c(com.netease.nimlib.biz.e.a aVar) {
        a aVarD;
        if (a("retrieve request") && (aVarD = d(aVar)) != null) {
            return aVarD.f14848a.b();
        }
        return null;
    }

    public void c() {
    }

    public void d() {
        if (a("onLogin")) {
            List<a> listF = f();
            com.netease.nimlib.log.c.b.a.d("TaskMgr", "onLogin, dump pending tasks count=" + listF.size());
            Iterator<a> it = listF.iterator();
            while (it.hasNext()) {
                a(it.next(), true);
            }
        }
    }

    public List<d> e() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f14845a) {
            for (int i = 0; i < this.f14845a.size(); i++) {
                a aVarValueAt = this.f14845a.valueAt(i);
                if (aVarValueAt != null && !aVarValueAt.d()) {
                    aVarValueAt.a(true);
                    if (aVarValueAt.a() > 0) {
                        this.e.removeCallbacks(aVarValueAt);
                        d dVar = aVarValueAt.f14848a;
                        if (dVar != null) {
                            arrayList.add(dVar);
                        }
                    }
                }
            }
        }
        com.netease.nimlib.log.c.b.a.d("TaskMgr", "breakPendingTasks, pending tasks count=" + arrayList.size());
        return arrayList;
    }

    public void a() {
        this.d.compareAndSet(0, 1);
    }

    public boolean a(d dVar) {
        if (!a("pend task") || !dVar.d()) {
            return false;
        }
        a(new a(dVar));
        return true;
    }

    @Override // com.netease.nimlib.biz.c.h
    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        d dVar;
        if (!a("on processed")) {
            return false;
        }
        a aVarD = d(aVar);
        if (aVarD != null && (dVar = aVarD.f14848a) != null) {
            dVar.a(aVar);
        }
        com.netease.nimlib.n.e.a(aVar.j(), aVar.r(), com.netease.nimlib.n.b.b.kSendAwaitablePacket);
        return a(aVar.p(), aVar) != null;
    }

    private a d(com.netease.nimlib.biz.e.a aVar) {
        d dVar;
        synchronized (this.f14845a) {
            a aVar2 = this.f14845a.get(aVar.j().l());
            if (aVar2 == null || (dVar = aVar2.f14848a) == null || dVar.b().b() != aVar.j().j() || aVar2.f14848a.b().c() != aVar.q()) {
                return null;
            }
            return aVar2;
        }
    }

    @Override // com.netease.nimlib.biz.c.h
    public boolean a(com.netease.nimlib.biz.e.a aVar) {
        if (!a("pre process")) {
            return false;
        }
        synchronized (this.f14845a) {
            a aVarD = d(aVar);
            if (aVarD == null || aVarD.a() <= 0) {
                return false;
            }
            this.e.removeCallbacks(aVarD);
            return true;
        }
    }

    private void a(a aVar) {
        synchronized (this.f14845a) {
            int iB = aVar.b();
            a aVarA = a(iB);
            if (aVarA != null && aVar.a() > 0) {
                com.netease.nimlib.log.c.b.a.d("TaskMgr", "exist same old TimeoutTask , remove it");
                this.e.removeCallbacks(aVarA);
            }
            this.f14845a.put(iB, aVar);
            if (aVar.a() > 0) {
                this.e.postDelayed(aVar, ((long) aVar.a()) * 1000);
            }
        }
    }

    private a a(int i) {
        a aVar;
        synchronized (this.f14845a) {
            aVar = this.f14845a.get(i);
        }
        return aVar;
    }

    private a a(int i, com.netease.nimlib.biz.e.a aVar) {
        a aVar2;
        synchronized (this.f14845a) {
            aVar2 = this.f14845a.get(i);
            if (aVar2 != null) {
                d dVar = aVar2.f14848a;
                if (aVar == null || dVar == null || (dVar.b().b() == aVar.j().j() && dVar.b().c() == aVar.q())) {
                    this.f14845a.remove(i);
                } else {
                    aVar2 = null;
                }
            }
        }
        if (aVar2 != null && aVar2.a() > 0) {
            this.e.removeCallbacks(aVar2);
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar, boolean z) {
        if (aVar == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("TaskMgr", "onTimeout, key=" + aVar.b() + ", request = " + aVar.c() + ", onLogin=" + z);
        if (a("onTimeout")) {
            if (aVar.d()) {
                com.netease.nimlib.log.c.b.a.d("TaskMgr", "onTimeout, task is removed, key=" + aVar.b());
                return;
            }
            int iB = aVar.b();
            a aVarA = a(iB);
            if (aVarA == null) {
                com.netease.nimlib.log.c.b.a.d("TaskMgr", "onTimeout, when timeout, maybe has been revoked");
                return;
            }
            if (z || aVarA.f14848a.c()) {
                aVarA = a(iB, (com.netease.nimlib.biz.e.a) null);
            }
            if (aVarA != null) {
                if (z) {
                    aVarA.f14848a.g();
                } else {
                    aVarA.f14848a.f();
                }
            }
        }
    }

    private boolean a(String str) {
        boolean z = this.d.get() == 1;
        if (!z) {
            com.netease.nimlib.log.c.b.a.d("TaskMgr", str + " while not running");
        }
        return z;
    }
}
