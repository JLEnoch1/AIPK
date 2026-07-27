package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8769a = new a(0);
    private static final int j = 32;
    private static final int k = 7;
    private static final int l = 256;
    private static final boolean m = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f8771c;
    private int d;
    private final int[] e;
    private final int[] f;
    private final byte[] g;
    private final cv h;
    private final int i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        private final int b(byte[] bArr, int i, int i2, int i3, cv cvVar) {
            boolean unused = cw.m;
            int i4 = i + 1;
            if (i4 == i2) {
                return 1;
            }
            int iA = cvVar.a(i3, bArr, i4, bArr, i);
            int i5 = i4 + 1;
            if (iA >= 0) {
                while (i5 < i2) {
                    if (cvVar.a(i3, bArr, i5, bArr, i5 - 1) < 0) {
                        break;
                    }
                    i5++;
                }
            } else {
                while (i5 < i2) {
                    if (cvVar.a(i3, bArr, i5, bArr, i5 - 1) >= 0) {
                        break;
                    }
                    i5++;
                }
                a(bArr, i, i5, i3);
            }
            return i5 - i;
        }

        public final void a(byte[] bArr, int i, int i2, int i3, cv cvVar) {
            pn1.f(bArr, com.umeng.analytics.pro.bt.at);
            pn1.f(cvVar, com.umeng.analytics.pro.bt.aD);
            a(bArr.length / i3, i, i2);
            int i4 = i2 - i;
            if (i4 < 2) {
                return;
            }
            if (i4 < cw.j) {
                a(bArr, i, i2, i + b(bArr, i, i2, i3, cvVar), i3, cvVar);
                return;
            }
            cw cwVar = new cw(bArr, cvVar, i3, (byte) 0);
            int iA = a(i4);
            int i5 = i4;
            int i6 = i;
            do {
                int iB = b(bArr, i6, i2, i3, cvVar);
                if (iB < iA) {
                    int i7 = i5 <= iA ? i5 : iA;
                    a(bArr, i6, i6 + i7, i6 + iB, i3, cvVar);
                    iB = i7;
                }
                cwVar.a(i6, iB);
                cwVar.c();
                i6 += iB;
                i5 -= iB;
            } while (i5 != 0);
            boolean unused = cw.m;
            cwVar.d();
            if (cw.m) {
                int unused2 = cwVar.d;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5, cv cvVar) {
            int i6;
            int i7;
            boolean unused = cw.m;
            int i8 = i2 + i4;
            if (cvVar.a(i5, bArr, i, bArr2, i8) < 0) {
                int i9 = i4 + 1;
                int i10 = 1;
                int i11 = 0;
                while (i10 < i9 && cvVar.a(i5, bArr, i, bArr2, i8 - i10) < 0) {
                    int i12 = (i10 * 2) + 1;
                    if (i12 <= 0) {
                        i12 = i9;
                    }
                    int i13 = i12;
                    i11 = i10;
                    i10 = i13;
                }
                if (i10 <= i9) {
                    i9 = i10;
                }
                i6 = i4 - i9;
                i7 = i4 - i11;
            } else {
                int i14 = i3 - i4;
                int i15 = 1;
                int i16 = 0;
                while (i15 < i14 && cvVar.a(i5, bArr, i, bArr2, i8 + i15) >= 0) {
                    int i17 = (i15 * 2) + 1;
                    if (i17 <= 0) {
                        i17 = i14;
                    }
                    int i18 = i17;
                    i16 = i15;
                    i15 = i18;
                }
                if (i15 <= i14) {
                    i14 = i15;
                }
                i6 = i16 + i4;
                i7 = i4 + i14;
            }
            if (cw.m) {
            }
            int i19 = i6 + 1;
            while (i19 < i7) {
                int i20 = ((i7 - i19) >>> 1) + i19;
                if (cvVar.a(i5, bArr, i, bArr2, i2 + i20) < 0) {
                    i7 = i20;
                } else {
                    i19 = i20 + 1;
                }
            }
            boolean unused2 = cw.m;
            return i7;
        }

        private final void a(int i, int i2, int i3) {
            if (i2 < 0 || i3 > i) {
                throw new ArrayIndexOutOfBoundsException("start < 0 || end > len. start=" + i2 + ", end=" + i3 + ", len=" + i);
            }
            if (i2 <= i3) {
                return;
            }
            throw new IllegalArgumentException("start > end: " + i2 + " > " + i3);
        }

        private final void a(byte[] bArr, int i, int i2, int i3, int i4, cv cvVar) {
            int i5 = i3;
            boolean unused = cw.m;
            if (i5 == i) {
                i5++;
            }
            byte[] bArr2 = new byte[i4];
            for (int i6 = i5; i6 < i2; i6++) {
                int i7 = i6 * i4;
                for (int i8 = 0; i8 < i4; i8++) {
                    bArr2[i8] = bArr[i7 + i8];
                }
                boolean unused2 = cw.m;
                int i9 = i;
                int i10 = i6;
                while (i9 < i10) {
                    int i11 = (i9 + i10) >>> 1;
                    if (cvVar.a(i4, bArr2, 0, bArr, i11) < 0) {
                        i10 = i11;
                    } else {
                        i9 = i11 + 1;
                    }
                }
                boolean unused3 = cw.m;
                int i12 = i6 - i9;
                if (i12 == 1) {
                    int i13 = i9 * i4;
                    int i14 = (i9 + 1) * i4;
                    for (int i15 = 0; i15 < i4; i15++) {
                        bArr[i14 + i15] = bArr[i13 + i15];
                    }
                } else if (i12 != 2) {
                    System.arraycopy(bArr, i9 * i4, bArr, (i9 + 1) * i4, i12 * i4);
                } else {
                    int i16 = i9 * i4;
                    int i17 = (i9 + 1) * i4;
                    int i18 = (i9 + 2) * i4;
                    for (int i19 = 0; i19 < i4; i19++) {
                        bArr[i18 + i19] = bArr[i17 + i19];
                    }
                    for (int i20 = 0; i20 < i4; i20++) {
                        bArr[i17 + i20] = bArr[i16 + i20];
                    }
                }
                int i21 = i9 * i4;
                for (int i22 = 0; i22 < i4; i22++) {
                    bArr[i21 + i22] = bArr2[i22];
                }
            }
        }

        private final void a(byte[] bArr, int i, int i2, int i3) {
            while (true) {
                i2--;
                if (i >= i2) {
                    return;
                }
                int i4 = i * i3;
                int i5 = i2 * i3;
                for (int i6 = 0; i6 < i3; i6++) {
                    int i7 = i4 + i6;
                    byte b2 = bArr[i7];
                    int i8 = i5 + i6;
                    bArr[i7] = bArr[i8];
                    bArr[i8] = b2;
                }
                i++;
            }
        }

        private final int a(int i) {
            boolean unused = cw.m;
            int i2 = 0;
            while (i >= cw.j) {
                i2 |= i & 1;
                i >>= 1;
            }
            return i + i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int a(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, int i5, cv cvVar) {
            int i6;
            int i7;
            boolean unused = cw.m;
            int i8 = i2 + i4;
            if (cvVar.a(i5, bArr, i, bArr2, i8) > 0) {
                int i9 = i3 - i4;
                int i10 = 1;
                int i11 = 0;
                while (i10 < i9 && cvVar.a(i5, bArr, i, bArr2, i8 + i10) > 0) {
                    int i12 = (i10 * 2) + 1;
                    if (i12 <= 0) {
                        i12 = i9;
                    }
                    int i13 = i12;
                    i11 = i10;
                    i10 = i13;
                }
                if (i10 <= i9) {
                    i9 = i10;
                }
                i7 = i11 + i4;
                i6 = i9 + i4;
            } else {
                int i14 = i4 + 1;
                int i15 = 1;
                int i16 = 0;
                while (i15 < i14 && cvVar.a(i5, bArr, i, bArr2, i8 - i15) <= 0) {
                    int i17 = (i15 * 2) + 1;
                    if (i17 <= 0) {
                        i17 = i14;
                    }
                    int i18 = i17;
                    i16 = i15;
                    i15 = i18;
                }
                if (i15 <= i14) {
                    i14 = i15;
                }
                int i19 = i4 - i14;
                i6 = i4 - i16;
                i7 = i19;
            }
            if (cw.m) {
            }
            int i20 = i7 + 1;
            while (i20 < i6) {
                int i21 = ((i6 - i20) >>> 1) + i20;
                if (cvVar.a(i5, bArr, i, bArr2, i2 + i21) > 0) {
                    i20 = i21 + 1;
                } else {
                    i6 = i21;
                }
            }
            boolean unused2 = cw.m;
            return i6;
        }
    }

    public /* synthetic */ cw(byte[] bArr, cv cvVar, int i, byte b2) {
        this(bArr, cvVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        while (true) {
            int i = this.d;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 > 0) {
                int[] iArr = this.f;
                if (iArr[i2 - 1] < iArr[i2 + 1]) {
                    i2--;
                }
            }
            a(i2);
        }
    }

    private cw(byte[] bArr, cv cvVar, int i) {
        this.g = bArr;
        this.h = cvVar;
        this.i = i;
        this.f8770b = k;
        int length = bArr.length / i;
        int i2 = l;
        this.f8771c = new byte[i * (length < i2 * 2 ? length >>> 1 : i2)];
        int i3 = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.e = new int[i3];
        this.f = new int[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        while (true) {
            int i = this.d;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 >= 1) {
                int[] iArr = this.f;
                if (iArr[i2 - 1] > iArr[i2] + iArr[i2 + 1]) {
                    if (i2 >= 2) {
                        int[] iArr2 = this.f;
                        if (iArr2[i2 - 2] <= iArr2[i2] + iArr2[i2 - 1]) {
                            int[] iArr3 = this.f;
                            if (iArr3[i2 - 1] < iArr3[i2 + 1]) {
                                i2--;
                            }
                        }
                    }
                    int[] iArr4 = this.f;
                    if (iArr4[i2] > iArr4[i2 + 1]) {
                        return;
                    }
                }
            }
            a(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c4, code lost:
    
        r11 = r12;
        r5 = 1;
        r12 = r2;
        r2 = r1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d1, code lost:
    
        r9 = r2;
        r18 = r16;
        r19 = r17;
        r16 = r3;
        r17 = r12;
        r12 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        r1 = com.efs.sdk.memleaksdk.monitor.internal.cw.m;
        r20 = r9;
        r1 = r19 - com.efs.sdk.memleaksdk.monitor.internal.cw.f8769a.b(r14, r18, r13, r22, r19, r19 - 1, r15, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        if (r1 == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        r2 = r12 - r1;
        r3 = r16 - r1;
        r4 = r19 - r1;
        java.lang.System.arraycopy(r13, (r3 + 1) * r15, r13, (r2 + 1) * r15, r1 * r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0108, code lost:
    
        if (r4 != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
    
        r11 = r17;
        r16 = r18;
        r12 = r20;
        r1 = 0;
        r5 = 1;
        r17 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0116, code lost:
    
        r12 = r2;
        r19 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011a, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011c, code lost:
    
        r2 = r12 * r15;
        r4 = r18 * r15;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0121, code lost:
    
        if (r5 >= r15) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0123, code lost:
    
        r13[r2 + r5] = r14[r4 + r5];
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012e, code lost:
    
        r2 = r12 - 1;
        r16 = r18 - 1;
        r12 = r20 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0134, code lost:
    
        if (r12 != r11) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0136, code lost:
    
        r11 = r17;
        r17 = r19;
        r1 = 0;
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013e, code lost:
    
        r20 = r10;
        r1 = 0;
        r12 = r12 - com.efs.sdk.memleaksdk.monitor.internal.cw.f8769a.a(r13, r3, r14, 0, r12, r12 - 1, r15, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0159, code lost:
    
        if (r12 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015b, code lost:
    
        r2 = r2 - r12;
        r16 = r16 - r12;
        r4 = r12 - r12;
        java.lang.System.arraycopy(r14, (r16 + 1) * r15, r13, (r2 + 1) * r15, r12 * r15);
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016e, code lost:
    
        if (r4 > 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0170, code lost:
    
        r12 = r4;
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0176, code lost:
    
        r9 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0178, code lost:
    
        r5 = 1;
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x017b, code lost:
    
        r18 = r16;
        r4 = r2 * r15;
        r6 = r3 * r15;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0182, code lost:
    
        if (r7 >= r15) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0184, code lost:
    
        r13[r4 + r7] = r13[r6 + r7];
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018f, code lost:
    
        r2 = r2 - 1;
        r16 = r3 - 1;
        r19 = r19 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0195, code lost:
    
        if (r19 != 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0197, code lost:
    
        r12 = r9;
        r3 = r16;
        r11 = r17;
        r16 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e1, code lost:
    
        r17 = r17 - 1;
        r3 = com.efs.sdk.memleaksdk.monitor.internal.cw.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e7, code lost:
    
        if (r1 < r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e9, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01eb, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ec, code lost:
    
        if (r12 < r3) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ee, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f0, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01f3, code lost:
    
        if ((r4 | r12) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f5, code lost:
    
        if (r17 >= 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01f7, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01f9, code lost:
    
        r12 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x020c, code lost:
    
        r12 = r2;
        r10 = r20;
        r11 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00d1 A[EDGE_INSN: B:104:0x00d1->B:39:0x00d1 BREAK  A[LOOP:3: B:21:0x0078->B:93:0x0212], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0212 A[LOOP:3: B:21:0x0078->B:93:0x0212, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        cv cvVar;
        int i16;
        int i17 = i4;
        if (m && i2 > 0 && i17 > 0) {
            int i18 = i + i2;
        }
        byte[] bArr = this.g;
        byte[] bArrB = b(i17);
        int i19 = this.i;
        int i20 = i17 * i19;
        System.arraycopy(bArr, i3 * i19, bArrB, 0, i20);
        int i21 = 1;
        int i22 = (i + i2) - 1;
        int i23 = i17 - 1;
        int i24 = (i3 + i17) - 1;
        int i25 = i24 * i19;
        int i26 = i22 * i19;
        for (int i27 = 0; i27 < i19; i27++) {
            bArr[i25 + i27] = bArr[i26 + i27];
        }
        int i28 = i24 - 1;
        int i29 = i22 - 1;
        int i30 = i2 - 1;
        if (i30 == 0) {
            System.arraycopy(bArrB, 0, bArr, (i28 - i23) * i19, i20);
            return;
        }
        if (i17 == 1) {
            int i31 = i28 - i30;
            System.arraycopy(bArr, ((i29 - i30) + 1) * i19, bArr, (i31 + 1) * i19, i30 * i19);
            int i32 = i31 * i19;
            int i33 = i23 * i19;
            for (int i34 = 0; i34 < i19; i34++) {
                bArr[i32 + i34] = bArrB[i33 + i34];
            }
            return;
        }
        cv cvVar2 = this.h;
        int i35 = this.f8770b;
        loop2: while (true) {
            i5 = i23;
            i6 = i30;
            int i36 = 0;
            int i37 = 0;
            while (true) {
                boolean z = m;
                int i38 = i35;
                if (cvVar2.a(i19, bArrB, i5, bArr, i29) < 0) {
                    int i39 = i28 * i19;
                    int i40 = i29 * i19;
                    for (int i41 = 0; i41 < i19; i41++) {
                        bArr[i39 + i41] = bArr[i40 + i41];
                    }
                    i28--;
                    i29--;
                    i36++;
                    i6--;
                    if (i6 == 0) {
                        break loop2;
                    }
                    i37 = 0;
                    if ((i36 | i37) < i38) {
                        break;
                    } else {
                        i35 = i38;
                    }
                } else {
                    int i42 = i28 * i19;
                    int i43 = i5 * i19;
                    for (int i44 = 0; i44 < i19; i44++) {
                        bArr[i42 + i44] = bArrB[i43 + i44];
                    }
                    i28--;
                    i5--;
                    i37++;
                    i17--;
                    if (i17 == i21) {
                        break loop2;
                    }
                    i36 = 0;
                    if ((i36 | i37) < i38) {
                    }
                }
            }
            i28 = i10;
            i17 = i12;
            i23 = i13;
            i30 = i14;
            cvVar2 = cvVar;
            i21 = 1;
            i35 = i16 + 2;
            i29 = i15;
        }
        i6 = i14;
        if (i7 < i8) {
            i7 = 1;
        }
        this.f8770b = i7;
        if (i9 != i8) {
            if (i9 != 0) {
                boolean z2 = m;
                System.arraycopy(bArrB, i11, bArr, (i10 - (i9 - 1)) * i19, i9 * i19);
                return;
            }
            throw new IllegalArgumentException("Comparison method violates its general contract!");
        }
        boolean z3 = m;
        int i45 = i10 - i6;
        System.arraycopy(bArr, ((i29 - i6) + i8) * i19, bArr, (i45 + 1) * i19, i6 * i19);
        int i46 = i45 * i19;
        int i47 = i5 * i19;
        for (int i48 = 0; i48 < i19; i48++) {
            bArr[i46 + i48] = bArrB[i47 + i48];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, int i2) {
        int[] iArr = this.e;
        int i3 = this.d;
        iArr[i3] = i;
        this.f[i3] = i2;
        this.d = i3 + 1;
    }

    private final void a(int i) {
        byte[] bArr;
        int iA;
        if (m) {
            int i2 = this.d;
            if (i != i2 - 2) {
                int i3 = i2 - 3;
            }
        }
        int[] iArr = this.e;
        int i4 = iArr[i];
        int[] iArr2 = this.f;
        int i5 = iArr2[i];
        int i6 = i + 1;
        int i7 = iArr[i6];
        int i8 = iArr2[i6];
        iArr2[i] = i5 + i8;
        int i9 = this.d;
        if (i == i9 - 3) {
            int i10 = i + 2;
            iArr[i6] = iArr[i10];
            iArr2[i6] = iArr2[i10];
        }
        this.d = i9 - 1;
        a aVar = f8769a;
        byte[] bArr2 = this.g;
        int iB = aVar.b(bArr2, i7, bArr2, i4, i5, 0, this.i, this.h);
        int i11 = i4 + iB;
        int i12 = i5 - iB;
        if (i12 == 0 || (iA = aVar.a((bArr = this.g), (i11 + i12) - 1, bArr, i7, i8, i8 - 1, this.i, this.h)) == 0) {
            return;
        }
        if (i12 <= iA) {
            a(i11, i12, i7, iA);
        } else {
            b(i11, i12, i7, iA);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        r12 = r10;
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01bd, code lost:
    
        if (r16 >= 0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01bf, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105 A[LOOP:7: B:47:0x0103->B:48:0x0105, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0118 A[EDGE_INSN: B:95:0x0118->B:51:0x0118 BREAK  A[LOOP:2: B:20:0x0064->B:87:0x01c1, LOOP_LABEL: LOOP:2: B:20:0x0064->B:87:0x01c1], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        cv cvVar;
        int i14;
        int i15 = i2;
        if (m && i15 > 0 && i4 > 0) {
            int i16 = i + i15;
        }
        byte[] bArr = this.g;
        int i17 = this.i;
        byte[] bArrB = b(i15);
        int i18 = i * i17;
        int i19 = i15 * i17;
        System.arraycopy(bArr, i18, bArrB, 0, i19);
        int i20 = i3 * i17;
        for (int i21 = 0; i21 < i17; i21++) {
            bArr[i18 + i21] = bArr[i20 + i21];
        }
        int i22 = 1;
        int i23 = i + 1;
        int i24 = i3 + 1;
        int i25 = i4 - 1;
        if (i25 == 0) {
            System.arraycopy(bArrB, i17 * 0, bArr, i23 * i17, i19);
            return;
        }
        if (i15 == 1) {
            System.arraycopy(bArr, i24 * i17, bArr, i23 * i17, i25 * i17);
            int i26 = (i23 + i25) * i17;
            int i27 = i17 * 0;
            for (int i28 = 0; i28 < i17; i28++) {
                bArr[i26 + i28] = bArrB[i27 + i28];
            }
            return;
        }
        cv cvVar2 = this.h;
        int i29 = this.f8770b;
        int i30 = 0;
        loop2: while (true) {
            i5 = i23;
            i6 = i30;
            i7 = i25;
            int i31 = 0;
            int i32 = 0;
            do {
                boolean z = m;
                if (cvVar2.a(i17, bArr, i24, bArrB, i6) < 0) {
                    int i33 = i5 * i17;
                    int i34 = i24 * i17;
                    for (int i35 = 0; i35 < i17; i35++) {
                        bArr[i33 + i35] = bArr[i34 + i35];
                    }
                    i5++;
                    i24++;
                    i32++;
                    i7--;
                    if (i7 == 0) {
                        break loop2;
                    } else {
                        i31 = 0;
                    }
                } else {
                    int i36 = i5 * i17;
                    int i37 = i6 * i17;
                    for (int i38 = 0; i38 < i17; i38++) {
                        bArr[i36 + i38] = bArrB[i37 + i38];
                    }
                    i5++;
                    i6++;
                    i31++;
                    i15--;
                    if (i15 == i22) {
                        break loop2;
                    } else {
                        i32 = 0;
                    }
                }
            } while ((i31 | i32) < i29);
            i10 = i7;
            i11 = i6;
            i12 = i5;
            i13 = i29;
            while (true) {
                boolean z2 = m;
                cvVar = cvVar2;
                i9 = 1;
                int iB = f8769a.b(bArr, i24, bArrB, i11, i15, 0, i17, cvVar);
                if (iB != 0) {
                    System.arraycopy(bArrB, i11 * i17, bArr, i12 * i17, iB * i17);
                    int i39 = i12 + iB;
                    i6 = i11 + iB;
                    i15 -= iB;
                    if (i15 <= 1) {
                        i8 = i13;
                        i7 = i10;
                        i5 = i39;
                        break loop2;
                    }
                    i11 = i6;
                    i12 = i39;
                    int i40 = i12 * i17;
                    int i41 = i24 * i17;
                    for (i14 = 0; i14 < i17; i14++) {
                        bArr[i40 + i14] = bArr[i41 + i14];
                    }
                    i12++;
                    i24++;
                    i10--;
                    if (i10 == 0) {
                        break loop2;
                    }
                    int iA = f8769a.a(bArrB, i11, bArr, i24, i10, 0, i17, cvVar);
                    if (iA != 0) {
                        System.arraycopy(bArr, i24 * i17, bArr, i12 * i17, iA * i17);
                        int i42 = i12 + iA;
                        i24 += iA;
                        int i43 = i10 - iA;
                        if (i43 == 0) {
                            i8 = i13;
                            i6 = i11;
                            i5 = i42;
                            i7 = i43;
                            break loop2;
                        }
                        i12 = i42;
                        i10 = i43;
                    }
                    int i44 = i12 * i17;
                    int i45 = i11 * i17;
                    for (int i46 = 0; i46 < i17; i46++) {
                        bArr[i44 + i46] = bArrB[i45 + i46];
                    }
                    i12++;
                    i11++;
                    i15--;
                    if (i15 == 1) {
                        break loop2;
                    }
                    i13--;
                    int i47 = k;
                    if (!(iA >= i47) && !(iB >= i47)) {
                        break;
                    } else {
                        cvVar2 = cvVar;
                    }
                } else {
                    int i402 = i12 * i17;
                    int i412 = i24 * i17;
                    while (i14 < i17) {
                    }
                    i12++;
                    i24++;
                    i10--;
                    if (i10 == 0) {
                    }
                }
            }
            i29 = i13 + 2;
            i23 = i12;
            i30 = i11;
            i25 = i10;
            cvVar2 = cvVar;
            i22 = 1;
        }
        i8 = i13;
        i5 = i12;
        i6 = i11;
        i7 = i10;
        if (i8 < i9) {
            i8 = 1;
        }
        this.f8770b = i8;
        if (i15 != i9) {
            if (i15 != 0) {
                boolean z3 = m;
                System.arraycopy(bArrB, i6 * i17, bArr, i5 * i17, i15 * i17);
                return;
            }
            throw new IllegalArgumentException("Comparison method violates its general contract!");
        }
        boolean z4 = m;
        System.arraycopy(bArr, i24 * i17, bArr, i5 * i17, i7 * i17);
        int i48 = (i5 + i7) * i17;
        int i49 = i6 * i17;
        for (int i50 = 0; i50 < i17; i50++) {
            bArr[i48 + i50] = bArrB[i49 + i50];
        }
    }

    private final byte[] b(int i) {
        byte[] bArr = this.f8771c;
        pn1.c(bArr);
        int length = bArr.length;
        int i2 = this.i;
        if (length < i * i2) {
            int i3 = (i >> 1) | i;
            int i4 = i3 | (i3 >> 2);
            int i5 = i4 | (i4 >> 4);
            int i6 = i5 | (i5 >> 8);
            int i7 = (i6 | (i6 >> 16)) + 1;
            if (i7 >= 0) {
                i = Math.min(i7, (this.g.length / i2) >>> 1);
            }
            this.f8771c = new byte[i * this.i];
        }
        byte[] bArr2 = this.f8771c;
        pn1.c(bArr2);
        return bArr2;
    }
}
