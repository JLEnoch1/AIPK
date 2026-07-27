package com.baidu.location.f.a;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Log;
import com.baidu.location.f.g;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.baidu.location.f.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f4279b;
    private static Class<?> v;
    private C0071a s;
    private b t;
    private c u;
    private Context w;
    private int e = 30;
    private int f = 100;
    private float g = 0.2f;
    private boolean h = true;
    private boolean i = false;
    private TelephonyManager j = null;
    private TelephonyManager k = null;
    private TelephonyManager l = null;
    private SubscriptionManager m = null;
    private com.baidu.location.f.a n = new com.baidu.location.f.a();
    private com.baidu.location.f.a o = null;
    private List<com.baidu.location.f.a> p = null;
    private Executor q = null;
    private d r = null;
    private boolean x = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4280a = 0;
    private boolean y = false;
    private long z = 0;
    private long A = 0;
    private boolean B = false;
    private boolean C = true;
    private boolean D = false;
    private Handler E = null;
    private int F = -1;
    private int G = -1;
    private final Object H = new Object();

    /* JADX INFO: renamed from: com.baidu.location.f.a.a$a, reason: collision with other inner class name */
    private class C0071a extends TelephonyManager.CellInfoCallback {
        private C0071a() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            if (!com.baidu.location.f.b.a.d || g.h().a(list)) {
                a.this.i();
            }
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("cell onError = " + i);
            }
        }
    }

    private class b extends TelephonyManager.CellInfoCallback {
        private b() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            boolean z = com.baidu.location.f.b.a.f4293c;
            if (z && com.baidu.location.f.b.a.d) {
                g.h().a("onCellInfo");
            }
            if (list == null) {
                return;
            }
            boolean z2 = com.baidu.location.f.b.a.d;
            if (!z2 || g.h().a(list)) {
                if (z && z2) {
                    g.h().a("request sim1 cellInfo");
                }
                if (a.this.B) {
                    a.this.C = !r4.C;
                }
                if (!a.this.B || a.this.C) {
                    a.this.i();
                }
            }
        }
    }

    private class c extends TelephonyManager.CellInfoCallback {
        private c() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            boolean z = com.baidu.location.f.b.a.d;
            if (!z || g.h().a(list)) {
                if (com.baidu.location.f.b.a.f4293c && z) {
                    g.h().a("request sim2 cellInfo");
                }
                if (a.this.B) {
                    a.this.C = !r3.C;
                }
                if (!a.this.B || a.this.C) {
                    a.this.i();
                }
            }
        }
    }

    private class d extends PhoneStateListener {
        public d() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
            if (list == null) {
                return;
            }
            a.this.E.post(new Runnable() { // from class: com.baidu.location.f.a.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                            g.h().a("cell received cellinfo change");
                        }
                        a.this.f();
                    } catch (Exception e) {
                        if (com.baidu.location.f.b.a.f4293c) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            com.baidu.location.f.a aVar;
            int cdmaDbm;
            if (a.this.n != null) {
                if (a.this.n.i != 'g') {
                    if (a.this.n.i == 'c') {
                        aVar = a.this.n;
                        cdmaDbm = signalStrength.getCdmaDbm();
                    }
                    if (com.baidu.location.f.b.a.f4293c || !com.baidu.location.f.b.a.d) {
                    }
                    g.h().a("cell strength===== cell singal strength changed : " + a.this.n.h);
                    return;
                }
                aVar = a.this.n;
                cdmaDbm = signalStrength.getGsmSignalStrength();
                aVar.h = cdmaDbm;
                if (com.baidu.location.f.b.a.f4293c) {
                }
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f4287a = new a();
    }

    private static int a(CellIdentityNr cellIdentityNr) {
        try {
            int iA = com.baidu.location.f.b.b.a(cellIdentityNr, "getHwTac");
            if (!com.baidu.location.f.b.a.f4293c || !com.baidu.location.f.b.a.d) {
                return iA;
            }
            g.h().a(" get hw tac = " + iA);
            return iA;
        } catch (Throwable th) {
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a(" get hw tac exception !" + th);
            }
            return -1;
        }
    }

    private int a(String str) {
        if (str == null || !str.contains("cl_s2")) {
            return -1;
        }
        try {
            Matcher matcher = Pattern.compile("cl_s2=[0-9]{1,}").matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group();
            return Integer.parseInt(strGroup.substring(strGroup.indexOf("cl_s2=") + 6, strGroup.length()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static a a() {
        return e.f4287a;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.baidu.location.f.a a(android.telephony.CellInfo r18, com.baidu.location.f.a r19, android.telephony.TelephonyManager r20) {
        /*
            Method dump skipped, instruction units count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.a(android.telephony.CellInfo, com.baidu.location.f.a, android.telephony.TelephonyManager):com.baidu.location.f.a");
    }

    private com.baidu.location.f.a a(CellLocation cellLocation) {
        return a(cellLocation, false);
    }

    private com.baidu.location.f.a a(CellLocation cellLocation, boolean z) {
        int iIntValue;
        if (cellLocation == null || this.j == null) {
            return null;
        }
        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
            g.h().a("set cell info..");
        }
        com.baidu.location.f.a aVar = new com.baidu.location.f.a();
        aVar.l = 1;
        if (z) {
            aVar.p = true;
        }
        aVar.g = System.currentTimeMillis();
        try {
            String networkOperator = this.j.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() > 0) {
                if (networkOperator.length() >= 3) {
                    iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                    aVar.f4278c = iIntValue < 0 ? this.n.f4278c : iIntValue;
                } else {
                    iIntValue = -1;
                }
                String strSubstring = networkOperator.substring(3);
                if (strSubstring != null) {
                    char[] charArray = strSubstring.toCharArray();
                    int i = 0;
                    while (i < charArray.length && Character.isDigit(charArray[i])) {
                        i++;
                    }
                    iIntValue = Integer.valueOf(strSubstring.substring(0, i)).intValue();
                }
                if (iIntValue < 0) {
                    iIntValue = this.n.d;
                }
                aVar.d = iIntValue;
            }
            this.f4280a = this.j.getSimState();
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("sim state:" + this.f4280a);
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.f4293c) {
                e2.printStackTrace();
            }
            f4279b = 1;
        }
        if (cellLocation instanceof GsmCellLocation) {
            aVar.f4276a = ((GsmCellLocation) cellLocation).getLac();
            aVar.f4277b = r10.getCid();
            aVar.i = 'g';
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("bslocation mNetworkType = 'g'");
            }
        } else if (cellLocation instanceof CdmaCellLocation) {
            aVar.i = 'c';
            boolean z2 = com.baidu.location.f.b.a.f4293c;
            if (z2 && com.baidu.location.f.b.a.d) {
                g.h().a("bslocation mNetworkType = 'c'");
            }
            if (v == null) {
                try {
                    v = Class.forName("android.telephony.cdma.CdmaCellLocation");
                } catch (Exception unused) {
                    v = null;
                    return aVar;
                }
            }
            Class<?> cls = v;
            if (cls != null && cls.isInstance(cellLocation)) {
                try {
                    int systemId = ((CdmaCellLocation) cellLocation).getSystemId();
                    if (systemId < 0) {
                        systemId = this.n.d;
                    }
                    aVar.d = systemId;
                    aVar.f4277b = ((CdmaCellLocation) cellLocation).getBaseStationId();
                    aVar.f4276a = ((CdmaCellLocation) cellLocation).getNetworkId();
                    int baseStationLatitude = ((CdmaCellLocation) cellLocation).getBaseStationLatitude();
                    if (z2 && com.baidu.location.f.b.a.d) {
                        g.h().a("bslocation lat " + (((double) baseStationLatitude) / 14400.0d));
                    }
                    if (baseStationLatitude < Integer.MAX_VALUE) {
                        aVar.e = baseStationLatitude;
                    }
                    int baseStationLongitude = ((CdmaCellLocation) cellLocation).getBaseStationLongitude();
                    if (z2 && com.baidu.location.f.b.a.d) {
                        g.h().a("bslocation lon" + (((double) baseStationLongitude) / 14400.0d));
                    }
                    if (baseStationLongitude < Integer.MAX_VALUE) {
                        aVar.f = baseStationLongitude;
                    }
                } catch (Exception e3) {
                    if (com.baidu.location.f.b.a.f4293c) {
                        e3.printStackTrace();
                    }
                    f4279b = 3;
                    return aVar;
                }
            }
        }
        g(aVar);
        return aVar;
    }

    private static int b(String str) {
        if (str == null || !str.contains("mNrTac")) {
            return -1;
        }
        Matcher matcher = Pattern.compile("mNrTac=(.+?)\\}").matcher(str.replace(" ", ""));
        while (true) {
            int i = -1;
            while (matcher.find()) {
                if (matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                        g.h().a(" pasrse mnrtac = " + strGroup);
                    }
                    try {
                        i = Integer.parseInt(strGroup);
                    } catch (Throwable th) {
                        if (com.baidu.location.f.b.a.f4293c) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            return i;
        }
    }

    private static int d(int i) {
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f3  */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String d(com.baidu.location.f.a r11) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.d(com.baidu.location.f.a):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0 A[Catch: Exception -> 0x0109, TryCatch #2 {Exception -> 0x0109, blocks: (B:6:0x0010, B:8:0x0014, B:9:0x0020, B:11:0x0030, B:13:0x0033, B:16:0x0039, B:18:0x003c, B:19:0x003e, B:21:0x0044, B:23:0x004a, B:25:0x004f, B:27:0x0053, B:29:0x0057, B:30:0x008b, B:32:0x0092, B:34:0x0096, B:35:0x009c, B:39:0x00ac, B:41:0x00b0, B:42:0x00b7, B:44:0x00bb, B:46:0x00bf, B:48:0x00c8, B:50:0x00ce, B:52:0x00d2, B:53:0x00d8, B:57:0x00e8, B:59:0x00ec, B:60:0x00f3, B:62:0x00f7, B:64:0x00fb, B:66:0x0104, B:54:0x00db, B:56:0x00df, B:65:0x0102, B:36:0x009f, B:38:0x00a3, B:47:0x00c6, B:24:0x004d), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec A[Catch: Exception -> 0x0109, TryCatch #2 {Exception -> 0x0109, blocks: (B:6:0x0010, B:8:0x0014, B:9:0x0020, B:11:0x0030, B:13:0x0033, B:16:0x0039, B:18:0x003c, B:19:0x003e, B:21:0x0044, B:23:0x004a, B:25:0x004f, B:27:0x0053, B:29:0x0057, B:30:0x008b, B:32:0x0092, B:34:0x0096, B:35:0x009c, B:39:0x00ac, B:41:0x00b0, B:42:0x00b7, B:44:0x00bb, B:46:0x00bf, B:48:0x00c8, B:50:0x00ce, B:52:0x00d2, B:53:0x00d8, B:57:0x00e8, B:59:0x00ec, B:60:0x00f3, B:62:0x00f7, B:64:0x00fb, B:66:0x0104, B:54:0x00db, B:56:0x00df, B:65:0x0102, B:36:0x009f, B:38:0x00a3, B:47:0x00c6, B:24:0x004d), top: B:98:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.d():void");
    }

    private String e(com.baidu.location.f.a aVar) {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(aVar.i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(aVar.f4278c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.f4276a), Long.valueOf(aVar.f4277b), Integer.valueOf(aVar.h), Integer.valueOf(aVar.k), Long.valueOf(aVar.g)));
        if (aVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(aVar.j);
        }
        if (aVar.o != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(aVar.o);
        }
        return stringBuffer.toString();
    }

    private void e() {
        if (this.s == null) {
            this.s = new C0071a();
        }
        Executor executor = this.q;
        if (executor != null) {
            this.j.requestCellInfoUpdate(executor, this.s);
        }
    }

    private String f(com.baidu.location.f.a aVar) {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(aVar.f4278c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.f4276a), Long.valueOf(aVar.f4277b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f() {
        CellLocation cellLocation;
        com.baidu.location.f.a aVarA = a(this.n, this.j);
        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d && aVarA != null) {
            g.h().a("new cell api = " + f(aVarA));
        }
        if (aVarA != null) {
            g(aVarA);
        }
        if (Build.VERSION.SDK_INT <= 28 && (aVarA == null || !aVarA.b())) {
            try {
                cellLocation = this.j.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            com.baidu.location.f.a aVarA2 = cellLocation != null ? a(cellLocation) : null;
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d && aVarA2 != null) {
                g.h().a(" old cell api = " + f(aVarA2));
            }
        }
    }

    private void g() {
        char c2;
        long j;
        com.baidu.location.f.e eVarH;
        String str;
        String strA = com.baidu.location.f.b.b.a(this.w);
        if (strA == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        if (file.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(0L);
                long j2 = randomAccessFile.readLong();
                if (System.currentTimeMillis() - j2 > 60000) {
                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                        g.h().a("cellbuffer System.currentTimeMillis() - time > 1 *60 *1000" + j2);
                    }
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
                randomAccessFile.readInt();
                for (int i = 0; i < 3; i++) {
                    long j3 = randomAccessFile.readLong();
                    int i2 = randomAccessFile.readInt();
                    int i3 = randomAccessFile.readInt();
                    int i4 = randomAccessFile.readInt();
                    long j4 = randomAccessFile.readLong();
                    int i5 = randomAccessFile.readInt();
                    boolean z = com.baidu.location.f.b.a.f4293c;
                    if (z && com.baidu.location.f.b.a.d) {
                        g.h().a("cellbuffer cell info = " + j3 + " " + i2 + " " + i3 + " " + i4 + " " + j4 + " " + i5);
                    }
                    char c3 = i5 == 1 ? 'g' : (char) 0;
                    if (i5 == 2) {
                        j = 0;
                        c2 = 'c';
                    } else {
                        c2 = c3;
                        j = 0;
                    }
                    if (j3 != j) {
                        com.baidu.location.f.a aVar = new com.baidu.location.f.a(i4, j4, i2, i3, 0, c2, -1);
                        aVar.g = j3;
                        if (aVar.b()) {
                            this.D = true;
                            this.p.add(aVar);
                        }
                        if (z && com.baidu.location.f.b.a.d) {
                            eVarH = g.h();
                            str = "loc cell " + b(aVar);
                            eVarH.a(str);
                        }
                    } else if (z && com.baidu.location.f.b.a.d) {
                        eVarH = g.h();
                        str = "loc cell time1 == 0";
                        eVarH.a(str);
                    }
                }
                randomAccessFile.close();
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e2.printStackTrace();
                }
                file.delete();
            }
        }
    }

    private void g(com.baidu.location.f.a aVar) {
        com.baidu.location.f.a aVar2;
        com.baidu.location.f.a aVar3 = this.n;
        if (aVar.b() && ((aVar2 = this.n) == null || !aVar2.a(aVar) || a(this.n, aVar))) {
            this.n = aVar;
        }
        if (aVar.b()) {
            if (aVar3 == null || !aVar3.a(aVar)) {
                if (!aVar.b()) {
                    List<com.baidu.location.f.a> list = this.p;
                    if (list != null) {
                        list.clear();
                        return;
                    }
                    return;
                }
                int size = this.p.size();
                com.baidu.location.f.a aVar4 = size == 0 ? null : this.p.get(size - 1);
                if (aVar4 != null) {
                    long j = aVar4.f4277b;
                    com.baidu.location.f.a aVar5 = this.n;
                    if (j == aVar5.f4277b && aVar4.f4276a == aVar5.f4276a) {
                        return;
                    }
                }
                this.p.add(this.n);
                if (this.p.size() > 3) {
                    this.p.remove(0);
                }
                if (this.i) {
                    h();
                }
                this.D = false;
            }
        }
    }

    private void h() {
        List<com.baidu.location.f.a> list = this.p;
        if (list == null && this.o == null) {
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("cellbuffer mTrackList == null");
                return;
            }
            return;
        }
        if (list == null && this.o != null) {
            LinkedList linkedList = new LinkedList();
            this.p = linkedList;
            linkedList.add(this.o);
        }
        String strA = com.baidu.location.f.b.b.a(this.w);
        if (strA == null || this.p == null) {
            return;
        }
        File file = new File(strA + File.separator + "lcvif2.dat");
        int size = this.p.size();
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.writeLong(this.p.get(size - 1).g);
            randomAccessFile.writeInt(size);
            for (int i = 0; i < 3 - size; i++) {
                randomAccessFile.writeLong(0L);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeInt(-1);
                randomAccessFile.writeLong(-1L);
                randomAccessFile.writeInt(2);
            }
            for (int i2 = 0; i2 < size; i2++) {
                randomAccessFile.writeLong(this.p.get(i2).g);
                randomAccessFile.writeInt(this.p.get(i2).f4278c);
                randomAccessFile.writeInt(this.p.get(i2).d);
                randomAccessFile.writeInt(this.p.get(i2).f4276a);
                randomAccessFile.writeLong(this.p.get(i2).f4277b);
                if (this.p.get(i2).i == 'g') {
                    randomAccessFile.writeInt(1);
                } else if (this.p.get(i2).i == 'c') {
                    randomAccessFile.writeInt(2);
                } else {
                    randomAccessFile.writeInt(3);
                }
            }
            randomAccessFile.close();
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.f4293c) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.E.post(new Runnable() { // from class: com.baidu.location.f.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f();
                    synchronized (a.this.H) {
                        a.this.H.notifyAll();
                        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                            g.h().a("update mCellInfo completed");
                        }
                    }
                } catch (Exception e2) {
                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                        g.h().a("handleCellInfo error = " + e2);
                    }
                }
            }
        });
    }

    public com.baidu.location.f.a a(com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        if (Integer.valueOf(Build.VERSION.SDK_INT).intValue() < 17) {
            return null;
        }
        try {
            this.f4280a = telephonyManager.getSimState();
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null || allCellInfo.size() <= 0) {
                if (!com.baidu.location.f.b.a.f4293c || !com.baidu.location.f.b.a.d) {
                    return null;
                }
                g.h().a("getAllCellInfo=null");
                return null;
            }
            com.baidu.location.f.a aVar2 = null;
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    boolean z = aVar2 != null;
                    com.baidu.location.f.a aVarA = a(cellInfo, aVar, telephonyManager);
                    if (aVarA != null) {
                        if (aVarA.b()) {
                            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                g.h().a(" cell res.isValid() = " + f(aVarA));
                            }
                            if (z && aVar2 != null) {
                                aVar2.m = e(aVarA);
                                aVar2.n = f(aVarA);
                            }
                        } else {
                            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                g.h().a("res.isValid()");
                            }
                            aVarA = null;
                        }
                        if (aVar2 == null) {
                            aVar2 = aVarA;
                        }
                    }
                }
            }
            return aVar2;
        } catch (Throwable th) {
            if (!com.baidu.location.f.b.a.f4293c) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public String a(com.baidu.location.f.a aVar) {
        String strD;
        int iIntValue;
        String str = "";
        try {
            strD = d(aVar);
            iIntValue = Integer.valueOf(Build.VERSION.SDK_INT).intValue();
            if (strD != null && !"".equals(strD)) {
                if (!"&nc=".equals(strD)) {
                    return strD;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (iIntValue >= 17) {
            return strD;
        }
        str = strD;
        if (str == null || !"&nc=".equals(str)) {
            return str;
        }
        return null;
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(Context context) {
        d dVar;
        if (this.x) {
            return;
        }
        this.w = context;
        this.j = (TelephonyManager) context.getSystemService("phone");
        this.p = new LinkedList();
        if (Looper.myLooper() != null) {
            this.r = new d();
        }
        if (this.E == null) {
            this.E = new Handler(Looper.getMainLooper());
        }
        if (this.i) {
            g();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= this.e) {
            if (this.q == null) {
                this.q = this.w.getMainExecutor();
            }
            this.y = com.baidu.location.f.b.b.a("android.telephony.TelephonyManager$CellInfoCallback");
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("isCellinfoCallbackExist = " + this.y);
            }
        }
        TelephonyManager telephonyManager = this.j;
        if (telephonyManager == null || (dVar = this.r) == null) {
            return;
        }
        if (i < this.e || !this.y) {
            try {
                telephonyManager.listen(dVar, 1280);
            } catch (Exception unused) {
            }
        }
        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
            g.h().a("cell manager start...");
        }
        this.x = true;
    }

    public void a(boolean z) {
        this.h = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(com.baidu.location.f.a r9, com.baidu.location.f.a r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L6
            if (r10 != 0) goto L6
            return r0
        L6:
            r1 = 1
            if (r9 == 0) goto Lb6
            if (r10 != 0) goto Ld
            goto Lb6
        Ld:
            int r2 = r9.h
            int r3 = r10.h
            int r2 = r2 - r3
            int r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            int r3 = r9.h
            r4 = -1
            if (r3 == 0) goto L1d
            goto L1e
        L1d:
            r3 = -1
        L1e:
            float r3 = (float) r3
            float r2 = r2 / r3
            boolean r3 = com.baidu.location.f.b.a.f4293c
            if (r3 == 0) goto L64
            boolean r5 = com.baidu.location.f.b.a.d
            if (r5 == 0) goto L64
            com.baidu.location.f.e r5 = com.baidu.location.f.g.h()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "cl-cache, str, old:"
            r6.append(r7)
            int r7 = r9.h
            r6.append(r7)
            java.lang.String r7 = " new:"
            r6.append(r7)
            int r7 = r10.h
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.a(r6)
            com.baidu.location.f.e r5 = com.baidu.location.f.g.h()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "cl-cache, str, diffRate:"
            r6.append(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r5.a(r6)
        L64:
            java.lang.String r9 = r9.m
            if (r9 == 0) goto L8d
            java.lang.String r5 = r10.m
            if (r5 == 0) goto L8d
            int r9 = r8.a(r9)
            java.lang.String r10 = r10.m
            int r10 = r8.a(r10)
            int r10 = r9 - r10
            int r10 = java.lang.Math.abs(r10)
            if (r9 == 0) goto L7f
            r4 = r9
        L7f:
            int r10 = r10 / r4
            int r9 = java.lang.Math.abs(r10)
            float r9 = (float) r9
            float r10 = r8.g
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto L8d
            r9 = 1
            goto L8e
        L8d:
            r9 = 0
        L8e:
            if (r3 == 0) goto Lac
            boolean r10 = com.baidu.location.f.b.a.d
            if (r10 == 0) goto Lac
            com.baidu.location.f.e r10 = com.baidu.location.f.g.h()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "cl-cache, isStrengthChange2:"
            r3.append(r4)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            r10.a(r3)
        Lac:
            float r10 = r8.g
            int r10 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r10 > 0) goto Lb4
            if (r9 == 0) goto Lb5
        Lb4:
            r0 = 1
        Lb5:
            return r0
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.f.a.a.a(com.baidu.location.f.a, com.baidu.location.f.a):boolean");
    }

    public com.baidu.location.f.a b(com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        CellLocation cellLocation;
        com.baidu.location.f.a aVarA = a(aVar, telephonyManager);
        if (Build.VERSION.SDK_INT <= 28 && (aVarA == null || !aVarA.b())) {
            try {
                cellLocation = telephonyManager.getCellLocation();
            } catch (Throwable unused) {
                cellLocation = null;
            }
            if (cellLocation != null) {
                aVarA = a(cellLocation);
            }
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d && aVarA != null) {
                g.h().a("main process: old cell api = " + f(aVarA));
            }
        }
        return aVarA;
    }

    public String b(com.baidu.location.f.a aVar) {
        int i;
        if (aVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(aVar.i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl=%d|%d|%d|%d&cl_s=%d", Integer.valueOf(aVar.f4278c), Integer.valueOf(aVar.d), Integer.valueOf(aVar.f4276a), Long.valueOf(aVar.f4277b), Integer.valueOf(aVar.h)));
        if (aVar.e < Integer.MAX_VALUE && (i = aVar.f) < Integer.MAX_VALUE) {
            stringBuffer.append(String.format(Locale.CHINA, "&cdmall=%.6f|%.6f", Double.valueOf(((double) i) / 14400.0d), Double.valueOf(((double) aVar.e) / 14400.0d)));
        }
        stringBuffer.append("&cl_t=");
        stringBuffer.append(aVar.g);
        stringBuffer.append("&cl_api=");
        stringBuffer.append(aVar.l);
        stringBuffer.append("&clp=");
        stringBuffer.append(aVar.k);
        if (aVar.o != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(aVar.o);
        }
        if (Build.VERSION.SDK_INT >= 28 && aVar.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(aVar.j);
        }
        try {
            List<com.baidu.location.f.a> list = this.p;
            if (list != null && list.size() > 0) {
                int size = this.p.size();
                stringBuffer.append("&clt=");
                for (int i2 = 0; i2 < size; i2++) {
                    com.baidu.location.f.a aVar2 = this.p.get(i2);
                    if (aVar2 != null) {
                        int i3 = aVar2.f4278c;
                        if (i3 != aVar.f4278c) {
                            stringBuffer.append(i3);
                        }
                        stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        int i4 = aVar2.d;
                        if (i4 != aVar.d) {
                            stringBuffer.append(i4);
                        }
                        stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        int i5 = aVar2.f4276a;
                        if (i5 != aVar.f4276a) {
                            stringBuffer.append(i5);
                        }
                        stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        long j = aVar2.f4277b;
                        if (j != aVar.f4277b) {
                            stringBuffer.append(j);
                        }
                        stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                        stringBuffer.append((System.currentTimeMillis() - aVar2.g) / 1000);
                        stringBuffer.append(";");
                    }
                }
            }
        } catch (Exception e2) {
            if (com.baidu.location.f.b.a.f4293c) {
                e2.printStackTrace();
            }
        }
        if (this.f4280a > 100) {
            this.f4280a = 0;
        }
        int i6 = this.f4280a + (f4279b << 8);
        boolean z = com.baidu.location.f.b.a.f4293c;
        if (z && com.baidu.location.f.b.a.d) {
            g.h().a("sim state:" + this.f4280a + Constants.ACCEPT_TIME_SEPARATOR_SP + i6);
        }
        stringBuffer.append("&cs=" + i6);
        String str = aVar.m;
        if (str != null) {
            stringBuffer.append(str);
        }
        if (z && com.baidu.location.f.b.a.d) {
            g.h().a("cell sb.toString() = " + stringBuffer.toString());
        }
        return stringBuffer.toString();
    }

    public void b() {
        TelephonyManager telephonyManager;
        if (this.x) {
            try {
                d dVar = this.r;
                if (dVar != null && (telephonyManager = this.j) != null) {
                    telephonyManager.listen(dVar, 0);
                }
                this.r = null;
                this.j = null;
                this.k = null;
                this.l = null;
                List<com.baidu.location.f.a> list = this.p;
                if (list != null) {
                    list.clear();
                    this.p = null;
                }
                if (this.i) {
                    h();
                }
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e2.printStackTrace();
                }
            }
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("cell manager stop ...");
            }
            this.x = false;
        }
    }

    public void b(int i) {
        this.e = i;
    }

    public void b(boolean z) {
        this.i = z;
    }

    public com.baidu.location.f.a c(int i) {
        com.baidu.location.f.a aVar;
        if (this.j != null) {
            try {
                f();
                boolean z = com.baidu.location.f.b.a.f4293c;
                if (z && com.baidu.location.f.b.a.d) {
                    g.h().a(" lastDiffTime = " + this.A + ", diffTime = " + i);
                }
                if (Build.VERSION.SDK_INT >= 29 && this.y) {
                    if (i < Integer.MAX_VALUE) {
                        long j = i;
                        if (j == this.A) {
                            if (System.currentTimeMillis() - this.z > j) {
                                if (z && com.baidu.location.f.b.a.d) {
                                    g.h().a(" over diff time");
                                }
                            }
                        } else if (z && com.baidu.location.f.b.a.d) {
                            g.h().a("diff time is changed");
                        }
                        d();
                    }
                    this.A = i;
                }
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e2.printStackTrace();
                }
            }
        }
        com.baidu.location.f.a aVar2 = this.n;
        if (aVar2 != null && aVar2.e()) {
            this.o = null;
            this.o = new com.baidu.location.f.a(this.n);
        }
        com.baidu.location.f.a aVar3 = this.n;
        if (aVar3 != null && aVar3.d() && (aVar = this.o) != null) {
            com.baidu.location.f.a aVar4 = this.n;
            if (aVar4.i == 'g') {
                aVar4.d = aVar.d;
                aVar4.f4278c = aVar.f4278c;
            }
        }
        return this.n;
    }

    public HashSet<String> c(com.baidu.location.f.a aVar) {
        com.baidu.location.f.a aVarA;
        StringBuilder sb;
        HashSet<String> hashSet = new HashSet<>();
        try {
            List<CellInfo> allCellInfo = this.j.getAllCellInfo();
            if (allCellInfo != null && allCellInfo.size() > 0) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (!cellInfo.isRegistered() && (aVarA = a(cellInfo, this.n, this.j)) != null) {
                        int i = aVarA.f4276a;
                        String string = "";
                        if (i != -1 && aVarA.f4277b != -1) {
                            if (aVar.f4276a != i) {
                                sb = new StringBuilder();
                                sb.append(aVarA.f4276a);
                                sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                sb.append(aVarA.f4277b);
                            } else {
                                sb = new StringBuilder();
                                sb.append(aVarA.f4277b);
                                sb.append("");
                            }
                            string = sb.toString();
                        }
                        hashSet.add(string);
                    }
                }
            } else if (com.baidu.location.f.b.a.f4293c) {
                Log.d("getAllCellInfo", "=null");
            }
        } catch (Exception | NoSuchMethodError e2) {
            e2.printStackTrace();
        }
        return hashSet;
    }

    public boolean c() {
        return this.D;
    }
}
