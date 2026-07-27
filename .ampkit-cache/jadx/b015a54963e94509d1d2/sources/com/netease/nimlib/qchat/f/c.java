package com.netease.nimlib.qchat.f;

import com.netease.nimlib.biz.g.d;
import com.netease.nimlib.biz.g.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, e> f16513a;

    private Map<String, e> i() {
        if (this.f16513a == null) {
            synchronized (this) {
                if (this.f16513a == null) {
                    this.f16513a = new HashMap(1);
                }
            }
        }
        return this.f16513a;
    }

    @Override // com.netease.nimlib.biz.g.e
    public void a() {
    }

    @Override // com.netease.nimlib.biz.g.e
    public boolean a(d dVar) {
        e eVarA;
        return (dVar instanceof b) && (eVarA = a(((b) dVar).h())) != null && eVarA.a(dVar);
    }

    @Override // com.netease.nimlib.biz.g.e
    public void b() {
        if (this.f16513a != null) {
            synchronized (this) {
                Iterator<e> it = this.f16513a.values().iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
                this.f16513a.clear();
            }
        }
    }

    @Override // com.netease.nimlib.biz.g.e
    public com.netease.nimlib.biz.d.a c(com.netease.nimlib.biz.e.a aVar) {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return null;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            com.netease.nimlib.biz.d.a aVarC = it.next().c(aVar);
            if (aVarC != null) {
                return aVarC;
            }
        }
        return null;
    }

    public synchronized void f() {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    public synchronized void g() {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public synchronized void h() {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f16513a.clear();
    }

    @Override // com.netease.nimlib.biz.g.e, com.netease.nimlib.biz.c.h
    public boolean a(com.netease.nimlib.biz.e.a aVar) {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return false;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().a(aVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.netease.nimlib.biz.g.e, com.netease.nimlib.biz.c.h
    public boolean b(com.netease.nimlib.biz.e.a aVar) {
        Map<String, e> map = this.f16513a;
        if (map == null) {
            return false;
        }
        Iterator<e> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next().b(aVar)) {
                return true;
            }
        }
        return false;
    }

    private e a(String str) {
        e eVar = i().get(str);
        if (eVar == null && this.f16513a != null) {
            synchronized (this) {
                eVar = this.f16513a.get(str);
                if (eVar == null) {
                    eVar = new e();
                    eVar.a();
                    this.f16513a.put(str, eVar);
                }
            }
        }
        return eVar;
    }
}
