package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import com.bykv.vk.component.ttvideo.player.C;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f4459a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4460b;
    private BluetoothAdapter e;
    private boolean f;
    private c g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4461c = false;
    private boolean d = false;
    private boolean h = false;
    private String i = null;
    private String j = null;
    private int k = -1;
    private int l = -1;
    private long m = -1;
    private ConcurrentMap<String, ScanResult> n = new ConcurrentHashMap();
    private Object o = null;
    private long p = 0;
    private boolean q = false;
    private long r = -1;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f4464c;

        public a(String str, int i, long j) {
            this.f4462a = str;
            this.f4463b = i;
            this.f4464c = j / C.MICROS_PER_SECOND;
        }

        public String toString() {
            return this.f4462a.toUpperCase() + ";" + this.f4463b + ";" + this.f4464c;
        }
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4467c;
        public String d;
        public String e;

        public b(String str, int i, int i2, int i3, String str2) {
            this.f4465a = Integer.toHexString(i);
            this.f4466b = Integer.toHexString(i2);
            this.f4467c = i3;
            this.d = str;
            this.e = str2;
        }

        public String toString() {
            return this.d + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4465a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4466b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f4467c;
        }
    }

    public interface c {
        void a(boolean z, String str, String str2, String str3);
    }

    class d implements Comparator<b> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.f4467c - bVar2.f4467c;
        }
    }

    class e implements Comparator<a> {
        e() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar2.f4463b - aVar.f4463b;
        }
    }

    @TargetApi(21)
    public f(Context context) {
        this.f = false;
        this.f4460b = context;
        if (this.e == null) {
            try {
                this.e = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
                this.f = this.f4460b.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private b a(String str, int i, int i2, int i3, String str2, com.baidu.location.indoor.b bVar) {
        int i4;
        int i5;
        String str3;
        String[] strArrB;
        if (bVar == null) {
            return null;
        }
        if (com.baidu.location.b.c.a().dl != 1 || (strArrB = bVar.b()) == null || strArrB.length <= 0) {
            i4 = i;
            i5 = i2;
            str3 = str2;
        } else {
            int i6 = i;
            int i7 = i2;
            String upperCase = str2;
            for (String str4 : strArrB) {
                if (str.equalsIgnoreCase(str4)) {
                    String[] strArrA = g.a(i6, i7, upperCase);
                    try {
                        if (strArrA.length >= 3) {
                            i6 = Integer.parseInt(strArrA[0]);
                            i7 = Integer.parseInt(strArrA[1]);
                            upperCase = strArrA[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            i4 = i6;
            i5 = i7;
            str3 = upperCase;
        }
        return new b(str, i4, i5, i3, str3);
    }

    private String a(List<a> list, int i) {
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new e());
        sb.append(list.get(0).toString());
        for (int i2 = 1; i2 < list.size() && i2 < i; i2++) {
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(list.get(i2).toString());
        }
        this.k = list.size();
        return sb.toString();
    }

    public static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f4459a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        String str = new String(cArr);
        try {
            return str.toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }

    @TargetApi(21)
    private void a(ConcurrentMap<String, ScanResult> concurrentMap) {
        byte[] bArr;
        ArrayList<ScanResult> arrayList = new ArrayList(concurrentMap.values());
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ScanResult scanResult : arrayList) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            if (bytes.length >= 26) {
                b bVarA = a(bytes, scanResult.getRssi(), scanResult.getDevice().getAddress().replaceAll(Constants.COLON_SEPARATOR, ""));
                if (bVarA != null) {
                    arrayList4.add(bVarA);
                    bArr = bytes;
                    arrayList3.add(new a(bVarA.e, scanResult.getRssi(), scanResult.getTimestampNanos()));
                } else {
                    bArr = bytes;
                }
                String strA = a(Arrays.copyOfRange(bArr, 9, 25));
                arrayList2.add(strA);
                map.put(strA, scanResult.getDevice().getName());
                map2.put(strA, a(Arrays.copyOfRange(bArr, 0, 9)));
                if (map3.get(strA) == null) {
                    map3.put(strA, 0);
                }
                map3.put(strA, Integer.valueOf(((Integer) map3.get(strA)).intValue() + 1));
            }
        }
        String str = null;
        int iIntValue = 0;
        for (String str2 : map3.keySet()) {
            if (((Integer) map3.get(str2)).intValue() > iIntValue) {
                iIntValue = ((Integer) map3.get(str2)).intValue();
                str = str2;
            }
        }
        boolean z = iIntValue > 3;
        c cVar = this.g;
        if (cVar != null && this.f4461c) {
            cVar.a(z, str, (String) map.get(str), (String) map2.get(str));
            this.f4461c = false;
        }
        if (arrayList3.size() > 2) {
            this.i = a(arrayList3, 32);
            this.j = b(arrayList4, 32);
        } else {
            this.i = "";
            this.j = "";
        }
        if (this.h && com.baidu.location.indoor.c.a().b() != null && h() && !this.q && i()) {
            g();
        }
    }

    private String b(List<b> list, int i) {
        if (list == null || list.size() <= 0) {
            this.l = 0;
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Collections.sort(list, new d());
        sb.append(list.get(0).toString());
        for (int i2 = 1; i2 < list.size() && i2 < i; i2++) {
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(list.get(i2).toString());
        }
        this.l = list.size();
        return sb.toString();
    }

    private void g() {
        a();
    }

    private boolean h() {
        return System.currentTimeMillis() - this.m > PushUIConfig.dismissTime;
    }

    private boolean i() {
        return System.currentTimeMillis() - this.r > PushUIConfig.dismissTime;
    }

    private void j() {
        this.i = "";
        this.j = "";
        this.l = -1;
        this.k = -1;
        this.m = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean k() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.io.File r1 = new java.io.File
            android.content.Context r2 = r7.f4460b
            java.io.File r2 = r2.getCacheDir()
            java.lang.String r3 = "ibct"
            r1.<init>(r2, r3)
            boolean r2 = r1.exists()
            r3 = 0
            if (r2 != 0) goto L17
            return r3
        L17:
            r2 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L40
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Exception -> L40
            r5.<init>(r1)     // Catch: java.lang.Exception -> L40
            r4.<init>(r5)     // Catch: java.lang.Exception -> L40
            r1 = r2
            r2 = r0
        L24:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.Exception -> L3e
            if (r1 == 0) goto L3a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e
            r5.<init>()     // Catch: java.lang.Exception -> L3e
            r5.append(r2)     // Catch: java.lang.Exception -> L3e
            r5.append(r1)     // Catch: java.lang.Exception -> L3e
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Exception -> L3e
            goto L24
        L3a:
            r4.close()     // Catch: java.lang.Exception -> L40
            goto L48
        L3e:
            r2 = move-exception
            goto L44
        L40:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r6
        L44:
            r2.printStackTrace()
            r2 = r1
        L48:
            if (r2 == 0) goto L6b
            java.lang.String r1 = r2.trim()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L55
            goto L6b
        L55:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L6b
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L6b
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6b
            long r4 = r4 - r0
            r0 = 259200(0x3f480, double:1.28062E-318)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L6b
            r0 = 1
            return r0
        L6b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.f.k():boolean");
    }

    private void l() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f4460b.getCacheDir(), "ibct"));
            fileWriter.write(System.currentTimeMillis() + "");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    public b a(byte[] bArr, int i, String str) {
        com.baidu.location.indoor.b bVarB;
        int i2;
        boolean z;
        int i3 = -i;
        if (str == null || i3 < 0 || (bVarB = com.baidu.location.indoor.c.a().b()) == null) {
            return null;
        }
        int i4 = 2;
        while (true) {
            if (i4 > 5) {
                z = false;
                break;
            }
            byte b2 = bArr[i4 + 2];
            if ((b2 & 255) == 2 && (bArr[i4 + 3] & 255) == 21) {
                z = true;
                break;
            }
            byte b3 = bArr[i4];
            if (((b3 & 255) != 45 || (bArr[i4 + 1] & 255) != 36 || (b2 & 255) != 191 || (bArr[i4 + 3] & 255) != 22) && (b3 & 255) == 173 && (bArr[i4 + 1] & 255) == 119 && (b2 & 255) == 0) {
                byte b4 = bArr[i4 + 3];
            }
            i4++;
        }
        if (!z) {
            return null;
        }
        String strA = a(Arrays.copyOfRange(bArr, 9, 25));
        String[] strArrC = bVarB.c();
        if (strArrC != null && strArrC.length > 0) {
            for (String str2 : strArrC) {
                if (strA.equalsIgnoreCase(str2)) {
                    return a(strA, ((bArr[i4 + 20] & 255) * 256) + (bArr[i4 + 21] & 255), ((bArr[i4 + 22] & 255) * 256) + (bArr[i4 + 23] & 255), i3, str, bVarB);
                }
            }
        }
        return null;
    }

    public boolean a() {
        BluetoothAdapter bluetoothAdapter = this.e;
        if (bluetoothAdapter != null && this.f) {
            try {
                return bluetoothAdapter.isEnabled();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public boolean a(c cVar) {
        if (this.f4461c || this.d) {
            return false;
        }
        this.d = true;
        if (!a() || k()) {
            return false;
        }
        l();
        this.g = cVar;
        return true;
    }

    public void b() {
        this.d = false;
        this.f4461c = false;
        this.q = false;
        this.r = -1L;
    }

    @TargetApi(21)
    public void c() {
        if (this.h) {
            try {
                BluetoothLeScanner bluetoothLeScanner = this.e.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    bluetoothLeScanner.stopScan((ScanCallback) this.o);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.h = false;
            this.q = false;
            this.r = -1L;
            j();
        }
    }

    public String d() {
        a(this.n);
        return this.i;
    }

    public long e() {
        return this.m;
    }

    public boolean f() {
        return System.currentTimeMillis() - this.m <= 20000;
    }
}
