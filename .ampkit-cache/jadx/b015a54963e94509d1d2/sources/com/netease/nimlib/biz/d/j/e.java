package com.netease.nimlib.biz.d.j;

import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.netease.nimlib.v2.i.a.a> f14491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14492c;
    private final String d;

    /* JADX INFO: renamed from: com.netease.nimlib.biz.d.j.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14493a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f14493a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14493a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14493a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public e(List<com.netease.nimlib.v2.i.a.a> list, String str, String str2) {
        this.f14491b = list;
        this.f14492c = str;
        this.d = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<com.netease.nimlib.v2.i.a.a> list = this.f14491b;
        if (list != null && !list.isEmpty()) {
            bVar.b(this.f14491b.size());
            Iterator<com.netease.nimlib.v2.i.a.a> it = this.f14491b.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.push.packet.b.c cVarA = a(it.next(), this.d);
                if (cVarA != null) {
                    bVar.a(cVarA);
                }
            }
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 24;
    }

    private com.netease.nimlib.push.packet.b.c a(com.netease.nimlib.v2.i.a.a aVar, String str) {
        int i;
        if (aVar == null) {
            com.netease.nimlib.log.c.b.a.d("DeleteMsgSelfBatchRequest", "msg is null");
            return null;
        }
        String sessionId = aVar.getSessionId();
        int i2 = AnonymousClass1.f14493a[aVar.getConversationTypeV1().ordinal()];
        if (i2 == 1) {
            if (aVar.getDirect() != MsgDirectionEnum.In) {
                str = sessionId;
            }
            sessionId = str;
            i = 1;
        } else {
            if (i2 != 2 && i2 != 3) {
                com.netease.nimlib.log.c.b.a.d("DeleteMsgSelfBatchRequest", "msg type unsupported, type=" + aVar.getConversationTypeV1().name());
                return null;
            }
            i = 2;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, i);
        cVar.a(2, aVar.getSenderId());
        cVar.a(3, sessionId);
        cVar.a(4, aVar.getServerIdV1());
        cVar.a(5, aVar.getMessageClientId());
        cVar.a(6, aVar.getCreateTime());
        cVar.a(7, System.currentTimeMillis());
        cVar.a(8, this.f14492c);
        return cVar;
    }
}
