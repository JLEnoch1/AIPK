package com.umeng.analytics.pro;

import com.umeng.analytics.pro.dv;

/* JADX INFO: loaded from: classes5.dex */
public class ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f18462a = Integer.MAX_VALUE;

    public static void a(int i) {
        f18462a = i;
    }

    public static void a(eb ebVar, byte b2) throws di {
        a(ebVar, b2, f18462a);
    }

    public static void a(eb ebVar, byte b2, int i) throws di {
        if (i > 0) {
            int i2 = 0;
            switch (b2) {
                case 2:
                    ebVar.t();
                    return;
                case 3:
                    ebVar.u();
                    return;
                case 4:
                    ebVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    ebVar.v();
                    return;
                case 8:
                    ebVar.w();
                    return;
                case 10:
                    ebVar.x();
                    return;
                case 11:
                    ebVar.A();
                    return;
                case 12:
                    ebVar.j();
                    while (true) {
                        byte b3 = ebVar.l().f18445b;
                        if (b3 == 0) {
                            ebVar.k();
                            return;
                        } else {
                            a(ebVar, b3, i - 1);
                            ebVar.m();
                        }
                    }
                    break;
                case 13:
                    dy dyVarN = ebVar.n();
                    while (i2 < dyVarN.f18451c) {
                        int i3 = i - 1;
                        a(ebVar, dyVarN.f18449a, i3);
                        a(ebVar, dyVarN.f18450b, i3);
                        i2++;
                    }
                    ebVar.o();
                    return;
                case 14:
                    ef efVarR = ebVar.r();
                    while (i2 < efVarR.f18464b) {
                        a(ebVar, efVarR.f18463a, i - 1);
                        i2++;
                    }
                    ebVar.s();
                    return;
                case 15:
                    dx dxVarP = ebVar.p();
                    while (i2 < dxVarP.f18448b) {
                        a(ebVar, dxVarP.f18447a, i - 1);
                        i2++;
                    }
                    ebVar.q();
                    return;
            }
        } else {
            throw new di("Maximum skip depth exceeded");
        }
    }

    public static ed a(byte[] bArr, ed edVar) {
        if (bArr[0] > 16) {
            return new dv.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? edVar : new dv.a();
    }
}
