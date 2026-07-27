package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.hf;
import com.xiaomi.push.hv;
import com.xiaomi.push.hw;
import com.xiaomi.push.ia;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ig;
import com.xiaomi.push.ih;
import com.xiaomi.push.ii;
import com.xiaomi.push.ik;
import com.xiaomi.push.im;
import com.xiaomi.push.io;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;

/* JADX INFO: loaded from: classes5.dex */
public class bp {
    public static iq a(Context context, ib ibVar) {
        if (ibVar.m596b()) {
            return null;
        }
        byte[] bArrM594a = ibVar.m594a();
        iq iqVarA = a(ibVar.a(), ibVar.f782b);
        if (iqVarA != null) {
            ip.a(iqVarA, bArrM594a);
        }
        return iqVarA;
    }

    private static iq a(hf hfVar, boolean z) {
        switch (bq.f19794a[hfVar.ordinal()]) {
            case 1:
                return new ig();
            case 2:
                return new im();
            case 3:
                return new ik();
            case 4:
                return new io();
            case 5:
                return new ii();
            case 6:
                return new hv();
            case 7:
                return new ia();
            case 8:
                return new ih();
            case 9:
                if (z) {
                    return new ie();
                }
                hw hwVar = new hw();
                hwVar.a(true);
                return hwVar;
            case 10:
                return new ia();
            default:
                return null;
        }
    }
}
