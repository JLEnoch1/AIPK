package com.netease.nimlib.v2.c;

import android.os.Handler;
import com.netease.nimlib.o.y;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f16898a = com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16900c;
    private final c d;
    private long e = 0;

    b(c cVar, String str, String str2) {
        this.d = cVar;
        this.f16899b = str;
        this.f16900c = str2;
    }

    private void c(String str, final String str2) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.1
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().b(eVar, str2);
                    }
                }
            }
        });
    }

    private void d(final String str, final long j) {
        final List<e> listE;
        long jA = y.a();
        if (jA - this.e < 200 || (listE = e(str)) == null) {
            return;
        }
        this.e = jA;
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.4
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().a(eVar, j);
                    }
                }
                g gVarB = b.this.d.b(str);
                if (gVarB != null) {
                    gVarB.a(j);
                }
            }
        });
    }

    private List<e> e(String str) {
        return this.d.a(str);
    }

    @Override // com.netease.nimlib.v2.c.a
    public void b(String str) {
        d(str);
    }

    @Override // com.netease.nimlib.v2.c.a
    public void a(String str) {
        c(str);
    }

    @Override // com.netease.nimlib.v2.c.a
    public void b(String str, long j) {
        c(str, j);
    }

    private void c(String str) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.2
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().a(eVar);
                    }
                }
            }
        });
    }

    @Override // com.netease.nimlib.v2.c.a
    public void a(String str, String str2) {
        d(str, str2);
    }

    @Override // com.netease.nimlib.v2.c.a
    public void b(String str, String str2) {
        c(str, str2);
    }

    @Override // com.netease.nimlib.v2.c.a
    public void a(String str, long j) {
        d(str, j);
    }

    private synchronized void a(List<e> list) {
        HashSet<String> hashSet = new HashSet();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            hashSet.add(list.get(i2).b());
        }
        for (String str : hashSet) {
            i++;
            if (i == hashSet.size()) {
                com.netease.nimlib.net.a.c.a.b(this.f16900c, str);
            } else {
                com.netease.nimlib.net.a.c.a.a(this.f16900c, str);
            }
        }
    }

    private void c(String str, final long j) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.3
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().b(eVar, j);
                    }
                }
            }
        });
    }

    private void d(String str) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(listE);
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.5
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().b(eVar);
                    }
                }
            }
        });
    }

    private void d(String str, final String str2) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.v2.c.b.6
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.f() && eVar.g() != null) {
                        eVar.g().a(eVar, str2);
                    }
                }
            }
        });
    }

    private void a(final Runnable runnable) {
        f16898a.post(new Runnable() { // from class: com.netease.nimlib.v2.c.b.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d("RES", "download listener exception: " + th.getMessage());
                }
            }
        });
    }
}
