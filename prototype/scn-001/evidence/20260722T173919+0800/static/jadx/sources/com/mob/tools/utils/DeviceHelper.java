package com.mob.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.view.View;
import com.mob.commons.v;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceHelper implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DeviceHelper f13976a = new DeviceHelper();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13977b;

    public static Object currentActivityThread() {
        return v.b();
    }

    public static synchronized DeviceHelper getInstance(Context context) {
        DeviceHelper deviceHelper = f13976a;
        if (deviceHelper.f13977b == null && context != null) {
            deviceHelper.f13977b = context.getApplicationContext();
        }
        return f13976a;
    }

    public String Base64AES(String str, String str2) {
        return Data.Base64AES(str, str2);
    }

    public boolean checkNetworkAvailable() {
        return com.mob.tools.b.c.a(this.f13977b).d().G();
    }

    public boolean checkPad() {
        return com.mob.tools.b.c.a(this.f13977b).d().c();
    }

    public boolean checkPermission(String str) {
        return com.mob.tools.b.c.a(this.f13977b).d().e(str);
    }

    public boolean checkUA() {
        return com.mob.tools.b.c.a(this.f13977b).d().f();
    }

    public boolean cx() {
        return com.mob.tools.b.c.a(this.f13977b).d().b();
    }

    public boolean debugable() {
        return com.mob.tools.b.c.a(this.f13977b).d().d();
    }

    public boolean devEnable() {
        return com.mob.tools.b.c.a(this.f13977b).d().g();
    }

    public ApplicationInfo getAInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().ak();
    }

    public HashMap<String, Object> getALLD() {
        return com.mob.tools.b.c.a(this.f13977b).d().aj();
    }

    public String getAdvertisingID() throws Throwable {
        return com.mob.tools.b.c.a(this.f13977b).d().j();
    }

    public String getAppLanguage() {
        return com.mob.tools.b.c.a(this.f13977b).d().B();
    }

    public long getAppLastUpdateTime() {
        return com.mob.tools.b.c.a(this.f13977b).d().ad();
    }

    public String getAppName() {
        return com.mob.tools.b.c.a(this.f13977b).d().U();
    }

    public int getAppVersion() {
        return com.mob.tools.b.c.a(this.f13977b).d().V();
    }

    public String getAppVersionName() {
        return com.mob.tools.b.c.a(this.f13977b).d().W();
    }

    public Context getApplication() {
        return com.mob.tools.b.c.a(this.f13977b).d().aa();
    }

    public ArrayList<HashMap<String, Object>> getAvailableWifiListOneKey() {
        return com.mob.tools.b.c.a(this.f13977b).d().al();
    }

    public String getBaseband() {
        return com.mob.tools.b.c.a(this.f13977b).d().K();
    }

    public String getBoardFromSysProperty() {
        return com.mob.tools.b.c.a(this.f13977b).d().L();
    }

    public String getBoardPlatform() {
        return com.mob.tools.b.c.a(this.f13977b).d().M();
    }

    public String getBrand() {
        return com.mob.tools.b.c.a(this.f13977b).d().n();
    }

    public String getBssid() {
        return com.mob.tools.b.c.a(this.f13977b).d().b(false);
    }

    public String getCInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().ag();
    }

    public HashMap<String, Object> getCPUInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().w();
    }

    public String getCarrier() {
        return getCarrier(false);
    }

    public String getCarrierName() {
        return getCarrierName(false);
    }

    public String getCgroup() {
        return com.mob.tools.b.c.a(this.f13977b).d().af();
    }

    public String getCurrentProcessName() {
        return com.mob.tools.b.c.a(this.f13977b).d().Y();
    }

    public HashMap<String, Object> getCurrentWifiInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().r();
    }

    public int getDataNtType() {
        return com.mob.tools.b.c.a(this.f13977b).d().H();
    }

    public String getDefaultIMPkg() {
        return null;
    }

    public String getDetailNetworkTypeForStatic() {
        return com.mob.tools.b.c.a(this.f13977b).d().F();
    }

    public String getDeviceData() {
        return com.mob.tools.b.c.a(this.f13977b).d().ab();
    }

    public String getDeviceDataNotAES() {
        return com.mob.tools.b.c.a(this.f13977b).d().ac();
    }

    public String getDeviceId() {
        return null;
    }

    public String getDeviceKey() {
        return com.mob.tools.b.c.a(this.f13977b).d().Q();
    }

    public String getDeviceName() {
        return com.mob.tools.b.c.a(this.f13977b).d().ae();
    }

    public String getDeviceType() {
        return com.mob.tools.b.c.a(this.f13977b).d().o();
    }

    public String getFlavor() {
        return com.mob.tools.b.c.a(this.f13977b).d().J();
    }

    public ArrayList<HashMap<String, String>> getIA(boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(z, false);
    }

    public String getIMEI() {
        return null;
    }

    public String getIMSI() {
        return null;
    }

    public String getIPAddress() {
        return com.mob.tools.b.c.a(this.f13977b).d().N();
    }

    public Location getLocation(int i, int i2, boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(i, i2, z);
    }

    public String getMIUIVersion() {
        return com.mob.tools.b.c.a(this.f13977b).d().k();
    }

    public String getManufacturer() {
        return com.mob.tools.b.c.a(this.f13977b).d().m();
    }

    public HashMap<String, Long> getMemoryInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().A();
    }

    public String getModel() {
        return com.mob.tools.b.c.a(this.f13977b).d().l();
    }

    public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().q();
    }

    public String getNetworkType() {
        return getNetworkType(false);
    }

    public String getNetworkTypeForStatic() {
        return com.mob.tools.b.c.a(this.f13977b).d().E();
    }

    public String getOD() {
        return com.mob.tools.b.c.a(this.f13977b).d().ah();
    }

    public String getODH() {
        return com.mob.tools.b.c.a(this.f13977b).d().ai();
    }

    public String getOSCountry() {
        return com.mob.tools.b.c.a(this.f13977b).d().v();
    }

    public String getOSLanguage() {
        return com.mob.tools.b.c.a(this.f13977b).d().u();
    }

    public int getOSVersionInt() {
        return com.mob.tools.b.c.a(this.f13977b).d().s();
    }

    public String getOSVersionName() {
        return com.mob.tools.b.c.a(this.f13977b).d().t();
    }

    public PackageInfo getPInfo(String str, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(false, 0, str, i);
    }

    public String getPackageName() {
        return com.mob.tools.b.c.a(this.f13977b).d().T();
    }

    public int getPlatformCode() {
        return 1;
    }

    public String getQemuKernel() {
        return com.mob.tools.b.c.a(this.f13977b).d().y();
    }

    public ArrayList<HashMap<String, String>> getSA() {
        return com.mob.tools.b.c.a(this.f13977b).d().P();
    }

    public String getSSID() {
        return com.mob.tools.b.c.a(this.f13977b).d().a(false);
    }

    public String getScreenSize() {
        return com.mob.tools.b.c.a(this.f13977b).d().C();
    }

    public String getSdcardPath() {
        return com.mob.tools.b.c.a(this.f13977b).d().R();
    }

    public boolean getSdcardState() {
        return false;
    }

    public String getSerialno() {
        return null;
    }

    public String getSignMD5() {
        return com.mob.tools.b.c.a(this.f13977b).d().S();
    }

    public String getSimSerialNumber() {
        return null;
    }

    public HashMap<String, HashMap<String, Long>> getSizeInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().z();
    }

    public String getSystemProperties(String str) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(str);
    }

    public Object getSystemServiceSafe(String str) {
        return v.d(str);
    }

    public ArrayList<ArrayList<String>> getTTYDriversInfo() {
        return com.mob.tools.b.c.a(this.f13977b).d().x();
    }

    public String getTimezone() {
        return com.mob.tools.b.c.a(this.f13977b).d().I();
    }

    public Activity getTopActivity() {
        return null;
    }

    public void hideSoftInput(View view) {
        v.a(view);
    }

    public <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
        return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
    }

    public boolean isInMainProcess() {
        return com.mob.tools.b.c.a(this.f13977b).d().X();
    }

    public boolean isPackageInstalled(String str) {
        return com.mob.tools.b.c.a(this.f13977b).d().b(str);
    }

    public boolean isRooted() {
        return com.mob.tools.b.c.a(this.f13977b).d().a();
    }

    public boolean isWifiProxy() {
        return com.mob.tools.b.c.a(this.f13977b).d().i();
    }

    public String[] queryIMEI() {
        return null;
    }

    public String[] queryIMSI() {
        return null;
    }

    public List<ResolveInfo> queryIntentServices(Intent intent, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(intent, i);
    }

    public ResolveInfo resolveActivity(Intent intent, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().b(intent, i);
    }

    public void showSoftInput(View view) {
        v.b(view);
    }

    public boolean usbEnable() {
        return com.mob.tools.b.c.a(this.f13977b).d().h();
    }

    public boolean vpn() {
        return com.mob.tools.b.c.a(this.f13977b).d().e();
    }

    public ApplicationInfo getAInfo(String str, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(str, i);
    }

    public String getAppName(String str) {
        return com.mob.tools.b.c.a(this.f13977b).d().d(str);
    }

    public String getCarrier(boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().c(z);
    }

    public String getCarrierName(boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().d(z);
    }

    public String getDeviceKey(boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().g(z);
    }

    public String getNetworkType(boolean z) {
        return com.mob.tools.b.c.a(this.f13977b).d().f(z);
    }

    public PackageInfo getPInfo(boolean z, String str, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(z, 0, str, i);
    }

    public String getSignMD5(String str) {
        return com.mob.tools.b.c.a(this.f13977b).d().c(str);
    }

    public <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr, null);
    }

    public ApplicationInfo getAInfo(boolean z, String str, int i) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(z, str, i);
    }

    public PackageInfo getPInfo(int i, String str, int i2) {
        return com.mob.tools.b.c.a(this.f13977b).d().a(false, i, str, i2);
    }
}
