package com.netease.nimlib.qchat;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<String, com.netease.nimlib.c.b.b> f16525b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<String, com.netease.nimlib.qchat.d.c> f16526c = new ConcurrentHashMap();
    private com.netease.nimlib.biz.c.h d = new com.netease.nimlib.biz.c.h() { // from class: com.netease.nimlib.qchat.l.1
        @Override // com.netease.nimlib.biz.c.h
        public boolean a(com.netease.nimlib.biz.e.a aVar) {
            return e.j().a(aVar);
        }

        @Override // com.netease.nimlib.biz.c.h
        public boolean b(com.netease.nimlib.biz.e.a aVar) {
            return e.j().b(aVar);
        }
    };

    private synchronized com.netease.nimlib.c.b.b b(String str) {
        if (!this.f16524a) {
            return null;
        }
        com.netease.nimlib.c.b.b bVar = this.f16525b.get(str);
        if (bVar == null) {
            bVar = new com.netease.nimlib.c.b.b("QChat-Response-" + str, com.netease.nimlib.c.b.b.f14874c, false);
            bVar.a();
            this.f16525b.put(str, bVar);
        }
        return bVar;
    }

    public synchronized com.netease.nimlib.qchat.d.c a(String str) {
        if (!this.f16524a) {
            return null;
        }
        com.netease.nimlib.qchat.d.c cVar = this.f16526c.get(str);
        if (cVar == null) {
            com.netease.nimlib.c.b.b bVarB = b(str);
            if (bVarB == null) {
                return null;
            }
            com.netease.nimlib.qchat.d.c cVar2 = new com.netease.nimlib.qchat.d.c(bVarB, this.d);
            this.f16526c.put(str, cVar2);
            cVar = cVar2;
        }
        return cVar;
    }

    synchronized void b() {
        this.f16524a = false;
        Iterator<com.netease.nimlib.c.b.b> it = this.f16525b.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f16525b.clear();
        this.f16526c.clear();
    }

    synchronized void a() {
        this.f16524a = true;
    }
}
