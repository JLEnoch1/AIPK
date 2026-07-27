package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hk;
import com.xiaomi.push.service.aq;

/* JADX INFO: loaded from: classes5.dex */
class g extends aq.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f19241a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(f fVar, int i, String str) {
        super(i, str);
        this.f19241a = fVar;
    }

    @Override // com.xiaomi.push.service.aq.a
    protected void onCallback() {
        boolean zA = com.xiaomi.push.service.aq.a(this.f19241a.f232a).a(hk.AggregatePushSwitch.a(), true);
        if (this.f19241a.f235a != zA) {
            this.f19241a.f235a = zA;
            i.b(this.f19241a.f232a);
        }
    }
}
