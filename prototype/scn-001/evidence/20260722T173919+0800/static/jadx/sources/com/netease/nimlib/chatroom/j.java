package com.netease.nimlib.chatroom;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.g.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, com.netease.nimlib.biz.g.e> f14995a;

    private com.netease.nimlib.biz.g.e d(String str) {
        com.netease.nimlib.biz.g.e eVar = f().get(str);
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f14995a.get(str);
                if (eVar == null) {
                    eVar = new com.netease.nimlib.biz.g.e();
                    eVar.a();
                    this.f14995a.put(str, eVar);
                }
            }
        }
        return eVar;
    }

    private Map<String, com.netease.nimlib.biz.g.e> f() {
        if (this.f14995a == null) {
            synchronized (this) {
                if (this.f14995a == null) {
                    this.f14995a = new HashMap(1);
                }
            }
        }
        return this.f14995a;
    }

    @Override // com.netease.nimlib.biz.g.e
    public void a() {
    }

    @Override // com.netease.nimlib.biz.g.e
    public boolean a(com.netease.nimlib.biz.g.d dVar) {
        if (dVar instanceof o) {
            return d(((o) dVar).h()).a(dVar);
        }
        return false;
    }

    @Override // com.netease.nimlib.biz.g.e
    public void b() {
        if (this.f14995a != null) {
            synchronized (this) {
                Iterator<com.netease.nimlib.biz.g.e> it = this.f14995a.values().iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
                this.f14995a.clear();
            }
        }
    }

    @Override // com.netease.nimlib.biz.g.e
    public com.netease.nimlib.biz.d.a c(com.netease.nimlib.biz.e.a aVar) {
        if (this.f14995a == null) {
            return null;
        }
        synchronized (this) {
            Iterator<com.netease.nimlib.biz.g.e> it = this.f14995a.values().iterator();
            while (it.hasNext()) {
                com.netease.nimlib.biz.d.a aVarC = it.next().c(aVar);
                if (aVarC != null) {
                    return aVarC;
                }
            }
            return null;
        }
    }

    @Override // com.netease.nimlib.biz.g.e, com.netease.nimlib.biz.c.h
    public boolean a(com.netease.nimlib.biz.e.a aVar) {
        if (this.f14995a == null) {
            return false;
        }
        synchronized (this) {
            Iterator<com.netease.nimlib.biz.g.e> it = this.f14995a.values().iterator();
            while (it.hasNext()) {
                if (it.next().a(aVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.netease.nimlib.biz.g.e, com.netease.nimlib.biz.c.h
    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        if (this.f14995a == null) {
            return false;
        }
        synchronized (this) {
            Iterator<com.netease.nimlib.biz.g.e> it = this.f14995a.values().iterator();
            while (it.hasNext()) {
                if (it.next().b(aVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void c(String str) {
        if (this.f14995a != null) {
            synchronized (this) {
                if (this.f14995a.containsKey(str)) {
                    this.f14995a.get(str).b();
                    this.f14995a.remove(str);
                }
            }
        }
    }

    public void a(String str) {
        d(str).c();
    }

    public void b(String str) {
        d(str).d();
    }
}
