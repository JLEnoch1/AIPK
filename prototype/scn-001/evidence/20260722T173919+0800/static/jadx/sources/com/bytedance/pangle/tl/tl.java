package com.bytedance.pangle.tl;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.DigestException;

/* JADX INFO: loaded from: classes2.dex */
class tl implements qv {
    private final ByteBuffer j;

    tl(ByteBuffer byteBuffer) {
        this.j = byteBuffer.slice();
    }

    @Override // com.bytedance.pangle.tl.qv
    public long j() {
        return this.j.capacity();
    }

    @Override // com.bytedance.pangle.tl.qv
    public void j(oq oqVar, long j, int i) throws DigestException, IOException {
        ByteBuffer byteBufferSlice;
        synchronized (this.j) {
            this.j.position(0);
            int i2 = (int) j;
            this.j.limit(i + i2);
            this.j.position(i2);
            byteBufferSlice = this.j.slice();
        }
        oqVar.j(byteBufferSlice);
    }
}
