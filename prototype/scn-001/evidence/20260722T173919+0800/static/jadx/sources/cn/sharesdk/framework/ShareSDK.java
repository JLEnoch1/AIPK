package cn.sharesdk.framework;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import cn.sharesdk.framework.loopshare.LoopSharePasswordListener;
import cn.sharesdk.framework.loopshare.LoopShareResultListener;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.loopshare.watermark.ReadQrImageListener;
import cn.sharesdk.framework.loopshare.watermark.WaterMarkListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.mob.MobSDK;
import com.mob.commons.ForbThrowable;
import com.mob.commons.dialog.PolicyThrowable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShareSDK {
    public static final String SDK_TAG = "SHARESDK";
    public static final int SDK_VERSION_CODE;
    public static final String SDK_VERSION_NAME = "3.9.1";
    public static final String SHARESDK_MOBLINK_RESTORE = "sharesdk_moblink_restore";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f2646a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2647b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f2648c;
    private static HashMap<String, Object> d;
    private static List<HashMap<String, Object>> e;
    private static int f;
    private static LoopShareResultListener g;

    static {
        int i = 0;
        for (String str : SDK_VERSION_NAME.split("\\.")) {
            i = (i * 100) + Integer.parseInt(str);
        }
        SDK_VERSION_CODE = i;
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK static main catch ", new Object[0]);
        }
    }

    static void a(String str, String str2) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(str, str2);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK copyDevinfo ", new Object[0]);
        }
    }

    static boolean b() throws Throwable {
        k();
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.i();
        }
        return false;
    }

    public static void closeDebug() {
        f2647b = false;
    }

    public static void deleteCache() {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.j();
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK deleteCache catch ", new Object[0]);
        }
    }

    public static Activity getAuthActivity() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getAuthActivity catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a();
        }
        return null;
    }

    public static HashMap<String, Object> getCustomDataFromLoopShare() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getCustomDataFromLoopShare catch ", new Object[0]);
        }
        i iVar = f2646a;
        return iVar != null ? iVar.d() : new HashMap<>();
    }

    public static String getDevinfo(String str, String str2) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getDevinfo catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.b(str, str2);
        }
        return null;
    }

    public static boolean getEnableAuthTag() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getEnableAuthTag catch", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.c();
        }
        return false;
    }

    public static void getFirstQrImage(Context context, ReadQrImageListener readQrImageListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(context, readQrImageListener);
            }
        } catch (Throwable th) {
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(th, -1);
            }
        }
    }

    public static Platform getPlatform(String str) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK ensureInit getPlatform catch", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a(str);
        }
        return null;
    }

    public static Platform[] getPlatformList() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getPlatformList catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.f();
        }
        return null;
    }

    public static Bitmap getQRCodeBitmap(String str, int i, int i2) throws Throwable {
        k();
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a(str, i, i2);
        }
        return null;
    }

    public static <T extends Service> T getService(Class<T> cls) throws Throwable {
        k();
        i iVar = f2646a;
        if (iVar != null) {
            return (T) iVar.c(cls);
        }
        return null;
    }

    static /* synthetic */ int h() {
        int i = f;
        f = i + 1;
        return i;
    }

    public static boolean isDebug() {
        return f2647b;
    }

    public static boolean isFBInstagram() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d("ShareSDK isFBInstagram catch: " + th, new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.b();
        }
        return false;
    }

    public static boolean isRemoveCookieOnAuthorize() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d("ShareSDK isRemoveCookieOnAuthorize catch: " + th, new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.g();
        }
        return false;
    }

    private static boolean j() throws Throwable {
        if (MobSDK.isForb()) {
            throw new ForbThrowable();
        }
        int iIsAuth = MobSDK.isAuth();
        if (iIsAuth == 1 || iIsAuth == 2) {
            return true;
        }
        throw new PolicyThrowable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void k() throws Throwable {
        j();
        if (f2646a == null) {
            i iVar = new i();
            iVar.e();
            f2646a = iVar;
            LoopShareResultListener loopShareResultListener = g;
            if (loopShareResultListener != null) {
                prepareLoopShare(loopShareResultListener);
                g = null;
            }
        }
    }

    private static void l() {
        new Thread(new Runnable() { // from class: cn.sharesdk.framework.ShareSDK.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                final Handler handler = new Handler(Looper.myLooper()) { // from class: cn.sharesdk.framework.ShareSDK.1.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        super.handleMessage(message);
                        if (message == null || message.what != 3) {
                            return;
                        }
                        try {
                            ShareSDK.k();
                            if (ShareSDK.f2646a != null) {
                                if (ShareSDK.d == null || ShareSDK.d.size() <= 0) {
                                    ShareSDK.f2646a.a(ShareSDK.e);
                                } else {
                                    ShareSDK.f2646a.a(ShareSDK.f2648c, ShareSDK.d);
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                };
                handler.post(new Runnable() { // from class: cn.sharesdk.framework.ShareSDK.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int iIsAuth = MobSDK.isAuth();
                        if (iIsAuth == 0) {
                            ShareSDK.h();
                            if (ShareSDK.f == 90) {
                                handler.removeCallbacks(this);
                                return;
                            } else {
                                Log.e(OnekeyShare.SHARESDK_TAG, "Privacy Agreement is not agree, Please agree to the privacy agreement first ");
                                handler.postDelayed(this, 500L);
                                return;
                            }
                        }
                        if (iIsAuth != 1 && iIsAuth != 2) {
                            handler.removeCallbacks(this);
                        } else {
                            if (MobSDK.isForb()) {
                                return;
                            }
                            handler.removeCallbacks(this);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 3;
                            handler.sendMessage(messageObtain);
                        }
                    }
                });
                Looper.loop();
            }
        }).start();
    }

    public static void logApiEvent(String str, int i) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(str, i);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK logApiEvent catch ", new Object[0]);
        }
    }

    public static void logDemoEvent(int i, Platform platform) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(i, platform);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK logDemoEvent catch ", new Object[0]);
        }
    }

    public static void makeVideoWaterMark(String str, String str2, String str3, String str4, WaterMarkListener waterMarkListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(str, str2, str3, str4, waterMarkListener);
            }
        } catch (Throwable th) {
            if (waterMarkListener != null) {
                waterMarkListener.onFailed(th.getMessage(), -1);
            }
        }
    }

    public static void mobLinkGetMobID(HashMap<String, Object> map, MoblinkActionListener moblinkActionListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(map, moblinkActionListener);
            }
        } catch (Throwable th) {
            if (moblinkActionListener != null) {
                moblinkActionListener.onError(th);
            }
        }
    }

    public static String platformIdToName(int i) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d("ShareSDK platformIdToName catch: " + th, new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.c(i);
        }
        return null;
    }

    public static int platformNameToId(String str) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK platformNameToId catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.b(str);
        }
        return -1;
    }

    public static void prepareLoopShare(LoopShareResultListener loopShareResultListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(loopShareResultListener);
            }
        } catch (Throwable th) {
            if (loopShareResultListener != null) {
                loopShareResultListener.onError(th);
            }
            g = loopShareResultListener;
        }
    }

    public static void preparePassWord(HashMap<String, Object> map, String str, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(map, str, loopSharePasswordListener);
            }
        } catch (Throwable th) {
            if (loopSharePasswordListener != null) {
                loopSharePasswordListener.onError(th);
            }
        }
    }

    public static void readPassWord(boolean z, LoopSharePasswordListener loopSharePasswordListener) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(z, loopSharePasswordListener);
            }
        } catch (Throwable th) {
            if (loopSharePasswordListener != null) {
                loopSharePasswordListener.onError(th);
            }
        }
    }

    public static void registerPlatform(Class<? extends CustomPlatform> cls) throws Throwable {
        k();
        i iVar = f2646a;
        if (iVar != null) {
            iVar.d(cls);
        }
    }

    public static void registerService(Class<? extends Service> cls) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(cls);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK  registerService catch ", new Object[0]);
        }
    }

    public static void removeCookieOnAuthorize(boolean z) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.c(z);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK removeCookieOnAuthorize catch ", new Object[0]);
        }
    }

    public static void setActivity(Activity activity) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(activity);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setActivity is catch ", new Object[0]);
        }
    }

    public static void setCloseGppService(boolean z) {
        try {
            cn.sharesdk.framework.b.a.e.a().b(z);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public static void setConnTimeout(int i) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(i);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setConnTimeout catch", new Object[0]);
        }
    }

    public static void setEnableAuthTag(boolean z) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.b(z);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setEnableAuthTag catch", new Object[0]);
        }
    }

    public static void setFBInstagram(boolean z) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(z);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setFBInstagram catch ", new Object[0]);
        }
    }

    public static void setPlatformDevInfo(String str, HashMap<String, Object> map) {
        try {
            f2648c = str;
            d = map;
            if (MobSDK.isForb() || MobSDK.isAuth() != 1) {
                l();
            } else {
                k();
                i iVar = f2646a;
                if (iVar != null) {
                    iVar.a(str, map);
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setPlatformDevInfo catch ", new Object[0]);
        }
    }

    public static void setPlatformDevInfos(List<HashMap<String, Object>> list) {
        try {
            e = list;
            if (MobSDK.isForb() || MobSDK.isAuth() != 1) {
                l();
            } else {
                k();
                i iVar = f2646a;
                if (iVar != null) {
                    iVar.a(e);
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setPlatformDevInfo catch ", new Object[0]);
        }
    }

    public static void setReadTimeout(int i) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.b(i);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK setReadTimeout catch", new Object[0]);
        }
    }

    public static void unregisterPlatform(Class<? extends CustomPlatform> cls) throws Throwable {
        k();
        i iVar = f2646a;
        if (iVar != null) {
            iVar.e(cls);
        }
    }

    public static void unregisterService(Class<? extends Service> cls) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.b(cls);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK  unregisterService catch ", new Object[0]);
        }
    }

    static void a(int i, int i2) {
        try {
            k();
            i iVar = f2646a;
            if (iVar != null) {
                iVar.a(i, i2);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK copyNetworkDevinfo catch ", new Object[0]);
        }
    }

    static String a(int i, String str) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getNetworkDevinfo catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a(i, str);
        }
        return null;
    }

    static boolean a() {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK isNetworkDevinfoRequested is catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.h();
        }
        return false;
    }

    static String a(String str, boolean z, int i, String str2) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK getShortLink catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a(str, z, i, str2);
        }
        return null;
    }

    static String a(String str) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK uploadImageToFileServer catch: ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.c(str);
        }
        return null;
    }

    static String a(Bitmap bitmap) {
        try {
            k();
        } catch (Throwable th) {
            SSDKLog.b().d(th, "ShareSDK uploadImageToFileServer catch ", new Object[0]);
        }
        i iVar = f2646a;
        if (iVar != null) {
            return iVar.a(bitmap);
        }
        return null;
    }
}
