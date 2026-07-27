package com.netease.nimlib.push.packet.a.b.a;

import com.bouncycastle.math.ec.WNafUtil;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f16118a = {13, 41, 121, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME, 897, 2305};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f16119b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f16120c = new int[0];
    private static final h[] d = new h[0];

    public static byte[] b(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return f16119b;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength() - 1;
        byte[] bArr = new byte[iBitLength];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i = 1;
        while (i < iBitLength) {
            if (bigIntegerXor.testBit(i)) {
                bArr[i - 1] = (byte) (bigInteger.testBit(i) ? -1 : 1);
                i++;
            }
            i++;
        }
        bArr[iBitLength - 1] = 1;
        return bArr;
    }

    public static int[] a(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) == 0) {
            if (bigInteger.signum() == 0) {
                return f16120c;
            }
            BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
            int iBitLength = bigIntegerAdd.bitLength();
            int i = iBitLength >> 1;
            int[] iArr = new int[i];
            BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
            int i2 = iBitLength - 1;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1;
            while (i5 < i2) {
                if (bigIntegerXor.testBit(i5)) {
                    iArr[i3] = i4 | ((bigInteger.testBit(i5) ? -1 : 1) << 16);
                    i5++;
                    i3++;
                    i4 = 1;
                } else {
                    i4++;
                }
                i5++;
            }
            int i6 = i3 + 1;
            iArr[i3] = 65536 | i4;
            return i > i6 ? a(iArr, i6) : iArr;
        }
        throw new IllegalArgumentException("'k' must have bitlength < 2^16");
    }

    public static byte[] b(int i, BigInteger bigInteger) {
        if (i == 2) {
            return b(bigInteger);
        }
        if (i >= 2 && i <= 8) {
            if (bigInteger.signum() == 0) {
                return f16119b;
            }
            int iBitLength = bigInteger.bitLength() + 1;
            byte[] bArr = new byte[iBitLength];
            int i2 = 1 << i;
            int i3 = i2 - 1;
            int i4 = i2 >>> 1;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i5) == z) {
                    i5++;
                } else {
                    bigInteger = bigInteger.shiftRight(i5);
                    int iIntValue = bigInteger.intValue() & i3;
                    if (z) {
                        iIntValue++;
                    }
                    z = (iIntValue & i4) != 0;
                    if (z) {
                        iIntValue -= i2;
                    }
                    if (i6 > 0) {
                        i5--;
                    }
                    int i7 = i6 + i5;
                    bArr[i7] = (byte) iIntValue;
                    i6 = i7 + 1;
                    i5 = i;
                }
            }
            return iBitLength > i6 ? a(bArr, i6) : bArr;
        }
        throw new IllegalArgumentException("'width' must be in the range [2, 8]");
    }

    public static int[] a(int i, BigInteger bigInteger) {
        if (i == 2) {
            return a(bigInteger);
        }
        if (i >= 2 && i <= 16) {
            if ((bigInteger.bitLength() >>> 16) == 0) {
                if (bigInteger.signum() == 0) {
                    return f16120c;
                }
                int iBitLength = (bigInteger.bitLength() / i) + 1;
                int[] iArr = new int[iBitLength];
                int i2 = 1 << i;
                int i3 = i2 - 1;
                int i4 = i2 >>> 1;
                int i5 = 0;
                int i6 = 0;
                boolean z = false;
                while (i5 <= bigInteger.bitLength()) {
                    if (bigInteger.testBit(i5) == z) {
                        i5++;
                    } else {
                        bigInteger = bigInteger.shiftRight(i5);
                        int iIntValue = bigInteger.intValue() & i3;
                        if (z) {
                            iIntValue++;
                        }
                        z = (iIntValue & i4) != 0;
                        if (z) {
                            iIntValue -= i2;
                        }
                        if (i6 > 0) {
                            i5--;
                        }
                        iArr[i6] = i5 | (iIntValue << 16);
                        i5 = i;
                        i6++;
                    }
                }
                return iBitLength > i6 ? a(iArr, i6) : iArr;
            }
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        throw new IllegalArgumentException("'width' must be in the range [2, 16]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h[] b(h[] hVarArr, int i) {
        h[] hVarArr2 = new h[i];
        System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
        return hVarArr2;
    }

    public static s a(h hVar) {
        return a(hVar.c().a(hVar, WNafUtil.PRECOMP_NAME));
    }

    public static s a(p pVar) {
        if (pVar instanceof s) {
            return (s) pVar;
        }
        return null;
    }

    public static int a(int i) {
        return a(i, f16118a);
    }

    public static int a(int i, int[] iArr) {
        int i2 = 0;
        while (i2 < iArr.length && i >= iArr[i2]) {
            i2++;
        }
        return i2 + 2;
    }

    public static h a(h hVar, int i, final boolean z, final i iVar) {
        d dVarC = hVar.c();
        final s sVarA = a(hVar, i, z);
        h hVarA = iVar.a(hVar);
        dVarC.a(hVarA, WNafUtil.PRECOMP_NAME, new o() { // from class: com.netease.nimlib.push.packet.a.b.a.t.1
            @Override // com.netease.nimlib.push.packet.a.b.a.o
            public p a(p pVar) {
                s sVar = new s();
                h hVarC = sVarA.c();
                if (hVarC != null) {
                    sVar.a(iVar.a(hVarC));
                }
                h[] hVarArrA = sVarA.a();
                int length = hVarArrA.length;
                h[] hVarArr = new h[length];
                for (int i2 = 0; i2 < hVarArrA.length; i2++) {
                    hVarArr[i2] = iVar.a(hVarArrA[i2]);
                }
                sVar.a(hVarArr);
                if (z) {
                    h[] hVarArr2 = new h[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        hVarArr2[i3] = hVarArr[i3].s();
                    }
                    sVar.b(hVarArr2);
                }
                return sVar;
            }
        });
        return hVarA;
    }

    public static s a(final h hVar, final int i, final boolean z) {
        final d dVarC = hVar.c();
        return (s) dVarC.a(hVar, WNafUtil.PRECOMP_NAME, new o() { // from class: com.netease.nimlib.push.packet.a.b.a.t.2
            /* JADX WARN: Removed duplicated region for block: B:42:0x00c2 A[PHI: r12
              0x00c2: PHI (r12v6 com.netease.nimlib.push.packet.a.b.a.h) = 
              (r12v4 com.netease.nimlib.push.packet.a.b.a.h)
              (r12v9 com.netease.nimlib.push.packet.a.b.a.h)
              (r12v9 com.netease.nimlib.push.packet.a.b.a.h)
              (r12v9 com.netease.nimlib.push.packet.a.b.a.h)
              (r12v9 com.netease.nimlib.push.packet.a.b.a.h)
             binds: [B:25:0x0064, B:27:0x0070, B:29:0x0078, B:31:0x0082, B:37:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00ea A[LOOP:1: B:54:0x00e8->B:55:0x00ea, LOOP_END] */
            @Override // com.netease.nimlib.push.packet.a.b.a.o
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public p a(p pVar) {
                h hVarT;
                h[] hVarArrB;
                h[] hVarArrB2;
                int length;
                h[] hVarArrB3;
                int i2;
                h hVarB;
                int i3;
                e eVarA = null;
                s sVar = pVar instanceof s ? (s) pVar : null;
                int length2 = 0;
                int iMax = 1 << Math.max(0, i - 2);
                if (a(sVar, iMax, z)) {
                    return sVar;
                }
                if (sVar != null) {
                    hVarArrB = sVar.a();
                    hVarArrB2 = sVar.b();
                    hVarT = sVar.c();
                } else {
                    hVarT = null;
                    hVarArrB = null;
                    hVarArrB2 = null;
                }
                if (hVarArrB == null) {
                    hVarArrB = t.d;
                    length = 0;
                } else {
                    length = hVarArrB.length;
                }
                if (length < iMax) {
                    hVarArrB = t.b(hVarArrB, iMax);
                    if (iMax == 1) {
                        hVarArrB[0] = hVar.n();
                    } else {
                        if (length == 0) {
                            hVarArrB[0] = hVar;
                            i2 = 1;
                        } else {
                            i2 = length;
                        }
                        if (iMax == 2) {
                            hVarArrB[1] = hVar.u();
                        } else {
                            h hVarB2 = hVarArrB[i2 - 1];
                            if (hVarT == null) {
                                hVarT = hVarArrB[0].t();
                                if (hVarT.o() || !b.a(dVarC) || dVarC.a() < 64 || !((i3 = dVarC.i()) == 2 || i3 == 3 || i3 == 4)) {
                                    hVarB = hVarT;
                                } else {
                                    eVarA = hVarT.a(0);
                                    hVarB = dVarC.b(hVarT.g().a(), hVarT.h().a());
                                    e eVarD = eVarA.d();
                                    hVarB2 = hVarB2.b(eVarD).c(eVarD.b(eVarA));
                                    if (length == 0) {
                                        hVarArrB[0] = hVarB2;
                                    }
                                }
                                while (i2 < iMax) {
                                    hVarB2 = hVarB2.b(hVarB);
                                    hVarArrB[i2] = hVarB2;
                                    i2++;
                                }
                            }
                        }
                        dVarC.a(hVarArrB, length, iMax - length, eVarA);
                    }
                }
                if (z) {
                    if (hVarArrB2 == null) {
                        hVarArrB3 = new h[iMax];
                    } else {
                        length2 = hVarArrB2.length;
                        if (length2 < iMax) {
                            hVarArrB3 = t.b(hVarArrB2, iMax);
                        }
                        while (length2 < iMax) {
                            hVarArrB2[length2] = hVarArrB[length2].s();
                            length2++;
                        }
                    }
                    hVarArrB2 = hVarArrB3;
                    while (length2 < iMax) {
                    }
                }
                s sVar2 = new s();
                sVar2.a(hVarArrB);
                sVar2.b(hVarArrB2);
                sVar2.a(hVarT);
                return sVar2;
            }

            private boolean a(s sVar, int i2, boolean z2) {
                return sVar != null && a(sVar.a(), i2) && (!z2 || a(sVar.b(), i2));
            }

            private boolean a(h[] hVarArr, int i2) {
                return hVarArr != null && hVarArr.length >= i2;
            }
        });
    }

    private static byte[] a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    private static int[] a(int[] iArr, int i) {
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }
}
