package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class p33 extends h0 {
    private static final int[] i = {1, 10, 34, 70, 126};
    private static final int[] j = {4, 20, 48, 81};
    private static final int[] k = {0, 161, 961, 2015, 2715};
    private static final int[] l = {0, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME, 1036, 1516};
    private static final int[] m = {8, 6, 4, 3, 1};
    private static final int[] n = {2, 4, 6, 8};
    private static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    private final List<wp2> g = new ArrayList();
    private final List<wp2> h = new ArrayList();

    private static void r(Collection<wp2> collection, wp2 wp2Var) {
        boolean z;
        if (wp2Var == null) {
            return;
        }
        Iterator<wp2> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            wp2 next = it.next();
            if (next.b() == wp2Var.b()) {
                next.e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(wp2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003f A[PHI: r6 r7
      0x003f: PHI (r6v6 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r7v4 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041 A[PHI: r6 r7
      0x0041: PHI (r6v9 boolean) = (r6v3 boolean), (r6v13 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v9 boolean) = (r7v1 boolean), (r7v11 boolean) binds: [B:26:0x003d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void s(boolean z, int i2) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iD = r12.d(m());
        int iD2 = r12.d(k());
        boolean z6 = true;
        if (z) {
            if (iD > 12) {
                z2 = false;
                z3 = true;
            } else {
                z2 = iD < 4;
                z3 = false;
            }
            if (iD2 <= 12) {
                z4 = iD2 < 4;
                z5 = false;
            }
            z4 = false;
            z5 = true;
        } else {
            if (iD > 11) {
                z2 = false;
                z3 = true;
            } else {
                z2 = iD < 5;
                z3 = false;
            }
            if (iD2 <= 10) {
                if (iD2 < 4) {
                }
                z5 = false;
            }
            z4 = false;
            z5 = true;
        }
        int i3 = (iD + iD2) - i2;
        boolean z7 = (iD & 1) == z;
        boolean z8 = (iD2 & 1) == 1;
        if (i3 == 1) {
            if (z7) {
                if (z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z6 = z2;
                z3 = true;
            } else {
                if (!z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z6 = z2;
                z5 = true;
            }
        } else if (i3 == -1) {
            if (z7) {
                if (z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else {
                if (!z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z6 = z2;
                z4 = true;
            }
        } else {
            if (i3 != 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (z7) {
                if (!z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD >= iD2) {
                    z6 = z2;
                    z4 = true;
                    z3 = true;
                }
                z5 = true;
            } else {
                if (z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z6 = z2;
            }
        }
        if (z6) {
            if (z3) {
                throw NotFoundException.getNotFoundInstance();
            }
            h0.o(m(), n());
        }
        if (z3) {
            h0.h(m(), n());
        }
        if (z4) {
            if (z5) {
                throw NotFoundException.getNotFoundInstance();
            }
            h0.o(k(), n());
        }
        if (z5) {
            h0.h(k(), l());
        }
    }

    private static boolean t(wp2 wp2Var, wp2 wp2Var2) {
        int iA = (wp2Var.a() + (wp2Var2.a() * 16)) % 79;
        int iC = (wp2Var.d().c() * 9) + wp2Var2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    private static g83 u(wp2 wp2Var, wp2 wp2Var2) {
        String strValueOf = String.valueOf((((long) wp2Var.b()) * 4537077) + ((long) wp2Var2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int iCharAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                iCharAt *= 3;
            }
            i2 += iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        q83[] q83VarArrA = wp2Var.d().a();
        q83[] q83VarArrA2 = wp2Var2.d().a();
        return new g83(String.valueOf(sb.toString()), null, new q83[]{q83VarArrA[0], q83VarArrA[1], q83VarArrA2[0], q83VarArrA2[1]}, BarcodeFormat.RSS_14);
    }

    private m70 v(om omVar, cx0 cx0Var, boolean z) throws NotFoundException {
        int[] iArrI = i();
        iArrI[0] = 0;
        iArrI[1] = 0;
        iArrI[2] = 0;
        iArrI[3] = 0;
        iArrI[4] = 0;
        iArrI[5] = 0;
        iArrI[6] = 0;
        iArrI[7] = 0;
        if (z) {
            fn2.g(omVar, cx0Var.b()[0], iArrI);
        } else {
            fn2.f(omVar, cx0Var.b()[1] + 1, iArrI);
            int i2 = 0;
            for (int length = iArrI.length - 1; i2 < length; length--) {
                int i3 = iArrI[i2];
                iArrI[i2] = iArrI[length];
                iArrI[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float fD = r12.d(iArrI) / i4;
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i5 = 0; i5 < iArrI.length; i5++) {
            float f = iArrI[i5] / fD;
            int i6 = (int) (0.5f + f);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                iArrM[i7] = i6;
                fArrN[i7] = f - i6;
            } else {
                iArrK[i7] = i6;
                fArrL[i7] = f - i6;
            }
        }
        s(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            int i10 = iArrM[length2];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            int i13 = iArrK[length3];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = i8 + (i11 * 3);
        if (!z) {
            if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i15 = (10 - i12) / 2;
            int i16 = n[i15];
            return new m70((r33.b(iArrK, 9 - i16, false) * j[i15]) + r33.b(iArrM, i16, true) + l[i15], i14);
        }
        if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i17 = (12 - i9) / 2;
        int i18 = m[i17];
        return new m70((r33.b(iArrM, i18, false) * i[i17]) + r33.b(iArrK, 9 - i18, true) + k[i17], i14);
    }

    private wp2 w(om omVar, boolean z, int i2, Map<DecodeHintType, ?> map) {
        try {
            cx0 cx0VarY = y(omVar, i2, z, x(omVar, 0, z));
            r83 r83Var = map == null ? null : (r83) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (r83Var != null) {
                float fG = (r2[0] + r2[1]) / 2.0f;
                if (z) {
                    fG = (omVar.g() - 1) - fG;
                }
                r83Var.a(new q83(fG, i2));
            }
            m70 m70VarV = v(omVar, cx0VarY, true);
            m70 m70VarV2 = v(omVar, cx0VarY, false);
            return new wp2((m70VarV.b() * 1597) + m70VarV2.b(), m70VarV.a() + (m70VarV2.a() * 4), cx0VarY);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private int[] x(om omVar, int i2, boolean z) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iG = omVar.g();
        boolean z2 = false;
        while (i2 < iG) {
            z2 = !omVar.c(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        int i4 = 0;
        while (i2 < iG) {
            if (omVar.c(i2) ^ z2) {
                iArrJ[i4] = iArrJ[i4] + 1;
            } else {
                if (i4 != 3) {
                    i4++;
                } else {
                    if (h0.p(iArrJ)) {
                        return new int[]{i3, i2};
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i4--;
                }
                iArrJ[i4] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private cx0 y(om omVar, int i2, boolean z, int[] iArr) throws NotFoundException {
        int iG;
        int i3;
        boolean zC = omVar.c(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && (omVar.c(i4) ^ zC)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i6;
        int iQ = h0.q(iArrJ, o);
        int i7 = iArr[1];
        if (z) {
            int iG2 = (omVar.g() - 1) - i5;
            iG = (omVar.g() - 1) - i7;
            i3 = iG2;
        } else {
            iG = i7;
            i3 = i5;
        }
        return new cx0(iQ, new int[]{i5, iArr[1]}, i3, iG, i2);
    }

    @Override // defpackage.fn2
    public g83 c(int i2, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        r(this.g, w(omVar, false, i2, map));
        omVar.k();
        r(this.h, w(omVar, true, i2, map));
        omVar.k();
        for (wp2 wp2Var : this.g) {
            if (wp2Var.c() > 1) {
                for (wp2 wp2Var2 : this.h) {
                    if (wp2Var2.c() > 1 && t(wp2Var, wp2Var2)) {
                        return u(wp2Var, wp2Var2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.fn2, defpackage.j43
    public void reset() {
        this.g.clear();
        this.h.clear();
    }
}
