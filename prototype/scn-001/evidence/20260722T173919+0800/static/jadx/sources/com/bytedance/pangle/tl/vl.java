package com.bytedance.pangle.tl;

import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
class vl implements qv {
    private static final long j = Os.sysconf(OsConstants._SC_PAGESIZE);
    private final long cw;
    private final long r;
    private final FileDescriptor xt;

    vl(FileDescriptor fileDescriptor, long j2, long j3) {
        this.xt = fileDescriptor;
        this.cw = j2;
        this.r = j3;
    }

    @Override // com.bytedance.pangle.tl.qv
    public long j() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.pangle.tl.qv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(com.bytedance.pangle.tl.oq r19, long r20, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.tl.vl.j(com.bytedance.pangle.tl.oq, long, int):void");
    }
}
