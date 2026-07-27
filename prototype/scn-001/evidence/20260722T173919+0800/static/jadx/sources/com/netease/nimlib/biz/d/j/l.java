package com.netease.nimlib.biz.d.j;

import android.util.Pair;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Pair<SessionTypeEnum, String>> f14504b;

    /* JADX INFO: renamed from: com.netease.nimlib.biz.d.j.l$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14505a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f14505a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14505a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14505a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(List<Pair<SessionTypeEnum, String>> list) {
        this.f14504b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        int i;
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        if (com.netease.nimlib.o.f.c((Collection) this.f14504b)) {
            return bVar;
        }
        bVar.b(this.f14504b.size());
        for (Pair<SessionTypeEnum, String> pair : this.f14504b) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            SessionTypeEnum sessionTypeEnum = (SessionTypeEnum) pair.first;
            if (sessionTypeEnum != null) {
                int i2 = AnonymousClass1.f14505a[sessionTypeEnum.ordinal()];
                if (i2 == 1) {
                    i = 1;
                } else if (i2 != 2) {
                    i = 3;
                    if (i2 != 3) {
                    }
                } else {
                    i = 2;
                }
                cVar.a(1, i);
                cVar.a(2, (String) pair.second);
                bVar.a(cVar);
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
        return (byte) 28;
    }
}
