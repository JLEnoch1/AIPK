package com.netease.nimlib.v2.i;

import com.netease.nimlib.biz.d.k.p;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile e f17349a;

    private e() {
    }

    public static e a() {
        if (f17349a == null) {
            synchronized (e.class) {
                if (f17349a == null) {
                    f17349a = new e();
                }
            }
        }
        return f17349a;
    }

    public void b(l lVar, V2NIMMessage v2NIMMessage, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, true)) {
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            p pVar = new p(dVar.getConversationTypeV1(), dVar.getSenderId(), com.netease.nimlib.session.g.a(dVar, com.netease.nimlib.e.b()), dVar.getCreateTime(), dVar.getServerIdV1(), dVar.getMessageClientId(), str);
            pVar.a(lVar);
            pVar.b(true);
            com.netease.nimlib.biz.i.a().a(pVar);
        }
    }

    public void a(l lVar, V2NIMMessage v2NIMMessage, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, true)) {
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            com.netease.nimlib.biz.d.k.b bVar = new com.netease.nimlib.biz.d.k.b(dVar.getConversationTypeV1(), dVar.getSenderId(), com.netease.nimlib.session.g.a(dVar, com.netease.nimlib.e.b()), dVar.getCreateTime(), dVar.getServerIdV1(), dVar.getMessageClientId(), str);
            bVar.a(lVar);
            bVar.b(true);
            com.netease.nimlib.biz.i.a().a(bVar);
        }
    }

    public void a(l lVar, V2NIMMessageRefer v2NIMMessageRefer, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessageRefer, true, false)) {
            com.netease.nimlib.v2.i.b.j jVar = (com.netease.nimlib.v2.i.b.j) v2NIMMessageRefer;
            com.netease.nimlib.biz.d.k.l lVar2 = new com.netease.nimlib.biz.d.k.l(jVar.getConversationTypeV1(), jVar.getSenderId(), jVar.getReceiverId(), jVar.getCreateTime(), jVar.g(), jVar.getMessageClientId(), str);
            lVar2.a(lVar);
            lVar2.b(true);
            com.netease.nimlib.biz.i.a().a(lVar2);
        }
    }

    public void a(l lVar, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, str)) {
            com.netease.nimlib.biz.d.k.f fVar = new com.netease.nimlib.biz.d.k.f(V2NIMConversationIdUtil.conversationTargetId(str), com.netease.nimlib.v2.i.a.b.a(V2NIMConversationIdUtil.conversationType(str)), 0L);
            fVar.a(lVar);
            fVar.b(true);
            com.netease.nimlib.biz.i.a().a(fVar);
        }
    }
}
