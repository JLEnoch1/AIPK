package com.netease.nimlib.mixpush.e;

import android.content.Intent;
import com.netease.nimlib.biz.d.m.f;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.i.k;
import com.netease.nimlib.mixpush.e;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.mixpush.MixPushService;
import com.netease.nimlib.sdk.settings.model.NoDisturbConfig;

/* JADX INFO: loaded from: classes4.dex */
public class a extends k implements MixPushService {
    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public InvocationFuture<Void> enable(boolean z) {
        e.a(z, b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public NoDisturbConfig getPushNoDisturbConfig() {
        return l.D();
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public boolean isEnable() {
        return l.n();
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public boolean isFCMIntent(Intent intent) {
        return intent != null && intent.hasExtra("nim") && intent.hasExtra("payload");
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public boolean isPushNoDisturbConfigExist() {
        com.netease.nimlib.biz.e eVarD = l.D();
        return eVarD != null && eVarD.a();
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public boolean isPushShowNoDetail() {
        return l.D().f();
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public String parseFCMPayload(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        return intent.getExtras().getString("payload");
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public InvocationFuture<Void> registerPush(boolean z) {
        int iA = e.a(z);
        if (iA == 0) {
            b().a(2).o();
            return null;
        }
        e.a(true, b(), iA);
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public InvocationFuture<Void> setPushNoDisturbConfig(boolean z, String str, String str2) {
        if (!com.netease.nimlib.l.d()) {
            com.netease.nimlib.log.c.b.a.N("set noDisturbConfig failed, reason: SDK offline");
            b().a(1).o();
            return null;
        }
        com.netease.nimlib.biz.e eVarD = l.D();
        eVarD.setOpen(z);
        eVarD.setStartTime(str);
        eVarD.setStopTime(str2);
        f fVar = new f(eVarD);
        fVar.a(b());
        i.a().a(fVar);
        return null;
    }

    @Override // com.netease.nimlib.sdk.mixpush.MixPushService
    public InvocationFuture<Void> setPushShowNoDetail(boolean z) {
        com.netease.nimlib.biz.e eVarD = l.D();
        eVarD.b(z);
        f fVar = new f(eVarD);
        fVar.a(b());
        i.a().a(fVar);
        return null;
    }
}
