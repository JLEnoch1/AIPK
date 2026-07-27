package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.taobao.accs.data.Message;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes3.dex */
final class t2 {
    static /* bridge */ /* synthetic */ void a(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws zzer {
        if (e(b3) || (((b2 << 28) + (b3 + 112)) >> 30) != 0 || e(b4) || e(b5)) {
            throw new zzer("Protocol message had invalid UTF-8.");
        }
        int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
        cArr[i] = (char) ((i2 >>> 10) + 55232);
        cArr[i + 1] = (char) ((i2 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[PHI: r2
      0x0018: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0012, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* bridge */ /* synthetic */ void b(byte b2, byte b3, byte b4, char[] cArr, int i) throws zzer {
        if (!e(b3)) {
            if (b2 != -32) {
                if (b2 != -19) {
                    if (!e(b4)) {
                        cArr[i] = (char) (((b2 & ei.m) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                } else if (b3 < -96) {
                    b2 = -19;
                    if (!e(b4)) {
                    }
                }
            } else if (b3 >= -96) {
                b2 = -32;
                if (b2 != -19) {
                }
            }
        }
        throw new zzer("Protocol message had invalid UTF-8.");
    }

    static /* bridge */ /* synthetic */ void c(byte b2, byte b3, char[] cArr, int i) throws zzer {
        if (b2 < -62 || e(b3)) {
            throw new zzer("Protocol message had invalid UTF-8.");
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    static /* bridge */ /* synthetic */ boolean d(byte b2) {
        return b2 >= 0;
    }

    private static boolean e(byte b2) {
        return b2 > -65;
    }
}
