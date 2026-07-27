package com.xiaomi.push;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class fg extends fa {
    public fg() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    ByteBuffer mo436a(ByteBuffer byteBuffer) {
        return m439a().length == 0 ? byteBuffer : super.mo436a(byteBuffer);
    }

    @Override // com.xiaomi.push.fa
    public int c() {
        if (m439a().length == 0) {
            return 0;
        }
        return super.c();
    }
}
