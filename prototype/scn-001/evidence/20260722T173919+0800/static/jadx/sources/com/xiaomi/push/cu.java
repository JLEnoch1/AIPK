package com.xiaomi.push;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
class cu extends co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    co f19357a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ cs f351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ co f19358b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cu(cs csVar, String str, co coVar) {
        super(str);
        this.f351a = csVar;
        this.f19358b = coVar;
        this.f19357a = coVar;
        ((co) this).f337b = ((co) this).f337b;
        if (coVar != null) {
            this.f = coVar.f;
        }
    }

    @Override // com.xiaomi.push.co
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        co coVar = this.f19357a;
        if (coVar != null) {
            arrayList.addAll(coVar.a(true));
        }
        synchronized (cs.f19354b) {
            co coVar2 = cs.f19354b.get(((co) this).f337b);
            if (coVar2 != null) {
                for (String str : coVar2.a(true)) {
                    if (arrayList.indexOf(str) == -1) {
                        arrayList.add(str);
                    }
                }
                arrayList.remove(((co) this).f337b);
                arrayList.add(((co) this).f337b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.co
    public synchronized void a(String str, cn cnVar) {
        co coVar = this.f19357a;
        if (coVar != null) {
            coVar.a(str, cnVar);
        }
    }

    @Override // com.xiaomi.push.co
    public boolean b() {
        return false;
    }
}
