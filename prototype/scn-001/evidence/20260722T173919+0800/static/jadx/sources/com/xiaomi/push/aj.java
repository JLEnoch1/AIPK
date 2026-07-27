package com.xiaomi.push;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class aj extends ai.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19269a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f253a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f254a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aj(ai aiVar, ai.a aVar, boolean z, String str) {
        super(aVar);
        this.f19269a = aiVar;
        this.f254a = z;
        this.f253a = str;
    }

    @Override // com.xiaomi.push.ai.b
    void a() {
        super.a();
    }

    @Override // com.xiaomi.push.ai.b
    void b() {
        if (this.f254a) {
            return;
        }
        this.f19269a.f249a.edit().putLong(this.f253a, System.currentTimeMillis()).commit();
    }
}
