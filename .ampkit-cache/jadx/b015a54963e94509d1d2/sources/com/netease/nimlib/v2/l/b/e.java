package com.netease.nimlib.v2.l.b;

import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17386b = new com.netease.nimlib.push.packet.b.c();

    public e(Set<V2NIMConversationType> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<V2NIMConversationType> it = set.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getValue());
        }
        this.f17386b.a(1, jSONArray.toString());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17386b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17386b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 24;
    }
}
