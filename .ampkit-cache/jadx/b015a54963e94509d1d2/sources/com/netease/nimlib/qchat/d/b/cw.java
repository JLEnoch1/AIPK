package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cw extends cu {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f16329b;

    public cw(QChatSubscribeType qChatSubscribeType, QChatSubscribeOperateType qChatSubscribeOperateType, List<Long> list) {
        super(qChatSubscribeType.getValue(), qChatSubscribeOperateType);
        this.f16329b = list;
    }

    @Override // com.netease.nimlib.qchat.d.b.cu, com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatSubscribeServerRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        List<Long> list = this.f16329b;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(this.f16329b.size());
            for (Long l : this.f16329b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                if (l != null) {
                    cVar.a(1, l.longValue());
                }
                arrayList.add(cVar);
            }
            com.netease.nimlib.push.packet.c.d.a(bVarA, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.a(b(), c(), "serverIds", this.f16329b);
        com.netease.nimlib.log.b.J("************ QChatSubscribeServerRequest end ****************");
        return bVarA;
    }

    public List<Long> d() {
        return this.f16329b;
    }
}
