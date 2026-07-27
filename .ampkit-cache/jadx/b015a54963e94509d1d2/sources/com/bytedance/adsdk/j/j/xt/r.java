package com.bytedance.adsdk.j.j.xt;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class r implements ae {
    protected ByteBuffer j;

    public r() {
        cw(BmLocated.HALF_RIGHT_BOTTOM);
    }

    public void cw(int i) {
        ByteBuffer byteBuffer = this.j;
        if (byteBuffer == null || i > byteBuffer.capacity()) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            this.j = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.j.clear();
    }

    public void j(byte b2) {
        this.j.put(b2);
    }

    public void r(int i) {
        this.j.position(i + j());
    }

    public byte[] xt() {
        return this.j.array();
    }

    public void j(byte[] bArr) {
        this.j.put(bArr);
    }

    public int j() {
        return this.j.position();
    }
}
