package cn.sharesdk.wechat.utils;

import android.content.ContentResolver;
import android.net.Uri;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.mob.MobSDK;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile n f3118a;

    public static n a() {
        if (f3118a == null) {
            synchronized (n.class) {
                if (f3118a == null) {
                    f3118a = new n();
                }
            }
        }
        return f3118a;
    }

    public int a(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        File file = new File(str);
        if (!file.exists()) {
            if (MobSDK.getContext() != null && str.startsWith("content")) {
                try {
                    return a(MobSDK.getContext().getContentResolver(), Uri.parse(str));
                } catch (Exception unused) {
                }
            }
            return 0;
        }
        return (int) file.length();
    }

    private static int a(ContentResolver contentResolver, Uri uri) {
        SSDKLog.b().d("MicroMsg.SDK.Util", "getFileSize with content url");
        if (contentResolver != null && uri != null) {
            InputStream inputStream = null;
            try {
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e) {
                                SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "WechatTools exception" + e);
                            }
                        }
                        return 0;
                    }
                    int iAvailable = inputStreamOpenInputStream.available();
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e2) {
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "WechatTools exception" + e2);
                    }
                    return iAvailable;
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "WechatTools exception" + e3);
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                SSDKLog.b().d("MicroMsg.SDK.Util", "getFileSize fail, " + e4.getMessage());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "WechatTools exception" + e5);
                    }
                }
                return 0;
            }
        }
        SSDKLog.b().d("MicroMsg.SDK.Util", "getFileSize fail, resolver or uri is null");
        return 0;
    }
}
