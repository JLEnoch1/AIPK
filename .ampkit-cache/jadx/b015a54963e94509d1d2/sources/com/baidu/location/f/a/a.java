package com.baidu.location.f.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Log;
import androidx.core.location.LocationRequestCompat;
import com.baidu.location.f.g;
import com.bykv.vk.component.ttvideo.player.C;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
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
    */
    private com.baidu.location.f.a a(CellInfo cellInfo, com.baidu.location.f.a aVar, TelephonyManager telephonyManager) {
        boolean z;
        int cellConnectionStatus;
        int iIntValue;
        com.baidu.location.f.e eVarH;
        StringBuilder sb;
        String str;
        String networkOperator;
        int i;
        com.baidu.location.f.e eVarH2;
        String str2;
        CellIdentityNr cellIdentityNr;
        int cellConnectionStatus2;
        int i2 = Build.VERSION.SDK_INT;
        int iIntValue2 = Integer.valueOf(i2).intValue();
        if (iIntValue2 < 17) {
            return null;
        }
        com.baidu.location.f.a aVar2 = new com.baidu.location.f.a();
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                g.h().a("CellInfoGsm");
            }
            aVar2.f4278c = d(cellIdentity.getMcc());
            aVar2.d = d(cellIdentity.getMnc());
            aVar2.f4276a = d(cellIdentity.getLac());
            aVar2.f4277b = d(cellIdentity.getCid());
            aVar2.i = 'g';
            aVar2.h = cellInfoGsm.getCellSignalStrength().getAsuLevel();
            aVar2.k = 2;
            if (i2 >= 28) {
                cellConnectionStatus = cellInfo.getCellConnectionStatus();
                aVar2.j = cellConnectionStatus;
            }
            z = true;
        } else {
            if (cellInfo instanceof CellInfoCdma) {
                CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                boolean z2 = com.baidu.location.f.b.a.f4293c;
                if (z2 && com.baidu.location.f.b.a.d) {
                    g.h().a("CellInfoCdma");
                    g.h().a("lat = " + cellIdentity2.getLatitude());
                    g.h().a("lon = " + cellIdentity2.getLongitude());
                }
                aVar2.e = cellIdentity2.getLatitude();
                aVar2.f = cellIdentity2.getLongitude();
                aVar2.d = d(cellIdentity2.getSystemId());
                aVar2.f4276a = d(cellIdentity2.getNetworkId());
                aVar2.f4277b = d(cellIdentity2.getBasestationId());
                aVar2.i = 'c';
                aVar2.h = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                aVar2.k = 1;
                if (i2 >= 28) {
                    aVar2.j = cellInfo.getCellConnectionStatus();
                }
                if (aVar == null || (i = aVar.f4278c) <= 0) {
                    try {
                        networkOperator = telephonyManager.getNetworkOperator();
                    } catch (Exception e2) {
                        if (com.baidu.location.f.b.a.f4293c) {
                            e2.printStackTrace();
                        }
                    }
                    if (networkOperator == null || networkOperator.length() <= 0 || networkOperator.length() < 3) {
                        iIntValue = -1;
                        if (iIntValue > 0) {
                            aVar2.f4278c = iIntValue;
                            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                eVarH = g.h();
                                sb = new StringBuilder();
                                str = "cdma set old mcc = ";
                                sb.append(str);
                                sb.append(aVar2.f4278c);
                                eVarH.a(sb.toString());
                            }
                        }
                    } else {
                        iIntValue = Integer.valueOf(networkOperator.substring(0, 3)).intValue();
                        if (iIntValue < 0) {
                        }
                        if (iIntValue > 0) {
                        }
                    }
                } else {
                    aVar2.f4278c = i;
                    if (z2 && com.baidu.location.f.b.a.d) {
                        eVarH = g.h();
                        sb = new StringBuilder();
                        str = "cdma set old cellinfo mcc = ";
                        sb.append(str);
                        sb.append(aVar2.f4278c);
                        eVarH.a(sb.toString());
                    }
                }
            } else if (cellInfo instanceof CellInfoLte) {
                CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                    g.h().a("CellInfoLte");
                }
                aVar2.f4278c = d(cellIdentity3.getMcc());
                aVar2.d = d(cellIdentity3.getMnc());
                aVar2.f4276a = d(cellIdentity3.getTac());
                aVar2.f4277b = d(cellIdentity3.getCi());
                aVar2.i = 'g';
                aVar2.h = cellInfoLte.getCellSignalStrength().getAsuLevel();
                aVar2.k = 3;
                if (i2 >= 28) {
                    cellConnectionStatus = cellInfo.getCellConnectionStatus();
                    aVar2.j = cellConnectionStatus;
                }
            } else {
                z = false;
            }
            z = true;
        }
        if (iIntValue2 >= 18 && !z) {
            try {
                if (cellInfo instanceof CellInfoWcdma) {
                    CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                        g.h().a("CellInfoWcdma");
                    }
                    aVar2.f4278c = d(cellIdentity4.getMcc());
                    aVar2.d = d(cellIdentity4.getMnc());
                    aVar2.f4276a = d(cellIdentity4.getLac());
                    aVar2.f4277b = d(cellIdentity4.getCid());
                    aVar2.i = 'g';
                    aVar2.h = ((CellInfoWcdma) cellInfo).getCellSignalStrength().getAsuLevel();
                    aVar2.k = 4;
                    if (Build.VERSION.SDK_INT >= 28) {
                        cellConnectionStatus2 = cellInfo.getCellConnectionStatus();
                        aVar2.j = cellConnectionStatus2;
                    }
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (cellInfo instanceof CellInfoTdscdma) {
                        CellIdentityTdscdma cellIdentity5 = ((CellInfoTdscdma) cellInfo).getCellIdentity();
                        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                            g.h().a("CellInfoTdscdma");
                        }
                        if (cellIdentity5.getMccString() != null) {
                            try {
                                aVar2.f4278c = Integer.valueOf(cellIdentity5.getMccString()).intValue();
                            } catch (Throwable th) {
                                if (com.baidu.location.f.b.a.f4293c) {
                                    th.printStackTrace();
                                }
                            }
                        }
                        if (cellIdentity5.getMncString() != null) {
                            try {
                                aVar2.d = Integer.valueOf(cellIdentity5.getMncString()).intValue();
                            } catch (Throwable th2) {
                                if (com.baidu.location.f.b.a.f4293c) {
                                    th2.printStackTrace();
                                }
                            }
                        }
                        aVar2.f4276a = d(cellIdentity5.getLac());
                        aVar2.f4277b = d(cellIdentity5.getCid());
                        aVar2.i = 'g';
                        aVar2.h = ((CellInfoTdscdma) cellInfo).getCellSignalStrength().getAsuLevel();
                        aVar2.k = 5;
                        if (Build.VERSION.SDK_INT >= 28) {
                            cellConnectionStatus2 = cellInfo.getCellConnectionStatus();
                            aVar2.j = cellConnectionStatus2;
                        }
                    } else if (cellInfo instanceof CellInfoNr) {
                        try {
                            CellIdentityNr cellIdentityNr2 = (CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity();
                            if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                g.h().a(" get cell nr = " + cellIdentityNr2.toString());
                            }
                            cellIdentityNr = cellIdentityNr2;
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                            cellIdentityNr = null;
                        }
                        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                            g.h().a("CellInfoNr");
                        }
                        if (cellIdentityNr != null) {
                            if (cellIdentityNr.getMccString() != null) {
                                try {
                                    aVar2.f4278c = Integer.valueOf(cellIdentityNr.getMccString()).intValue();
                                } catch (Throwable th4) {
                                    if (com.baidu.location.f.b.a.f4293c) {
                                        th4.printStackTrace();
                                    }
                                }
                            }
                            if (cellIdentityNr.getMncString() != null) {
                                try {
                                    aVar2.d = Integer.valueOf(cellIdentityNr.getMncString()).intValue();
                                } catch (Throwable th5) {
                                    if (com.baidu.location.f.b.a.f4293c) {
                                        th5.printStackTrace();
                                    }
                                }
                            }
                            int iD = d(cellIdentityNr.getTac());
                            aVar2.f4276a = iD;
                            if (iD == -1) {
                                try {
                                    int iA = a(cellIdentityNr);
                                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                        g.h().a(" get nrtac for huawei = " + iA);
                                    }
                                    aVar2.f4276a = d(iA);
                                } catch (Throwable th6) {
                                    if (com.baidu.location.f.b.a.f4293c) {
                                        th6.printStackTrace();
                                    }
                                }
                            }
                            if (aVar2.f4276a == -1) {
                                try {
                                    int iB = b(cellIdentityNr.toString());
                                    if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                                        g.h().a(" get nrtac for samsung = " + iB);
                                    }
                                    aVar2.f4276a = d(iB);
                                } catch (Throwable th7) {
                                    if (com.baidu.location.f.b.a.f4293c) {
                                        th7.printStackTrace();
                                    }
                                }
                            }
                            if (aVar2.f4276a == -1) {
                                aVar2.f4276a = cellIdentityNr.getTac();
                            }
                            if (cellIdentityNr.getNci() != LocationRequestCompat.PASSIVE_INTERVAL) {
                                aVar2.f4277b = cellIdentityNr.getNci();
                            }
                            aVar2.i = 'g';
                            aVar2.k = 6;
                            if (Build.VERSION.SDK_INT >= 28) {
                                aVar2.j = cellInfo.getCellConnectionStatus();
                            }
                            CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) ((CellInfoNr) cellInfo).getCellSignalStrength();
                            aVar2.h = cellSignalStrengthNr.getAsuLevel();
                            if (aVar2.b()) {
                                aVar2.o = String.format(Locale.US, "%d|%d|%d|%d|%d|%d|%d|%d", Integer.valueOf(cellSignalStrengthNr.getCsiRsrp()), Integer.valueOf(cellSignalStrengthNr.getCsiRsrq()), Integer.valueOf(cellSignalStrengthNr.getCsiSinr()), Integer.valueOf(cellSignalStrengthNr.getDbm()), Integer.valueOf(cellSignalStrengthNr.getLevel()), Integer.valueOf(cellSignalStrengthNr.getSsRsrp()), Integer.valueOf(cellSignalStrengthNr.getSsRsrq()), Integer.valueOf(cellSignalStrengthNr.getSsSinr()));
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e3.printStackTrace();
                }
            }
        }
        try {
            if (iIntValue2 >= 30) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - cellInfo.getTimestampMillis();
                boolean z3 = com.baidu.location.f.b.a.f4293c;
                if (z3 && com.baidu.location.f.b.a.d) {
                    g.h().a("new cell delta1 time(ms) = " + SystemClock.elapsedRealtime());
                    g.h().a("new cell delta2 time(ms) = " + cellInfo.getTimestampMillis());
                    g.h().a("new cell delta3 time(ms) = " + jElapsedRealtime);
                }
                aVar2.g = System.currentTimeMillis() - jElapsedRealtime;
                if (z3) {
                    eVarH2 = g.h();
                    str2 = "new cell time apilevel up 30 (ms) = " + aVar2.g;
                    eVarH2.a(str2);
                }
            } else {
                long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - cellInfo.getTimeStamp()) / C.MICROS_PER_SECOND;
                boolean z4 = com.baidu.location.f.b.a.f4293c;
                if (z4 && com.baidu.location.f.b.a.d) {
                    g.h().a("new cell delta1 time(ns) = " + SystemClock.elapsedRealtimeNanos());
                    g.h().a("new cell delta2 time(ns) = " + cellInfo.getTimeStamp());
                    g.h().a("new cell delta3 time(ms) = " + jElapsedRealtimeNanos);
                }
                aVar2.g = System.currentTimeMillis() - jElapsedRealtimeNanos;
                if (z4 && com.baidu.location.f.b.a.d) {
                    eVarH2 = g.h();
                    str2 = "new cell time(ms) = " + aVar2.g;
                    eVarH2.a(str2);
                }
            }
        } catch (Error e4) {
            if (com.baidu.location.f.b.a.f4293c) {
                e4.printStackTrace();
            }
            aVar2.g = System.currentTimeMillis();
        }
        if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
            g.h().a("mcc = " + aVar2.f4278c);
            g.h().a("mnc = " + aVar2.d);
            g.h().a("lac = " + aVar2.f4276a);
            g.h().a("cid = " + aVar2.f4277b);
            g.h().a("cs = " + aVar2.j);
        }
        return aVar2;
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
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String d(com.baidu.location.f.a aVar) {
        com.baidu.location.f.a aVarA;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = null;
        if (Integer.valueOf(Build.VERSION.SDK_INT).intValue() >= 17) {
            try {
                List<CellInfo> allCellInfo = this.j.getAllCellInfo();
                if (allCellInfo != null && allCellInfo.size() > 0) {
                    sb.append("&nc=");
                    for (CellInfo cellInfo : allCellInfo) {
                        if (!cellInfo.isRegistered() && (aVarA = a(cellInfo, this.n, this.j)) != null) {
                            if (aVarA.f4276a != -1 && aVarA.f4277b != -1) {
                                sb.append(aVarA.f4278c);
                                sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                sb.append(aVarA.d);
                                sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                sb.append(aVarA.f4276a);
                                sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                sb.append(aVarA.f4277b);
                                sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                sb.append(aVarA.h);
                                sb.append(";");
                            }
                            if (Build.VERSION.SDK_INT > 28 && aVarA.k == 6 && aVarA.o != null && aVarA.b()) {
                                if (sb2 == null) {
                                    StringBuilder sb3 = new StringBuilder();
                                    try {
                                        sb3.append("&ncnr=");
                                        sb2 = sb3;
                                    } catch (Throwable th) {
                                        th = th;
                                        sb2 = sb3;
                                        if (com.baidu.location.f.b.a.f4293c) {
                                            th.printStackTrace();
                                        }
                                        if (sb2 != null) {
                                        }
                                    }
                                }
                                sb2.append(f(aVarA));
                                sb2.append(HXBridgeUtil.UNDERLINE_STR);
                                sb2.append(aVarA.o);
                                sb2.append(";");
                            }
                        }
                    }
                } else if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                    g.h().a("getAllCellInfo = null");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (sb2 != null) {
            return sb.toString();
        }
        return sb.toString() + sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0 A[Catch: Exception -> 0x0109, TryCatch #2 {Exception -> 0x0109, blocks: (B:6:0x0010, B:8:0x0014, B:9:0x0020, B:11:0x0030, B:13:0x0033, B:16:0x0039, B:18:0x003c, B:19:0x003e, B:21:0x0044, B:23:0x004a, B:25:0x004f, B:27:0x0053, B:29:0x0057, B:30:0x008b, B:32:0x0092, B:34:0x0096, B:35:0x009c, B:39:0x00ac, B:41:0x00b0, B:42:0x00b7, B:44:0x00bb, B:46:0x00bf, B:48:0x00c8, B:50:0x00ce, B:52:0x00d2, B:53:0x00d8, B:57:0x00e8, B:59:0x00ec, B:60:0x00f3, B:62:0x00f7, B:64:0x00fb, B:66:0x0104, B:54:0x00db, B:56:0x00df, B:65:0x0102, B:36:0x009f, B:38:0x00a3, B:47:0x00c6, B:24:0x004d), top: B:98:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec A[Catch: Exception -> 0x0109, TryCatch #2 {Exception -> 0x0109, blocks: (B:6:0x0010, B:8:0x0014, B:9:0x0020, B:11:0x0030, B:13:0x0033, B:16:0x0039, B:18:0x003c, B:19:0x003e, B:21:0x0044, B:23:0x004a, B:25:0x004f, B:27:0x0053, B:29:0x0057, B:30:0x008b, B:32:0x0092, B:34:0x0096, B:35:0x009c, B:39:0x00ac, B:41:0x00b0, B:42:0x00b7, B:44:0x00bb, B:46:0x00bf, B:48:0x00c8, B:50:0x00ce, B:52:0x00d2, B:53:0x00d8, B:57:0x00e8, B:59:0x00ec, B:60:0x00f3, B:62:0x00f7, B:64:0x00fb, B:66:0x0104, B:54:0x00db, B:56:0x00df, B:65:0x0102, B:36:0x009f, B:38:0x00a3, B:47:0x00c6, B:24:0x004d), top: B:98:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d() {
        TelephonyManager telephonyManagerCreateForSubscriptionId;
        TelephonyManager telephonyManager;
        Executor executor;
        TelephonyManager telephonyManagerCreateForSubscriptionId2;
        TelephonyManager telephonyManager2;
        Executor executor2;
        int i;
        this.z = System.currentTimeMillis();
        if (this.h) {
            boolean z = false;
            try {
                if (this.m == null) {
                    this.m = (SubscriptionManager) this.w.getSystemService("telephony_subscription_service");
                }
                int[] subscriptionIds = this.m.getSubscriptionIds(0);
                int[] subscriptionIds2 = this.m.getSubscriptionIds(1);
                int i2 = -1;
                int i3 = (subscriptionIds == null || subscriptionIds.length <= 0) ? -1 : subscriptionIds[0];
                if (subscriptionIds2 != null && subscriptionIds2.length > 0) {
                    i2 = subscriptionIds2[0];
                }
                if (SubscriptionManager.isValidSubscriptionId(i3) && SubscriptionManager.isValidSubscriptionId(i2)) {
                    this.B = true;
                } else {
                    this.B = false;
                }
                if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                    g.h().a("getCellInfo: subId0 = " + i3 + ", subId1 = " + i2 + ", mLastSubId0 = " + this.F + ", mLastSubId1 = " + this.G);
                }
                if (SubscriptionManager.isValidSubscriptionId(i3)) {
                    if (this.k == null) {
                        telephonyManagerCreateForSubscriptionId2 = this.j.createForSubscriptionId(i3);
                    } else {
                        if (this.F != i3) {
                            this.k = null;
                            telephonyManagerCreateForSubscriptionId2 = this.j.createForSubscriptionId(i3);
                        }
                        if (this.t == null) {
                            this.t = new b();
                        }
                        telephonyManager2 = this.k;
                        if (telephonyManager2 != null && (executor2 = this.q) != null) {
                            telephonyManager2.requestCellInfoUpdate(executor2, this.t);
                            z = true;
                        }
                    }
                    this.k = telephonyManagerCreateForSubscriptionId2;
                    if (this.t == null) {
                    }
                    telephonyManager2 = this.k;
                    if (telephonyManager2 != null) {
                        telephonyManager2.requestCellInfoUpdate(executor2, this.t);
                        z = true;
                    }
                } else {
                    this.k = null;
                }
                if (SubscriptionManager.isValidSubscriptionId(i2)) {
                    if (this.l == null) {
                        telephonyManagerCreateForSubscriptionId = this.j.createForSubscriptionId(i2);
                    } else {
                        if (this.G != i2) {
                            this.l = null;
                            telephonyManagerCreateForSubscriptionId = this.j.createForSubscriptionId(i2);
                        }
                        if (this.u == null) {
                            this.u = new c();
                        }
                        telephonyManager = this.l;
                        if (telephonyManager != null && (executor = this.q) != null) {
                            telephonyManager.requestCellInfoUpdate(executor, this.u);
                            z = true;
                        }
                    }
                    this.l = telephonyManagerCreateForSubscriptionId;
                    if (this.u == null) {
                    }
                    telephonyManager = this.l;
                    if (telephonyManager != null) {
                        telephonyManager.requestCellInfoUpdate(executor, this.u);
                        z = true;
                    }
                } else {
                    this.l = null;
                }
                this.F = i3;
                this.G = i2;
            } catch (Exception e2) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e2.printStackTrace();
                }
            }
            if (!z) {
            }
        } else {
            e();
        }
        synchronized (this.H) {
            try {
                if (com.baidu.location.f.b.a.f4293c && com.baidu.location.f.b.a.d) {
                    g.h().a("start waiting update to finish");
                }
                i = this.f;
            } catch (InterruptedException e3) {
                if (com.baidu.location.f.b.a.f4293c) {
                    e3.printStackTrace();
                }
            }
            if (i != 0) {
                this.H.wait(i);
            }
        }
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
    */
    public boolean a(com.baidu.location.f.a aVar, com.baidu.location.f.a aVar2) {
        boolean z;
        if (aVar == null && aVar2 == null) {
            return false;
        }
        if (aVar == null || aVar2 == null) {
            return true;
        }
        float fAbs = Math.abs(aVar.h - aVar2.h);
        int i = aVar.h;
        if (i == 0) {
            i = -1;
        }
        float f = fAbs / i;
        boolean z2 = com.baidu.location.f.b.a.f4293c;
        if (z2 && com.baidu.location.f.b.a.d) {
            g.h().a("cl-cache, str, old:" + aVar.h + " new:" + aVar2.h);
            com.baidu.location.f.e eVarH = g.h();
            StringBuilder sb = new StringBuilder();
            sb.append("cl-cache, str, diffRate:");
            sb.append(f);
            eVarH.a(sb.toString());
        }
        String str = aVar.m;
        if (str == null || aVar2.m == null) {
            z = false;
        } else {
            if (Math.abs(Math.abs(r9 - a(aVar2.m)) / (a(str) != 0 ? r9 : -1)) > this.g) {
                z = true;
            }
        }
        if (z2 && com.baidu.location.f.b.a.d) {
            g.h().a("cl-cache, isStrengthChange2:" + z);
        }
        return f > this.g || z;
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
