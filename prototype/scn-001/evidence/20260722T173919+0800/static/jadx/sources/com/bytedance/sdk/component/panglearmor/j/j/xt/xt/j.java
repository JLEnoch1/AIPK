package com.bytedance.sdk.component.panglearmor.j.j.xt.xt;

import android.util.Pair;
import com.bytedance.sdk.component.panglearmor.j.xt.xt;
import com.netease.nimlib.sdk.ResponseCode;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static int cw(ByteBuffer byteBuffer) {
        r(byteBuffer);
        return j(byteBuffer, byteBuffer.position() + 10);
    }

    public static long j(ByteBuffer byteBuffer) {
        r(byteBuffer);
        return xt(byteBuffer, byteBuffer.position() + 16);
    }

    static void r(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    private static int up(ByteBuffer byteBuffer) {
        r(byteBuffer);
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 <= iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && j(byteBuffer, i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    public static long xt(ByteBuffer byteBuffer) {
        r(byteBuffer);
        return xt(byteBuffer, byteBuffer.position() + 12);
    }

    public static Pair<ByteBuffer, Long> j(xt xtVar) throws IOException {
        if (xtVar.j() < 22) {
            return null;
        }
        Pair<ByteBuffer, Long> pairJ = j(xtVar, 0);
        return pairJ != null ? pairJ : j(xtVar, 65535);
    }

    static long xt(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & KeyboardMap.kValueMask;
    }

    private static Pair<ByteBuffer, Long> j(xt xtVar, int i) throws IOException {
        if (i >= 0 && i <= 65535) {
            long j = xtVar.j();
            if (j < 22) {
                return null;
            }
            int iMin = ((int) Math.min(i, j - 22)) + 22;
            long j2 = j - ((long) iMin);
            ByteBuffer byteBufferJ = xtVar.j(j2, iMin);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferJ.order(byteOrder);
            int iUp = up(byteBufferJ);
            if (iUp == -1) {
                return null;
            }
            byteBufferJ.position(iUp);
            ByteBuffer byteBufferSlice = byteBufferJ.slice();
            byteBufferSlice.order(byteOrder);
            return new Pair<>(byteBufferSlice, Long.valueOf(j2 + ((long) iUp)));
        }
        throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i)));
    }

    public static int j(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & ResponseCode.RES_UNKNOWN;
    }
}
