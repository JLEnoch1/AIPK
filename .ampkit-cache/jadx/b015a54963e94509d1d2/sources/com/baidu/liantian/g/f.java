package com.baidu.liantian.g;

import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static long a(String str) {
        CRC32 crc32 = new CRC32();
        crc32.update(str.getBytes());
        return crc32.getValue();
    }
}
