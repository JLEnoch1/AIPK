package com.netease.nimlib.biz.e.b;

import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {12, 35}, b = {"5", GlobalSetting.NATIVE_UNIFIED_AD})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14615c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14615c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f14615c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.d = fVar.h();
        return null;
    }

    public long b() {
        return this.d;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14615c;
    }
}
