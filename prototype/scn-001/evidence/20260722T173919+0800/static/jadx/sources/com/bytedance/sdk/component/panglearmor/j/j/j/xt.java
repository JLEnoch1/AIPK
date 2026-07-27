package com.bytedance.sdk.component.panglearmor.j.j.j;

import android.util.Pair;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class xt {

    public static class j {
        private final long j;
        private final com.bytedance.sdk.component.panglearmor.j.xt.xt xt;

        public j(long j, com.bytedance.sdk.component.panglearmor.j.xt.xt xtVar) {
            this.j = j;
            this.xt = xtVar;
        }

        public long j() {
            return this.j;
        }

        public com.bytedance.sdk.component.panglearmor.j.xt.xt xt() {
            return this.xt;
        }
    }

    public static com.bytedance.sdk.component.panglearmor.j.j.cw.xt j(com.bytedance.sdk.component.panglearmor.j.xt.xt xtVar) throws com.bytedance.sdk.component.panglearmor.j.j.cw.j, IOException {
        Pair<ByteBuffer, Long> pairJ = com.bytedance.sdk.component.panglearmor.j.j.xt.xt.j.j(xtVar);
        if (pairJ == null) {
            throw new com.bytedance.sdk.component.panglearmor.j.j.cw.j("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairJ.first;
        long jLongValue = ((Long) pairJ.second).longValue();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        long j2 = com.bytedance.sdk.component.panglearmor.j.j.xt.xt.j.j(byteBuffer);
        if (j2 > jLongValue) {
            throw new com.bytedance.sdk.component.panglearmor.j.j.cw.j("ZIP Central Directory start offset out of range: " + j2 + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        long jXt = com.bytedance.sdk.component.panglearmor.j.j.xt.xt.j.xt(byteBuffer);
        long j3 = j2 + jXt;
        if (j3 <= jLongValue) {
            return new com.bytedance.sdk.component.panglearmor.j.j.cw.xt(j2, jXt, com.bytedance.sdk.component.panglearmor.j.j.xt.xt.j.cw(byteBuffer), jLongValue, byteBuffer);
        }
        throw new com.bytedance.sdk.component.panglearmor.j.j.cw.j("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j3 + ", EoCD start: " + jLongValue);
    }

    public static j j(com.bytedance.sdk.component.panglearmor.j.xt.xt xtVar, com.bytedance.sdk.component.panglearmor.j.j.cw.xt xtVar2) throws Exception {
        long j2 = xtVar2.j();
        long jXt = xtVar2.xt() + j2;
        long jR = xtVar2.r();
        if (jXt != jR) {
            throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + jXt + ", EoCD start: " + jR);
        }
        if (j2 >= 32) {
            ByteBuffer byteBufferJ = xtVar.j(j2 - 24, 24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferJ.order(byteOrder);
            if (byteBufferJ.getLong(8) == 2334950737559900225L && byteBufferJ.getLong(16) == 3617552046287187010L) {
                long j3 = byteBufferJ.getLong(0);
                if (j3 < byteBufferJ.capacity() || j3 > 2147483639) {
                    throw new Exception("APK Signing Block size out of range: ".concat(String.valueOf(j3)));
                }
                long j4 = (int) (8 + j3);
                long j5 = j2 - j4;
                if (j5 >= 0) {
                    ByteBuffer byteBufferJ2 = xtVar.j(j5, 8);
                    byteBufferJ2.order(byteOrder);
                    long j6 = byteBufferJ2.getLong(0);
                    if (j6 == j3) {
                        return new j(j5, xtVar.j(j5, j4));
                    }
                    throw new Exception("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j3);
                }
                throw new Exception("APK Signing Block offset out of range: ".concat(String.valueOf(j5)));
            }
            throw new Exception("No APK Signing Block before ZIP Central Directory");
        }
        throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j2)));
    }
}
