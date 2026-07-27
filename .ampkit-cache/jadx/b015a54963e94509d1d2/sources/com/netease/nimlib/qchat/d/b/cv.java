package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cv extends cr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f16328b;

    public cv(QChatSubscribeOperateType qChatSubscribeOperateType, List<Long> list) {
        super(7, qChatSubscribeOperateType);
        this.f16328b = list;
    }

    @Override // com.netease.nimlib.qchat.d.b.cr, com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatSubscribeServerAsVisitorRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatSubscribeServerAsVisitorRequest end ****************");
        return bVarA;
    }

    public List<Long> e() {
        return this.f16328b;
    }

    @Override // com.netease.nimlib.qchat.d.b.cr
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        ArrayList arrayList = new ArrayList();
        List<Long> list = this.f16328b;
        if (list != null && list.size() > 0) {
            for (Long l : this.f16328b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                if (l != null) {
                    cVar.a(1, l.longValue());
                }
                arrayList.add(cVar);
            }
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.a(b(), c(), "serverIds", arrayList);
        return bVar;
    }
}
