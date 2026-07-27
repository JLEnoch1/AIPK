package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.ea;
import com.xiaomi.push.hk;
import com.xiaomi.push.service.aq;

/* JADX INFO: loaded from: classes5.dex */
final class q extends aq.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19252a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(int i, String str, Context context) {
        super(i, str);
        this.f19252a = context;
    }

    @Override // com.xiaomi.push.service.aq.a
    protected void onCallback() {
        ea.a(this.f19252a).a(com.xiaomi.push.service.aq.a(this.f19252a).a(hk.AwakeInfoUploadWaySwitch.a(), 0));
    }
}
