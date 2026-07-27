package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.oned.rss.expanded.decoders.j;
import com.icinfo.fastjson.asm.Opcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class q33 extends h0 {
    private static final int[] k = {7, 5, 4, 3, 1};
    private static final int[] l = {4, 20, 52, 104, 204};
    private static final int[] m = {0, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 1388, 2948, 3988};
    private static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    private static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 7, 21, 63}, new int[]{MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES, 13, 39, 117, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, 91}, new int[]{62, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, Opcodes.RET, 85, 44, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA}, new int[]{185, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 188, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 4, 12, 36, 108}, new int[]{113, 128, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT, 97, 80, 29, 87, 50}, new int[]{MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 203, 187, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 206, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK}, new int[]{16, 48, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 10, 30, 90, 59, 177}, new int[]{109, 116, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, 200, 178, 112, 125, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME}, new int[]{70, 210, 208, 202, 184, 130, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 115}, new int[]{MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 151, 31, 93, 68, 204, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME}, new int[]{148, 22, 66, 198, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, Opcodes.FCMPL, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 160, 58, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, 100, 89}};
    private static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    private final List<ds0> g = new ArrayList(11);
    private final List<es0> h = new ArrayList();
    private final int[] i = new int[2];
    private boolean j;

    private static boolean A(cx0 cx0Var, boolean z, boolean z2) {
        return (cx0Var.c() == 0 && z && z2) ? false : true;
    }

    private static boolean B(Iterable<ds0> iterable, Iterable<es0> iterable2) {
        boolean z;
        boolean z2;
        Iterator<es0> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            es0 next = it.next();
            Iterator<ds0> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                ds0 next2 = it2.next();
                Iterator<ds0> it3 = next.a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (next2.equals(it3.next())) {
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    break;
                }
            }
        } while (!z);
        return true;
    }

    private static boolean C(List<ds0> list) {
        boolean z;
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    }
                    if (list.get(i).b().c() != iArr[i]) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    private cx0 D(om omVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.i[0] - 1;
            while (i5 >= 0 && !omVar.c(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.i;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.i;
            int i7 = iArr2[0];
            int iF = omVar.f(iArr2[1] + 1);
            i2 = iF;
            i3 = i7;
            i4 = iF - this.i[1];
        }
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i4;
        try {
            return new cx0(h0.q(iArrJ, n), new int[]{i3, i2}, i3, i2, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private static void E(List<ds0> list, List<es0> list2) {
        boolean z;
        Iterator<es0> it = list2.iterator();
        while (it.hasNext()) {
            es0 next = it.next();
            if (next.a().size() != list.size()) {
                Iterator<ds0> it2 = next.a().iterator();
                while (true) {
                    z = true;
                    if (!it2.hasNext()) {
                        break;
                    }
                    ds0 next2 = it2.next();
                    Iterator<ds0> it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        } else if (next2.equals(it3.next())) {
                            break;
                        }
                    }
                    if (!z) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    private static void G(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    private void H(int i, boolean z) {
        boolean zC = false;
        int i2 = 0;
        boolean zC2 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                break;
            }
            es0 es0Var = this.h.get(i2);
            if (es0Var.b() > i) {
                zC = es0Var.c(this.g);
                break;
            } else {
                zC2 = es0Var.c(this.g);
                i2++;
            }
        }
        if (zC || zC2 || B(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new es0(this.g, i, z));
        E(this.g, this.h);
    }

    private void r(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iD = r12.d(m());
        int iD2 = r12.d(k());
        boolean z5 = true;
        if (iD > 13) {
            z = false;
            z2 = true;
        } else {
            z = iD < 4;
            z2 = false;
        }
        if (iD2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = iD2 < 4;
            z4 = false;
        }
        int i2 = (iD + iD2) - i;
        boolean z6 = (iD & 1) == 1;
        boolean z7 = (iD2 & 1) == 0;
        if (i2 == 1) {
            if (z6) {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z2 = true;
            } else {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z4 = true;
            }
        } else if (i2 == -1) {
            if (z6) {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z3 = true;
            }
        } else {
            if (i2 != 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (z6) {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD >= iD2) {
                    z5 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
            }
        }
        if (z5) {
            if (z2) {
                throw NotFoundException.getNotFoundInstance();
            }
            h0.o(m(), n());
        }
        if (z2) {
            h0.h(m(), n());
        }
        if (z3) {
            if (z4) {
                throw NotFoundException.getNotFoundInstance();
            }
            h0.o(k(), n());
        }
        if (z4) {
            h0.h(k(), l());
        }
    }

    private boolean s() {
        ds0 ds0Var = this.g.get(0);
        m70 m70VarC = ds0Var.c();
        m70 m70VarD = ds0Var.d();
        if (m70VarD == null) {
            return false;
        }
        int iA = m70VarD.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            ds0 ds0Var2 = this.g.get(i2);
            iA += ds0Var2.c().a();
            i++;
            m70 m70VarD2 = ds0Var2.d();
            if (m70VarD2 != null) {
                iA += m70VarD2.a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == m70VarC.b();
    }

    private List<ds0> t(List<es0> list, int i) throws NotFoundException {
        while (i < this.h.size()) {
            es0 es0Var = this.h.get(i);
            this.g.clear();
            Iterator<es0> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(es0Var.a());
            if (C(this.g)) {
                if (s()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.add(es0Var);
                try {
                    return t(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private List<ds0> u(boolean z) {
        List<ds0> listT = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listT = t(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listT;
    }

    static g83 v(List<ds0> list) throws NotFoundException, FormatException {
        String strD = j.a(pm.a(list)).d();
        q83[] q83VarArrA = list.get(0).b().a();
        q83[] q83VarArrA2 = list.get(list.size() - 1).b().a();
        return new g83(strD, null, new q83[]{q83VarArrA[0], q83VarArrA[1], q83VarArrA2[0], q83VarArrA2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    private void y(om omVar, List<ds0> list, int i) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iG = omVar.g();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).b().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < iG) {
            z2 = !omVar.c(i);
            if (!z2) {
                break;
            } else {
                i++;
            }
        }
        boolean z3 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < iG) {
            if (omVar.c(i) ^ z3) {
                iArrJ[i2] = iArrJ[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        G(iArrJ);
                    }
                    if (h0.p(iArrJ)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        G(iArrJ);
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrJ[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int z(om omVar, int i) {
        return omVar.c(i) ? omVar.e(omVar.f(i)) : omVar.f(omVar.e(i));
    }

    ds0 F(om omVar, List<ds0> list, int i) throws NotFoundException {
        cx0 cx0VarD;
        m70 m70VarW;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int iZ = -1;
        boolean z2 = true;
        do {
            y(omVar, list, iZ);
            cx0VarD = D(omVar, i, z);
            if (cx0VarD == null) {
                iZ = z(omVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        m70 m70VarW2 = w(omVar, cx0VarD, z, true);
        if (!list.isEmpty() && list.get(list.size() - 1).f()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            m70VarW = w(omVar, cx0VarD, z, false);
        } catch (NotFoundException unused) {
            m70VarW = null;
        }
        return new ds0(m70VarW2, m70VarW, cx0VarD, true);
    }

    @Override // defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.g.clear();
        this.j = false;
        try {
            return v(x(i, omVar));
        } catch (NotFoundException unused) {
            this.g.clear();
            this.j = true;
            return v(x(i, omVar));
        }
    }

    @Override // defpackage.fn2, defpackage.j43
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    m70 w(om omVar, cx0 cx0Var, boolean z, boolean z2) throws NotFoundException {
        int[] iArrI = i();
        iArrI[0] = 0;
        iArrI[1] = 0;
        iArrI[2] = 0;
        iArrI[3] = 0;
        iArrI[4] = 0;
        iArrI[5] = 0;
        iArrI[6] = 0;
        iArrI[7] = 0;
        if (z2) {
            fn2.g(omVar, cx0Var.b()[0], iArrI);
        } else {
            fn2.f(omVar, cx0Var.b()[1], iArrI);
            int i = 0;
            for (int length = iArrI.length - 1; i < length; length--) {
                int i2 = iArrI[i];
                iArrI[i] = iArrI[length];
                iArrI[length] = i2;
                i++;
            }
        }
        float fD = r12.d(iArrI) / 17.0f;
        float f = (cx0Var.b()[1] - cx0Var.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i3 = 0; i3 < iArrI.length; i3++) {
            float f2 = (iArrI[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 <= 0) {
                if (f2 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrM[i5] = i4;
                fArrN[i5] = f2 - i4;
            } else {
                iArrK[i5] = i4;
                fArrL[i5] = f2 - i4;
            }
        }
        r(17);
        int iC = (((cx0Var.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            if (A(cx0Var, z, z2)) {
                i6 += iArrM[length2] * o[iC][length2 * 2];
            }
            i7 += iArrM[length2];
        }
        int i8 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            if (A(cx0Var, z, z2)) {
                i8 += iArrK[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new m70((r33.b(iArrM, i11, true) * l[i10]) + r33.b(iArrK, 9 - i11, false) + m[i10], i9);
    }

    List<ds0> x(int i, om omVar) throws NotFoundException {
        while (true) {
            try {
                this.g.add(F(omVar, this.g, i));
            } catch (NotFoundException e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                if (s()) {
                    return this.g;
                }
                boolean z = !this.h.isEmpty();
                H(i, false);
                if (z) {
                    List<ds0> listU = u(false);
                    if (listU != null) {
                        return listU;
                    }
                    List<ds0> listU2 = u(true);
                    if (listU2 != null) {
                        return listU2;
                    }
                }
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }
}
