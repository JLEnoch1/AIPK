package com.netease.nimlib.chatroom.c;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomSpatialLocation;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class w extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14929b;

    public w(ChatRoomSpatialLocation chatRoomSpatialLocation) {
        this.f14929b = a(chatRoomSpatialLocation);
    }

    private com.netease.nimlib.push.packet.b.c a(ChatRoomSpatialLocation chatRoomSpatialLocation) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (com.netease.nimlib.c.f().enableChatRoomLocation) {
            Double x = chatRoomSpatialLocation.getX();
            if (x != null) {
                cVar.a(1, x.doubleValue());
            }
            Double y = chatRoomSpatialLocation.getY();
            if (y != null) {
                cVar.a(2, y.doubleValue());
            }
            Double z = chatRoomSpatialLocation.getZ();
            if (z != null) {
                cVar.a(3, z.doubleValue());
            }
            Double distance = chatRoomSpatialLocation.getDistance();
            if (distance != null) {
                cVar.a(4, distance.doubleValue());
            }
        }
        return cVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.k;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.ENTER_FRAME_PREFIX;
    }

    public w(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14929b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14929b);
        com.netease.nimlib.log.b.J("************ UpdateLocationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14929b);
        com.netease.nimlib.log.b.J("************ UpdateLocationRequest end ****************");
        return bVar;
    }
}
