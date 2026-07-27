package com.netease.nimlib.biz.d.j;

import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.v2.i.a.a f14494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14495c;
    private String d;

    /* JADX INFO: renamed from: com.netease.nimlib.biz.d.j.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14496a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f14496a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14496a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public f(com.netease.nimlib.v2.i.a.a aVar, String str, String str2) {
        this.f14494b = aVar;
        this.f14495c = str;
        this.d = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        int i;
        String sessionId = this.f14494b.getSessionId();
        int i2 = AnonymousClass1.f14496a[this.f14494b.getConversationTypeV1().ordinal()];
        if (i2 != 1) {
            i = i2 != 2 ? -1 : 2;
        } else {
            if (this.f14494b.getDirect() == MsgDirectionEnum.In) {
                sessionId = this.d;
            }
            i = 1;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, i);
        cVar.a(2, this.f14494b.getSenderId());
        cVar.a(3, sessionId);
        cVar.a(4, this.f14494b.getServerIdV1());
        cVar.a(5, this.f14494b.getMessageClientId());
        cVar.a(6, this.f14494b.getCreateTime());
        cVar.a(7, System.currentTimeMillis());
        cVar.a(8, this.f14495c);
        return new com.netease.nimlib.push.packet.c.b().a(cVar);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 23;
    }
}
