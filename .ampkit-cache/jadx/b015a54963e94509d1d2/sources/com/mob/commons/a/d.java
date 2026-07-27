package com.mob.commons.a;

import com.mob.commons.s;
import com.mob.commons.y;
import com.mob.commons.z;
import com.mob.tools.utils.ResHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f13266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f13267b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CopyOnWriteArrayList<c> f13268c = new CopyOnWriteArrayList<>();

    private d() {
    }

    public static d a() {
        if (f13266a == null) {
            synchronized (y.class) {
                if (f13266a == null) {
                    f13266a = new d();
                }
            }
        }
        return f13266a;
    }

    private long c() {
        return ((Integer) ResHelper.forceCast(com.mob.commons.b.a(s.a("0034djWji"), 300), 300)).intValue() * 1000;
    }

    public void b() {
        if (this.f13267b.compareAndSet(false, true)) {
            a(new a(), 0);
            a(new b(), 0);
            a(new e(), 0);
            a(new f(), 0);
            a(new k(), 0);
            g gVar = new g();
            gVar.a(true);
            a(gVar, 0);
            a(new h(), 0);
            a(new j(), 0);
            a(new i(), 0);
            a(new m(), 0);
            a(new n(), 0);
            a(new o(), 0);
            z.f13535c.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f13268c.size() <= 0) {
            l.a().d(c(), this);
            return;
        }
        if (!com.mob.commons.b.d() || !com.mob.commons.d.j()) {
            l.a().d(60000L, this);
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (c cVar : this.f13268c) {
                if (jCurrentTimeMillis >= cVar.j()) {
                    cVar.h();
                }
            }
        } catch (Throwable unused) {
        }
        l.a().d(c(), this);
    }

    public <T extends c> void a(T t, int i) {
        if (i != 1) {
            if (i != 3) {
                this.f13268c.add(t);
                return;
            } else {
                this.f13268c.add(0, t);
                return;
            }
        }
        for (c cVar : this.f13268c) {
            if (t.k() == cVar.k()) {
                this.f13268c.set(this.f13268c.indexOf(cVar), t);
            } else {
                this.f13268c.add(t);
            }
        }
    }

    public void a(c cVar, long j, int i) {
        if (j == 0 && (i == 0 || i == 3)) {
            cVar.h();
        } else {
            l.a().a(j, cVar, i);
        }
    }
}
