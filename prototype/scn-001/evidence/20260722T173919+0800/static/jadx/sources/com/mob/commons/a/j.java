package com.mob.commons.a;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class j extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.mob.commons.k f13283c;

    public j() {
        super("p", 0L, null, 0L, 0L);
        a(0);
    }

    private static synchronized boolean m() {
        if (f13283c != null) {
            return false;
        }
        f13283c = new com.mob.commons.k() { // from class: com.mob.commons.a.j.1
            @Override // com.mob.commons.k
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    j jVar = new j();
                    jVar.b(false).a(Long.valueOf(System.currentTimeMillis())).a(true);
                    d.a().a(jVar, 0L, 0);
                }
            }
        };
        com.mob.commons.l.a().a(f13283c);
        return true;
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (g()) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put(com.mob.commons.m.a("004gHca$hd"), "PVMT");
        map.put(com.mob.commons.m.a("008Vba_bgdg,bgbd8d"), this.f13252b);
        if (!com.mob.commons.j.a().f13452a.get()) {
            map.putAll(com.mob.commons.j.a().c());
            com.mob.commons.j.a().f13452a.compareAndSet(false, true);
        }
        com.mob.commons.c.a().a(System.currentTimeMillis(), map);
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        m();
    }
}
