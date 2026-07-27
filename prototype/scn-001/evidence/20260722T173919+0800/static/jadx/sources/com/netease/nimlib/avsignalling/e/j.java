package com.netease.nimlib.avsignalling.e;

import android.text.TextUtils;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14284b;

    public j(String str, String str2, long j, boolean z, String str3, Long l, String str4) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14284b = cVar;
        cVar.a(3, str);
        this.f14284b.a(20, str2);
        this.f14284b.a(21, z ? 1 : 0);
        if (j > 0) {
            this.f14284b.a(23, j);
        }
        if (!TextUtils.isEmpty(str3)) {
            this.f14284b.a(25, str3);
        }
        if (l != null) {
            this.f14284b.a(26, l.longValue());
        }
        if (str4 != null) {
            this.f14284b.a(28, str4);
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.log.b.J("************ JoinChannelRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14284b);
        com.netease.nimlib.log.b.J("************ JoinChannelRequest end ****************");
        return bVar.a(this.f14284b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }
}
