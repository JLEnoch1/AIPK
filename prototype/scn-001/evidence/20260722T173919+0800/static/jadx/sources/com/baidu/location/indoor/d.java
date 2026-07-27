package com.baidu.location.indoor;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f4447c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static d d = null;
    private Context g;
    private BluetoothAdapter h;
    private String k;
    private String o;
    private int p;
    private int q;
    private String r;
    private ConcurrentMap<String, ScanResult> e = new ConcurrentHashMap();
    private ConcurrentMap<String, List<ScanResult>> f = new ConcurrentHashMap();
    private volatile int i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f4448a = false;
    private volatile boolean j = false;
    private long l = -1;
    private long m = -1;
    private Object n = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4449b = -1;
    private long s = 0;
    private long t = -1;
    private long u = 0;

    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4456c;
        private String d;
        private int e;
        private int f;
        private int g;
        private long h;

        public a(String str, String str2, int i, long j) {
            this.f4455b = str;
            this.f4456c = str2;
            this.g = -i;
            this.h = j / C.MICROS_PER_SECOND;
        }

        public String a() {
            return this.f4455b.toUpperCase() + ";" + this.g + ";" + this.h;
        }

        public void a(int i) {
            this.e = i;
        }

        public void a(String str) {
            this.d = str;
        }

        public String b() {
            return this.e + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f + Constants.ACCEPT_TIME_SEPARATOR_SP + this.g;
        }

        public void b(int i) {
            this.f = i;
        }

        public void b(String str) {
            this.f4455b = str;
        }

        public String toString() {
            return this.f4456c + ";" + this.f4455b + ";" + this.d + ";" + this.e + ";" + this.f + ";" + this.g + ";" + this.h;
        }
    }

    class b implements Comparator<a> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return aVar.g - aVar2.g;
        }
    }

    private d() {
    }

    @TargetApi(21)
    private a a(ScanResult scanResult) {
        boolean z;
        if (TextUtils.isEmpty(scanResult.getDevice().getAddress()) || scanResult.getRssi() > 0) {
            return null;
        }
        String strReplaceAll = scanResult.getDevice().getAddress().replaceAll(Constants.COLON_SEPARATOR, "");
        a aVar = new a(strReplaceAll, scanResult.getDevice().getName(), scanResult.getRssi(), scanResult.getTimestampNanos());
        if (scanResult.getScanRecord() != null) {
            byte[] bytes = scanResult.getScanRecord().getBytes();
            int i = 2;
            while (true) {
                if (i > 5) {
                    z = false;
                    break;
                }
                byte b2 = bytes[i + 2];
                if ((b2 & 255) == 2 && (bytes[i + 3] & 255) == 21) {
                    z = true;
                    break;
                }
                byte b3 = bytes[i];
                if (((b3 & 255) != 45 || (bytes[i + 1] & 255) != 36 || (b2 & 255) != 191 || (bytes[i + 3] & 255) != 22) && (b3 & 255) == 173 && (bytes[i + 1] & 255) == 119 && (b2 & 255) == 0) {
                    byte b4 = bytes[i + 3];
                }
                i++;
            }
            if (!z) {
                return aVar;
            }
            int i2 = ((bytes[i + 20] & 255) * 256) + (bytes[i + 21] & 255);
            int i3 = ((bytes[i + 22] & 255) * 256) + (bytes[i + 23] & 255);
            if (bytes.length > 26) {
                a(aVar, a(Arrays.copyOfRange(bytes, 9, 25)), i2, i3, strReplaceAll);
            }
        }
        return aVar;
    }

    private a a(a aVar, String str, int i, int i2, String str2) {
        String[] strArrB;
        com.baidu.location.indoor.b bVarB = c.a().b();
        if (com.baidu.location.b.c.a().dl == 1 && bVarB != null && (strArrB = bVarB.b()) != null && strArrB.length > 0) {
            for (String str3 : strArrB) {
                if (str.equalsIgnoreCase(str3)) {
                    String[] strArrA = g.a(i, i2, str2);
                    try {
                        if (strArrA.length >= 3) {
                            i = Integer.parseInt(strArrA[0]);
                            i2 = Integer.parseInt(strArrA[1]);
                            str2 = strArrA[2].toUpperCase();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        aVar.a(str);
        aVar.a(i);
        aVar.b(i2);
        aVar.b(str2);
        return aVar;
    }

    public static synchronized d a() {
        if (d == null) {
            d = new d();
        }
        return d;
    }

    private static String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f4447c;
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

    private boolean f() {
        boolean z;
        BluetoothAdapter bluetoothAdapter;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!this.g.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            if (!this.g.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
                z = false;
            }
            bluetoothAdapter = this.h;
            if (bluetoothAdapter != null && z) {
                try {
                    return bluetoothAdapter.isEnabled();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return false;
        }
        z = true;
        bluetoothAdapter = this.h;
        if (bluetoothAdapter != null) {
            return bluetoothAdapter.isEnabled();
        }
        return false;
    }

    @TargetApi(21)
    private void g() {
        if (this.h == null) {
            return;
        }
        try {
            this.n = new ScanCallback() { // from class: com.baidu.location.indoor.d.1
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int i, ScanResult scanResult) {
                    long jElapsedRealtimeNanos;
                    boolean z;
                    Map<String, com.baidu.location.indoor.a.a> mapF;
                    if (d.this.e == null || scanResult.getDevice() == null || TextUtils.isEmpty(scanResult.getDevice().getAddress())) {
                        return;
                    }
                    d.this.f4449b = System.currentTimeMillis();
                    d.this.e.put(scanResult.getDevice().getAddress(), scanResult);
                    long jCurrentTimeMillis = System.currentTimeMillis() - d.this.s;
                    if (jCurrentTimeMillis > 800 || jCurrentTimeMillis < -100) {
                        d.this.e.values().size();
                        d.this.s = System.currentTimeMillis();
                        long timestampNanos = scanResult.getTimestampNanos() / C.MICROS_PER_SECOND;
                        try {
                            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / C.MICROS_PER_SECOND;
                        } catch (Error unused) {
                            jElapsedRealtimeNanos = 0;
                        }
                        Iterator it = d.this.e.entrySet().iterator();
                        while (it.hasNext()) {
                            ScanResult scanResult2 = (ScanResult) ((Map.Entry) it.next()).getValue();
                            if (timestampNanos - (scanResult2.getTimestampNanos() / C.MICROS_PER_SECOND) > 2500) {
                                it.remove();
                                z = true;
                            } else {
                                z = false;
                            }
                            if (jElapsedRealtimeNanos != 0 && !z && jElapsedRealtimeNanos - (scanResult2.getTimestampNanos() / C.MICROS_PER_SECOND) > 2500) {
                                it.remove();
                            }
                        }
                        d.this.e.values().size();
                        d.this.j();
                    }
                    com.baidu.location.indoor.b bVarB = c.a().b();
                    if (bVarB == null || bVarB.e() != 1 || bVarB.f() == null || (mapF = bVarB.f()) == null || mapF.isEmpty()) {
                        return;
                    }
                    String lowerCase = scanResult.getDevice().getAddress().replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase();
                    if (mapF.containsKey(lowerCase)) {
                        com.baidu.location.indoor.a.b.a().a(mapF.get(lowerCase), scanResult);
                    }
                }
            };
            this.h.getBluetoothLeScanner().startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), (ScanCallback) this.n);
            this.f4448a = true;
            if (c.a().b() != null || com.baidu.location.g.a.a() == null) {
                return;
            }
            com.baidu.location.g.a.a().postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.2
                @Override // java.lang.Runnable
                public void run() {
                    d.this.c();
                }
            }, com.baidu.location.h.i.aQ * 1000);
        } catch (Exception unused) {
        }
    }

    private void h() {
        this.e.clear();
        this.o = "";
        this.p = -1;
        this.q = -1;
        this.r = "";
        this.k = "";
        this.f4449b = -1L;
    }

    private void i() {
        if (System.currentTimeMillis() - this.u <= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT || c.a().b() == null) {
            return;
        }
        this.u = System.currentTimeMillis();
        Handler handlerA = com.baidu.location.g.a.a();
        if (handlerA != null) {
            handlerA.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.3
                @Override // java.lang.Runnable
                public void run() {
                    d.this.c();
                }
            }, 1000L);
            handlerA.postDelayed(new Runnable() { // from class: com.baidu.location.indoor.d.4
                @Override // java.lang.Runnable
                public void run() {
                    d.this.b();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ConcurrentMap<String, ScanResult> concurrentMap = this.e;
        if (concurrentMap == null || concurrentMap.values().size() <= 0) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList(this.e.values());
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            com.baidu.location.indoor.b bVarB = c.a().b();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVarA = a((ScanResult) it.next());
                if (aVarA != null) {
                    arrayList2.add(aVarA);
                }
            }
            if (arrayList2.size() > 0) {
                Collections.sort(arrayList2, new b());
                sb.append(((a) arrayList2.get(0)).toString());
                for (int i = 1; i < arrayList2.size(); i++) {
                    sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb.append(((a) arrayList2.get(i)).toString());
                }
                if (bVarB != null) {
                    int size = arrayList2.size();
                    if (size > bVarB.a()) {
                        size = bVarB.a();
                    }
                    this.p = size;
                    for (int i2 = 0; i2 < size; i2++) {
                        a aVar = (a) arrayList2.get(i2);
                        String[] strArrC = bVarB.c();
                        if (!TextUtils.isEmpty(aVar.d) && strArrC != null) {
                            for (String str : strArrC) {
                                if (aVar.d.equalsIgnoreCase(str)) {
                                    sb2.append(((a) arrayList2.get(i2)).a());
                                    sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                    sb3.append(((a) arrayList2.get(i2)).b());
                                    sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                }
                            }
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(sb2) || TextUtils.isEmpty(sb2.toString())) {
                this.o = "";
            } else {
                this.o = sb2.toString();
            }
            if (TextUtils.isEmpty(sb3) || TextUtils.isEmpty(sb3.toString())) {
                this.r = "";
            } else {
                this.r = sb3.toString();
            }
            this.k = sb.toString();
            this.l = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    private boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f4449b;
        long j2 = jCurrentTimeMillis - j;
        if (j2 > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && j > 100000 && this.f4448a) {
            i();
        }
        return Math.abs(j2) <= PushUIConfig.dismissTime && Math.abs(jCurrentTimeMillis - this.l) <= PushUIConfig.dismissTime;
    }

    public synchronized void b() {
        if (f()) {
            if (!this.f4448a) {
                g();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[Catch: all -> 0x004b, TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x000b, B:11:0x0011, B:15:0x0023, B:17:0x0032, B:18:0x0046, B:14:0x0020), top: B:26:0x0001, inners: #0 }] */
    @android.annotation.TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void c() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.f4448a     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L7
            monitor-exit(r4)
            return
        L7:
            android.bluetooth.BluetoothAdapter r0 = r4.h     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            if (r0 == 0) goto L23
            android.bluetooth.le.BluetoothLeScanner r0 = r0.getBluetoothLeScanner()     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            if (r0 == 0) goto L23
            android.bluetooth.BluetoothAdapter r0 = r4.h     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            android.bluetooth.le.BluetoothLeScanner r0 = r0.getBluetoothLeScanner()     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            java.lang.Object r1 = r4.n     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            android.bluetooth.le.ScanCallback r1 = (android.bluetooth.le.ScanCallback) r1     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            r0.stopScan(r1)     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L4b
            goto L23
        L1f:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L4b
        L23:
            r0 = 0
            r4.i = r0     // Catch: java.lang.Throwable -> L4b
            r4.f4448a = r0     // Catch: java.lang.Throwable -> L4b
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L4b
            r4.t = r1     // Catch: java.lang.Throwable -> L4b
            android.content.Context r1 = r4.g     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L46
            java.lang.String r2 = "BluetoothManager"
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r2, r0)     // Catch: java.lang.Throwable -> L4b
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "lastStopScanBluetoothTime"
            long r2 = r4.t     // Catch: java.lang.Throwable -> L4b
            r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L4b
            r0.apply()     // Catch: java.lang.Throwable -> L4b
        L46:
            r4.h()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r4)
            return
        L4b:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.d.c():void");
    }

    public int d() {
        return this.q;
    }

    public synchronized String e() {
        if (!k() || TextUtils.isEmpty(this.r)) {
            return null;
        }
        return this.r;
    }
}
