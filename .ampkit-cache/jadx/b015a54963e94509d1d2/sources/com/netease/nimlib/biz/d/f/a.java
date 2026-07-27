package com.netease.nimlib.biz.d.f;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.push.packet.c.b;
import com.netease.nimlib.sdk.passthrough.model.PassthroughProxyData;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PassthroughProxyData f14472b;

    public a(PassthroughProxyData passthroughProxyData) {
        this.f14472b = passthroughProxyData;
    }

    @Override // com.netease.nimlib.biz.d.a
    public b a() {
        b bVar = new b();
        c cVar = new c();
        if (!TextUtils.isEmpty(this.f14472b.getZone())) {
            cVar.a(1, this.f14472b.getZone());
        }
        if (!TextUtils.isEmpty(this.f14472b.getPath())) {
            cVar.a(2, this.f14472b.getPath());
        }
        cVar.a(3, this.f14472b.getMethod());
        if (!TextUtils.isEmpty(this.f14472b.getHeader())) {
            cVar.a(4, this.f14472b.getHeader());
        }
        if (!TextUtils.isEmpty(this.f14472b.getBody())) {
            cVar.a(5, this.f14472b.getBody());
        }
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 22;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }
}
