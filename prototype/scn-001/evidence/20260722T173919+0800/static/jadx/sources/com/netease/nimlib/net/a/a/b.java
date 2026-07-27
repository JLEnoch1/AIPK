package com.netease.nimlib.net.a.a;

import android.os.Handler;
import com.netease.nimlib.o.y;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f15650a = com.netease.nimlib.c.b.a.b(com.netease.nimlib.c.b());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15652c;
    private long d = 0;

    b(String str, String str2) {
        this.f15651b = str;
        this.f15652c = str2;
    }

    private void c(String str, final String str2) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onExpire(eVar, str2);
                    }
                }
            }
        });
    }

    private void d(final String str, final long j) {
        final List<e> listE;
        long jA = y.a();
        if (jA - this.d < 200 || (listE = e(str)) == null) {
            return;
        }
        this.d = jA;
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.4
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onProgress(eVar, j);
                    }
                }
                h hVarB = g.a().b(str);
                if (hVarB != null) {
                    hVarB.a(j);
                }
            }
        });
    }

    private List<e> e(String str) {
        return g.a().a(str);
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void a(String str) {
        c(str);
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void b(String str) {
        d(str);
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void a(String str, String str2) {
        d(str, str2);
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void b(String str, long j) {
        c(str, j);
    }

    private void c(String str) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.2
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onStart(eVar);
                    }
                }
            }
        });
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void a(String str, long j) {
        d(str, j);
    }

    @Override // com.netease.nimlib.net.a.a.a
    public void b(String str, String str2) {
        c(str, str2);
    }

    private synchronized void a(String str, List<e> list) {
        HashSet<String> hashSet = new HashSet();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            hashSet.add(list.get(i2).c());
        }
        for (String str2 : hashSet) {
            i++;
            if (i == hashSet.size()) {
                com.netease.nimlib.net.a.c.a.b(this.f15652c, str2);
            } else {
                com.netease.nimlib.net.a.c.a.a(this.f15652c, str2);
            }
        }
    }

    private void c(String str, final long j) {
        final List<e> listE = e(str);
        if (listE == null) {
            return;
        }
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.3
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onGetLength(eVar, j);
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
        a(str, listE);
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.5
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onOK(eVar);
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
        a(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.6
            @Override // java.lang.Runnable
            public void run() {
                for (e eVar : listE) {
                    if (!eVar.g() && eVar.h() != null) {
                        eVar.h().onFail(eVar, str2);
                    }
                }
            }
        });
    }

    private void a(final Runnable runnable) {
        f15650a.post(new Runnable() { // from class: com.netease.nimlib.net.a.a.b.7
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
