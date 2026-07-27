package com.xiaomi.push.service;

import com.xiaomi.push.du;
import com.xiaomi.push.fm;
import com.xiaomi.push.fp;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class bw extends fm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19800a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bw(XMPushService xMPushService, Map map, int i, String str, fp fpVar) {
        super(map, i, str, fpVar);
        this.f19800a = xMPushService;
    }

    @Override // com.xiaomi.push.fm
    /* JADX INFO: renamed from: a */
    public byte[] mo465a() {
        try {
            du.b bVar = new du.b();
            bVar.a(bi.a().m753a());
            return bVar.m410a();
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
