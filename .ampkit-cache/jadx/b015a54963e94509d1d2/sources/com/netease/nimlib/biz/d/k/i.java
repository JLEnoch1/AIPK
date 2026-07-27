package com.netease.nimlib.biz.d.k;

import com.netease.nimlib.sdk.msg.model.MessageKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.netease.nimlib.push.packet.b.c> f14532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.netease.nimlib.v2.i.a.a> f14533c;

    public i(List<com.netease.nimlib.v2.i.a.a> list) {
        this.f14533c = list;
        if (list == null) {
            this.f14532b = Collections.emptyList();
            return;
        }
        this.f14532b = new ArrayList(list.size());
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            if (aVar.getQuickCommentUpdateTime() <= com.netease.nimlib.biz.l.G()) {
                this.f14532b.add(a(aVar.getMessageKey(), aVar.getQuickCommentUpdateTime()));
            }
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14532b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 7;
    }

    public List<com.netease.nimlib.v2.i.a.a> d() {
        return this.f14533c;
    }

    private com.netease.nimlib.push.packet.b.c a(MessageKey messageKey, long j) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (messageKey.getSessionType() != null) {
            cVar.a(1, messageKey.getSessionType().getValue());
        }
        if (messageKey.getFromAccount() != null) {
            cVar.a(2, messageKey.getFromAccount());
        }
        if (messageKey.getToAccount() != null) {
            cVar.a(3, messageKey.getToAccount());
        }
        cVar.a(4, messageKey.getTime());
        cVar.a(5, messageKey.getServerId());
        if (messageKey.getUuid() != null) {
            cVar.a(6, messageKey.getUuid());
        }
        cVar.a(100, j);
        return cVar;
    }
}
