package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.qchat.d.a.cb;
import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import com.netease.nimlib.sdk.qchat.model.QChatChannelMember;
import com.netease.nimlib.sdk.qchat.model.QChatServer;
import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerMemberByPageResult;

/* JADX INFO: loaded from: classes4.dex */
public class cb extends cn {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatChannelMember b(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return com.netease.nimlib.qchat.model.h.a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatServerMember c(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return com.netease.nimlib.qchat.model.y.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatServer d(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return com.netease.nimlib.qchat.model.x.a(cVar);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.qchat.d.c.cv) {
            a((com.netease.nimlib.qchat.d.c.cv) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.qchat.d.c.cu) {
            a((com.netease.nimlib.qchat.d.c.cu) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.qchat.d.c.cr) {
            a((com.netease.nimlib.qchat.d.c.cr) aVar);
        } else if (aVar instanceof com.netease.nimlib.qchat.d.c.cs) {
            a((com.netease.nimlib.qchat.d.c.cs) aVar);
        } else {
            a(aVar, null);
        }
    }

    private void a(com.netease.nimlib.qchat.d.c.cv cvVar) {
        a(cvVar, new QChatSearchServerByPageResult(cvVar.b(), cvVar.c(), cvVar.a(), com.netease.nimlib.o.f.b(cvVar.d(), true, new f.b() { // from class: hy4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return cb.d((c) obj);
            }
        })));
    }

    private void a(com.netease.nimlib.qchat.d.c.cu cuVar) {
        a(cuVar, new QChatSearchServerMemberByPageResult(com.netease.nimlib.o.f.b(cuVar.a(), true, new f.b() { // from class: iy4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return cb.c((c) obj);
            }
        })));
    }

    private void a(com.netease.nimlib.qchat.d.c.cr crVar) {
        a(crVar, new QChatSearchChannelMembersResult(com.netease.nimlib.o.f.b(crVar.a(), true, new f.b() { // from class: jy4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return cb.b((c) obj);
            }
        })));
    }

    private void a(com.netease.nimlib.qchat.d.c.cs csVar) {
        a(csVar, new QChatSearchChannelByPageResult(csVar.b(), csVar.c(), csVar.a(), com.netease.nimlib.o.f.b(csVar.d(), true, new f.b() { // from class: gy4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return cb.a((c) obj);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatChannel a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return com.netease.nimlib.qchat.model.g.a(cVar);
    }
}
