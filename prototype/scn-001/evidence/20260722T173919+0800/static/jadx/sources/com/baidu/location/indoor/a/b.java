package com.baidu.location.indoor.a;

import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.ScanResult;
import com.baidu.location.BDLocation;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final char[] h = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Byte> f4418a = new ArrayList(Arrays.asList((byte) 83, (byte) 51, (byte) -40, (byte) -70, (byte) -104, (byte) 8, (byte) 36, (byte) -53, (byte) 59, (byte) -4, (byte) 113, (byte) -93, (byte) -12, (byte) 85, (byte) 104, (byte) -49, (byte) -87, (byte) 25));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdvertiseCallback f4419b = new AdvertiseCallback() { // from class: com.baidu.location.indoor.a.b.1
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Long, d> f4420c = new ConcurrentHashMap();
    private boolean d = false;
    private boolean e = false;
    private final String f = com.baidu.location.h.b.a().b();
    private volatile BDLocation g;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f4422a = new b();
    }

    public static int a(byte[] bArr) {
        if (bArr.length > 4) {
            throw new IllegalArgumentException("int has 4Bytes");
        }
        byte[] bArr2 = new byte[4];
        if (bArr.length != 4) {
            for (int i = 0; i < bArr.length; i++) {
                bArr2[i] = bArr[i];
            }
            bArr = bArr2;
        }
        int i2 = bArr[0] & 255;
        int i3 = (bArr[1] & 255) << 8;
        return ((bArr[3] & 255) << 24) | i2 | i3 | ((bArr[2] & 255) << 16);
    }

    public static b a() {
        return a.f4422a;
    }

    private void a(String str) {
    }

    public static byte[] b(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            arrayList.add(Byte.valueOf(b2));
        }
        Collections.reverse(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            bArr[i] = ((Byte) arrayList.get(i)).byteValue();
        }
        return bArr;
    }

    public static String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = h;
            sb.append(cArr[(bArr[i] >> 4) & 15]);
            sb.append(cArr[bArr[i] & ei.m]);
        }
        return sb.toString();
    }

    private c d(byte[] bArr) {
        if (bArr.length != 7) {
            return null;
        }
        int i = bArr[0] & 255;
        int i2 = bArr[1] & 255;
        int i3 = bArr[2] & 255;
        String strC = c(b(Arrays.copyOfRange(bArr, 3, 7)));
        c cVar = new c();
        cVar.a(i);
        cVar.b(i2);
        cVar.c(i3);
        cVar.a(strC);
        return cVar;
    }

    public d a(byte[] bArr, e eVar) {
        if (bArr == null) {
            a("no advertise data received");
            return null;
        }
        if (bArr.length < 30) {
            a("no datas found matched to park advertised data");
            return null;
        }
        if (bArr[0] != 29) {
            a("data length not matched");
            return null;
        }
        if (bArr[1] != -1) {
            a("data type no matched");
            return null;
        }
        if (a(Arrays.copyOfRange(bArr, 2, 4)) != 2421) {
            a("data manufacturerId not matched");
            return null;
        }
        if (bArr[4] != 8) {
            a("data package id not matched");
            return null;
        }
        int iA = a(Arrays.copyOfRange(bArr, 5, 9));
        if (iA <= 0) {
            a("invalid anchorId,it should be positive");
            return null;
        }
        c cVarD = d(Arrays.copyOfRange(bArr, 9, 16));
        c cVarD2 = d(Arrays.copyOfRange(bArr, 16, 23));
        c cVarD3 = d(Arrays.copyOfRange(bArr, 23, 30));
        if (cVarD == null) {
            a("resolve first tag failed with null");
            return null;
        }
        if (cVarD2 == null) {
            a("resolve second tag failed with null");
            return null;
        }
        if (cVarD3 == null) {
            a("resolve third tag failed with null");
            return null;
        }
        d dVar = new d();
        dVar.a(iA);
        dVar.a(eVar);
        dVar.a(cVarD);
        dVar.b(cVarD2);
        dVar.c(cVarD3);
        return dVar;
    }

    public void a(com.baidu.location.indoor.a.a aVar, ScanResult scanResult) {
        byte[] bytes = scanResult.getScanRecord().getBytes();
        e eVar = new e();
        eVar.a(scanResult.getRssi());
        eVar.a(scanResult.getDevice());
        eVar.a(bytes);
        eVar.a("" + System.currentTimeMillis());
        d dVarA = a(bytes, eVar);
        if (dVarA != null) {
            dVarA.a(aVar);
            this.f4420c.put(Long.valueOf(System.currentTimeMillis()), dVarA);
        }
    }

    public BDLocation b() {
        return this.g;
    }
}
