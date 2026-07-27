package com.netease.nimlib.chatroom.c;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class k extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14915c;
    private boolean d;
    private int[] e;

    public k(long j, int i) {
        this(j, i, false);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14914b);
        bVar.a(this.f14915c);
        bVar.a(this.d);
        int[] iArr = this.e;
        if (iArr != null && iArr.length > 0) {
            bVar.b(iArr.length);
            int length = this.e.length;
            for (int i = 0; i < length; i++) {
                bVar.a(r1[i]);
            }
        }
        com.netease.nimlib.log.b.J("************ GetRoomHistoryRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "startTime = " + this.f14914b);
        com.netease.nimlib.log.b.a(b(), c(), "limit = " + this.f14915c);
        com.netease.nimlib.log.b.a(b(), c(), "reverse = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "msgTypes = " + Arrays.toString(this.e));
        com.netease.nimlib.log.b.J("************ GetRoomHistoryRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 9;
    }

    public k(long j, int i, boolean z) {
        this(j, i, z, null);
    }

    public k(long j, int i, boolean z, int[] iArr) {
        this.f14914b = j;
        this.f14915c = i;
        this.d = z;
        this.e = iArr;
    }
}
