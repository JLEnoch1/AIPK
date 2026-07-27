package com.netease.nimlib.push.a.c;

import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {2}, b = {GlobalSetting.UNIFIED_BANNER_AD})
public class e extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f15920c;
    private ArrayList<com.netease.nimlib.biz.f> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f15920c = fVar.c();
        int iG = fVar.g();
        this.d = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            this.d.add(com.netease.nimlib.biz.f.a(com.netease.nimlib.push.packet.c.d.a(fVar)));
        }
        return null;
    }

    public ArrayList<com.netease.nimlib.biz.f> b() {
        return this.d;
    }

    public byte a() {
        return this.f15920c;
    }
}
