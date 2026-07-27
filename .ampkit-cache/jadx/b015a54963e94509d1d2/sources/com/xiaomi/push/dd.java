package com.xiaomi.push;

import com.xiaomi.push.al;
import com.xiaomi.push.db;

/* JADX INFO: loaded from: classes5.dex */
class dd extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    al.b f19373a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ db f373a;

    dd(db dbVar) {
        this.f373a = dbVar;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        db.b bVar = (db.b) this.f373a.f361a.peek();
        if (bVar == null || !bVar.a()) {
            return;
        }
        if (this.f373a.f361a.remove(bVar)) {
            this.f19373a = bVar;
        }
        al.b bVar2 = this.f19373a;
        if (bVar2 != null) {
            bVar2.b();
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo322c() {
        al.b bVar = this.f19373a;
        if (bVar != null) {
            bVar.mo322c();
        }
    }
}
