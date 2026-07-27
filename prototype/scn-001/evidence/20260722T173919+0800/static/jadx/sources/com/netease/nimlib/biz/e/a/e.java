package com.netease.nimlib.biz.e.a;

import com.netease.nimlib.sdk.event.model.EventSubscribeResult;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.l}, b = {GlobalSetting.NATIVE_UNIFIED_AD, GlobalSetting.UNIFIED_BANNER_AD})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<EventSubscribeResult> f14610c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG;
        if (fVar.a() <= 0 || (iG = fVar.g()) <= 0) {
            return null;
        }
        this.f14610c = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            this.f14610c.add(new com.netease.nimlib.f.b(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public ArrayList<EventSubscribeResult> a() {
        return this.f14610c;
    }
}
