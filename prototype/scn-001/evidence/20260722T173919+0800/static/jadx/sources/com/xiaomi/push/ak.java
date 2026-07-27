package com.xiaomi.push;

import com.xiaomi.push.ai;

/* JADX INFO: loaded from: classes5.dex */
class ak extends ai.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19270a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ak(ai aiVar, ai.a aVar) {
        super(aVar);
        this.f19270a = aiVar;
    }

    @Override // com.xiaomi.push.ai.b
    void b() {
        synchronized (this.f19270a.f250a) {
            this.f19270a.f251a.remove(super.f19268a.mo263a());
        }
    }
}
