package com.mob.commons;

import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import com.mob.MobCustomController;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CSCenter implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile CSCenter f13225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile MobCustomController f13226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f13227c = new a();

    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f13229b = false;

        public a() {
        }

        public boolean a() {
            return this.f13229b;
        }
    }

    private CSCenter() {
    }

    public static CSCenter getInstance() {
        if (f13225a == null) {
            synchronized (CSCenter.class) {
                if (f13225a == null) {
                    f13225a = new CSCenter();
                }
            }
        }
        return f13225a;
    }

    public int getActiveSubscriptionInfoCount() {
        if (this.f13226b == null) {
            return -1;
        }
        try {
            return this.f13226b.getActiveSubscriptionInfoCount();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return -1;
        }
    }

    public List<SubscriptionInfo> getActiveSubscriptionInfoList() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getActiveSubscriptionInfoList();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getAdvertisingId() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getAdvertisingId();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public List<CellInfo> getAllCellInfo() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getAllCellInfo();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getAndroidId() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getAndroidId();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getCellIpv4() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getCellIpv4();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getCellIpv6() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getCellIpv6();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public CellLocation getCellLocation() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getCellLocation();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public WifiInfo getConnectionInfo() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getConnectionInfo();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getIpAddress() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getIpAddress();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public Location getLocation() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getLocation();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public List<NeighboringCellInfo> getNeighboringCellInfo() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getNeighboringCellInfo();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public int getNetworkType() {
        if (this.f13226b == null) {
            return -1;
        }
        try {
            return this.f13226b.getNetworkType();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return -1;
        }
    }

    public String getOaid() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            this.f13227c.f13229b = true;
            return this.f13226b.getOaid();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public List<PackageInfo> getPackageInfos() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getPackageInfos();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public ServiceState getServiceState() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getServiceState();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getSimOperator() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getSimOperator();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String getSimOperatorName() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getSimOperatorName();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public List<ScanResult> getWifiScanResults() {
        if (this.f13226b == null) {
            return null;
        }
        try {
            return this.f13226b.getWifiScanResults();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public a invocationRecord() {
        return this.f13227c;
    }

    public boolean isAdvertisingIdEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isAdvertisingIdEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isAndroidIdEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isAndroidIdEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isAppListDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isAppListDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isCellLocationDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isCellLocationDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isConfigEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isConfigEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isCusControllerNotNull() {
        return this.f13226b != null;
    }

    public boolean isDREnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isDREnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isIpAddressEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isIpAddressEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isLocationDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isLocationDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isOaidEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isOaidEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isPhoneStateDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isPhoneStateDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isSocietyPlatformDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isSocietyPlatformDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public boolean isWifiDataEnable() {
        if (this.f13226b == null) {
            return true;
        }
        try {
            return this.f13226b.isWifiDataEnable();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }

    public void updateCustomController(MobCustomController mobCustomController) {
        this.f13226b = mobCustomController;
    }
}
