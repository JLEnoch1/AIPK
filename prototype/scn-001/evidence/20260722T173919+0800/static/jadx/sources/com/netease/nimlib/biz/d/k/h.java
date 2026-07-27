package com.netease.nimlib.biz.d.k;

import com.netease.nimlib.sdk.msg.model.MessageKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.netease.nimlib.v2.i.b.d> f14530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<MessageKey> f14531c;
    private final boolean d;

    public h(List<MessageKey> list, boolean z) {
        this(new ArrayList(), list, z);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14531c.size());
        for (MessageKey messageKey : this.f14531c) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(0, messageKey.getSessionType().getValue());
            cVar.a(2, messageKey.getFromAccount());
            cVar.a(1, messageKey.getToAccount());
            cVar.a(7, messageKey.getTime());
            cVar.a(12, messageKey.getServerId());
            cVar.a(11, messageKey.getUuid());
            bVar.a(cVar);
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 2;
    }

    public boolean d() {
        return this.d;
    }

    public List<com.netease.nimlib.v2.i.b.d> e() {
        return this.f14530b;
    }

    public h(List<com.netease.nimlib.v2.i.b.d> list, List<MessageKey> list2, boolean z) {
        this.f14530b = list;
        this.f14531c = list2 == null ? Collections.emptyList() : list2;
        this.d = z;
    }
}
