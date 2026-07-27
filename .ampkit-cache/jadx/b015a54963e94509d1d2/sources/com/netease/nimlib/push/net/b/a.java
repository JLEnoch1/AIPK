package com.netease.nimlib.push.net.b;

import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.push.net.a.c;
import com.netease.nimlib.push.net.e;
import com.netease.nimlib.push.packet.c.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.net.b.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f15982b;

    public a(e eVar) {
        this.f15982b = eVar;
    }

    private void a(ByteBuffer byteBuffer, int i, int i2, String str) {
        com.netease.nimlib.log.c.b.a.d("PacketDecoder", "on decode exception,sid=" + i + ", cid=" + i2 + ", desc=" + str);
        byteBuffer.clear();
        this.f15797a.i().e();
    }

    @Override // com.netease.nimlib.net.b.b.a
    protected void b(ByteBuffer byteBuffer, List<Object> list) throws Exception {
        String str;
        ByteBuffer byteBufferOrder = byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        if (byteBufferOrder.hasArray()) {
            try {
                str = new String(byteBufferOrder.array(), byteBufferOrder.position(), byteBufferOrder.limit() - byteBufferOrder.position());
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PacketDecoder", "PacketDecoder decode exception, content = " + new String(byteBufferOrder.array()), th);
                str = null;
            }
        } else {
            str = null;
        }
        while (byteBufferOrder.remaining() > 0) {
            try {
                a.C0543a c0543aA = this.f15982b.a(byteBufferOrder);
                if (c0543aA == null) {
                    return;
                }
                c.b().a();
                if (!c0543aA.a()) {
                    com.netease.nimlib.log.c.b.a.f("PacketDecoder", "PacketDecoder check response raw data invalid,content = " + str);
                    com.netease.nimlib.push.packet.a aVar = c0543aA.f14604a;
                    byte bJ = aVar == null ? (byte) 0 : aVar.j();
                    com.netease.nimlib.push.packet.a aVar2 = c0543aA.f14604a;
                    a(byteBufferOrder, bJ, aVar2 == null ? (byte) 0 : aVar2.k(), "packet header invalid");
                    return;
                }
                list.add(c0543aA);
            } catch (g e) {
                com.netease.nimlib.log.c.b.a.f("PacketDecoder", "PacketDecoder unpack exception, content = " + str);
                a(byteBufferOrder, 0, 0, e.getMessage());
                return;
            }
        }
    }

    @Override // com.netease.nimlib.net.b.b.a, com.netease.nimlib.net.b.c.a, com.netease.nimlib.net.b.c.d
    public void k() {
        super.k();
        this.f15982b.b();
    }
}
