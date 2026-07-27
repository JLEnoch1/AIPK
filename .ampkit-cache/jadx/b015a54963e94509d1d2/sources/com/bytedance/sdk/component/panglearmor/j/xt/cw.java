package com.bytedance.sdk.component.panglearmor.j.xt;

import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cw {
    public static xt j(RandomAccessFile randomAccessFile, long j, long j2) {
        return j(randomAccessFile.getChannel(), j, j2);
    }

    public static xt j(FileChannel fileChannel, long j, long j2) {
        fileChannel.getClass();
        return new r(fileChannel, j, j2);
    }
}
