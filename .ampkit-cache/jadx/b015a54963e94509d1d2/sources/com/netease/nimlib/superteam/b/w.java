package com.netease.nimlib.superteam.b;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {"20"})
public class w extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Long> f16768c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) {
        com.netease.nimlib.push.packet.b.a aVar = new com.netease.nimlib.push.packet.b.a();
        fVar.a(aVar);
        this.f16768c = aVar.a();
        this.d = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ SuperSyncSessionNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "teamAck = " + this.f16768c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "syncTimetag = " + this.d);
        com.netease.nimlib.log.b.J("************ SuperSyncSessionNotify end ****************");
        return null;
    }

    public long b() {
        return this.d;
    }

    public Map<String, Long> a() {
        return this.f16768c;
    }
}
