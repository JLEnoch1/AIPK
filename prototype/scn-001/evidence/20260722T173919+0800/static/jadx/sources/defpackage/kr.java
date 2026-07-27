package defpackage;

import okio.ByteString;
import okio.SegmentedByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f23698a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0066, code lost:
    
        return -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(byte[] r19, int r20) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr.c(byte[], int):int");
    }

    public static final ByteString d(ByteString byteString, String str) {
        pn1.f(byteString, "$this$commonDigest");
        pn1.f(str, "algorithm");
        vc1 vc1VarA = xc1.a(str);
        vc1VarA.update(byteString.getData$okio(), 0, byteString.size());
        return new ByteString(vc1VarA.a());
    }

    public static final ByteString e(SegmentedByteString segmentedByteString, String str) {
        pn1.f(segmentedByteString, "$this$commonSegmentDigest");
        pn1.f(str, "algorithm");
        vc1 vc1VarA = xc1.a(str);
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = segmentedByteString.getDirectory$okio()[length + i];
            int i4 = segmentedByteString.getDirectory$okio()[i];
            vc1VarA.update(segmentedByteString.getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new ByteString(vc1VarA.a());
    }

    public static final void f(ByteString byteString, xp xpVar, int i, int i2) {
        pn1.f(byteString, "$this$commonWrite");
        pn1.f(xpVar, "buffer");
        xpVar.write(byteString.getData$okio(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        char c3 = 'a';
        if ('a' > c2 || 'f' < c2) {
            c3 = 'A';
            if ('A' > c2 || 'F' < c2) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c2);
            }
        }
        return (c2 - c3) + 10;
    }

    public static final char[] h() {
        return f23698a;
    }
}
