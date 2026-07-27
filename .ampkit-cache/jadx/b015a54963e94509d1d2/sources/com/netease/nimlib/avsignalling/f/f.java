package com.netease.nimlib.avsignalling.f;

import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import com.netease.nimlib.sdk.avsignalling.model.ChannelFullInfo;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.m}, b = {"14#2"})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<SyncChannelListEvent> f14294c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (!n()) {
            return null;
        }
        int iG = fVar.g();
        this.f14294c = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            this.f14294c.add(new SyncChannelListEvent(new ChannelFullInfo(com.netease.nimlib.avsignalling.b.a.a(cVarA), com.netease.nimlib.avsignalling.b.a.b(cVarA))));
        }
        return null;
    }

    public ArrayList<SyncChannelListEvent> a() {
        return this.f14294c;
    }
}
