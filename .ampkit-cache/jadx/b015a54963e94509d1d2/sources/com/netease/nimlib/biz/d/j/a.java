package com.netease.nimlib.biz.d.j;

import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14484b;

    public a(List<Pair<String, SessionTypeEnum>> list) {
        this.f14484b = com.netease.nimlib.o.f.c(list, new f.b() { // from class: ul4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f26839a.a((Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.netease.nimlib.push.packet.b.c a(Pair pair) {
        return a(pair, v.a((String) pair.first, (SessionTypeEnum) pair.second));
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 25;
    }

    public List<com.netease.nimlib.push.packet.b.c> d() {
        return this.f14484b;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        if (com.netease.nimlib.o.f.c((Collection) this.f14484b)) {
            return bVar;
        }
        bVar.b(this.f14484b.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it = this.f14484b.iterator();
        while (it.hasNext()) {
            bVar.a(it.next());
        }
        return bVar;
    }

    private com.netease.nimlib.push.packet.b.c a(Pair<String, SessionTypeEnum> pair, long j) {
        SessionTypeEnum sessionTypeEnum;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (pair != null) {
            String str = (String) pair.first;
            if (!TextUtils.isEmpty(str) && (sessionTypeEnum = (SessionTypeEnum) pair.second) != null) {
                cVar.a(1, SessionTypeEnum.Team == sessionTypeEnum ? 1 : 0);
                cVar.a(2, str);
                cVar.a(3, j);
            }
        }
        return cVar;
    }
}
