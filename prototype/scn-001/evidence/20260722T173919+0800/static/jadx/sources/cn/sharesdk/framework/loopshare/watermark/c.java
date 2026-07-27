package cn.sharesdk.framework.loopshare.watermark;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import cn.sharesdk.framework.utils.QRCodeUtil.QRCodeListener;
import cn.sharesdk.framework.utils.QRCodeUtil.QRCodeService;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.arthenica.mobileffmpeg.Config;
import com.arthenica.mobileffmpeg.FFmpeg;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f2790a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2791b = "WMarkVideo";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f2792c = "WMarkImage.jpg";
    private static String d = "outputVideo";
    private static String e = "textMark";

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, Bitmap bitmap, Context context) {
        String str2 = context.getCacheDir() + "/images/";
        if (!a(str2)) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "TargetPath isn't exist");
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2, str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            return str2;
        } catch (IOException e2) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "saveBitmap IOException: " + e2);
            return null;
        }
    }

    private static boolean a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return true;
            }
            return file.mkdirs();
        } catch (Throwable th) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "fileIsExist Throwable: " + th);
            return false;
        }
    }

    public static String a(Context context, boolean z) {
        if (context != null && f2790a == null) {
            String str = context.getCacheDir() + HXBridgeUtil.SPLIT_MARK + f2791b;
            File file = new File(str);
            if (!file.exists()) {
                if (!file.mkdirs()) {
                    SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "getPathInPackage 在pakage目录创建CGE临时目录失败!");
                    return null;
                }
                if (z) {
                    if (file.setExecutable(true, false)) {
                        SSDKLog.b().i(OnekeyShare.SHARESDK_TAG, "getPathInPackage Package folder is executable");
                    }
                    if (file.setReadable(true, false)) {
                        SSDKLog.b().i(OnekeyShare.SHARESDK_TAG, "getPathInPackage Package folder is readable");
                    }
                    if (file.setWritable(true, false)) {
                        SSDKLog.b().i(OnekeyShare.SHARESDK_TAG, "getPathInPackage Package folder is writable");
                    }
                }
            }
            f2790a = str;
            return str;
        }
        return f2790a;
    }

    public static void a(String str, String str2, String str3, final String str4, final WaterMarkListener waterMarkListener) {
        final String str5;
        if (Build.VERSION.SDK_INT <= 24) {
            if (waterMarkListener != null) {
                waterMarkListener.onFailed("The minimum version supported for this feature is 7.0", -2);
                return;
            }
            return;
        }
        try {
            Class.forName("com.arthenica.mobileffmpeg.FFmpeg");
            final String str6 = a(MobSDK.getContext(), true) + HXBridgeUtil.SPLIT_MARK + d + ".mp4";
            File file = new File(str6);
            if (file.exists()) {
                file.delete();
            }
            final boolean[] zArr = {false};
            final String[] strArr = {str2, str3};
            if (TextUtils.isEmpty(str2)) {
                str5 = "";
            } else {
                str5 = a(MobSDK.getContext(), true) + HXBridgeUtil.SPLIT_MARK + e + ".jpg";
                f.a(new Runnable() { // from class: cn.sharesdk.framework.loopshare.watermark.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zArr[0] = a.a(str5, strArr);
                    }
                });
            }
            final String str7 = str5;
            QRCodeService qRCodeService = new QRCodeService();
            qRCodeService.setContent(str);
            qRCodeService.generateAsync(new QRCodeListener() { // from class: cn.sharesdk.framework.loopshare.watermark.c.2
                @Override // cn.sharesdk.framework.utils.QRCodeUtil.QRCodeListener
                public void onError(Throwable th) {
                    SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "onError 二维码生成失败 " + th);
                    WaterMarkListener waterMarkListener2 = waterMarkListener;
                    if (waterMarkListener2 != null) {
                        waterMarkListener2.onFailed("二维码生成失败", -5);
                    }
                }

                @Override // cn.sharesdk.framework.utils.QRCodeUtil.QRCodeListener
                public void onSuccess(Bitmap bitmap) {
                    String[] strArrA;
                    WaterMarkListener waterMarkListener2;
                    SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "onSuccess 二维码生成成功 ");
                    String str8 = c.b(c.f2792c, bitmap, MobSDK.getContext()) + c.f2792c;
                    if (TextUtils.isEmpty(str8) && (waterMarkListener2 = waterMarkListener) != null) {
                        waterMarkListener2.onFailed("QR code image storage failed", -9);
                        return;
                    }
                    SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "图片保存的路径为: " + str8);
                    if (zArr[0]) {
                        SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "textMarkImage length: " + str7.length());
                        SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "imagePath length: " + str8.length());
                        strArrA = c.a(str7, str8, "", str4, str6, 5);
                    } else {
                        strArrA = c.a("", str8, "", str4, str6, 5);
                    }
                    int iExecute = FFmpeg.execute(strArrA);
                    if (iExecute == 0) {
                        SSDKLog.b().i("mobile-ffmpeg", "Async command execution completed successfully.");
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, " FFmpeg 命令行执行完成...onEnd ");
                        try {
                            if (!TextUtils.isEmpty(str6)) {
                                File file2 = new File(str6);
                                if (file2.length() >= 0) {
                                    d.a(file2);
                                    WaterMarkListener waterMarkListener3 = waterMarkListener;
                                    if (waterMarkListener3 != null) {
                                        waterMarkListener3.onEnd(iExecute);
                                    }
                                } else {
                                    WaterMarkListener waterMarkListener4 = waterMarkListener;
                                    if (waterMarkListener4 != null) {
                                        waterMarkListener4.onFailed("合成视频存储到本地异常", -8);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "onEnd catch: " + th);
                            WaterMarkListener waterMarkListener5 = waterMarkListener;
                            if (waterMarkListener5 != null) {
                                waterMarkListener5.onFailed(th.getMessage(), -7);
                            }
                        }
                    } else {
                        SSDKLog.b().i("mobile-ffmpeg", String.format("Command execution failed with rc=%d and the output below.", Integer.valueOf(iExecute)));
                        Config.printLastCommandOutput(4);
                        WaterMarkListener waterMarkListener6 = waterMarkListener;
                        if (waterMarkListener6 != null) {
                            waterMarkListener6.onFailed(String.format("Async command execution failed with rc=%d.", Integer.valueOf(iExecute)), -6);
                        }
                    }
                    f.a(new Runnable() { // from class: cn.sharesdk.framework.loopshare.watermark.c.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                        }
                    });
                }
            });
        } catch (ClassNotFoundException unused) {
            if (waterMarkListener != null) {
                waterMarkListener.onFailed("The specified package dependency does not exist, please make sure whether the related dependency package is pulled normally", -10);
            }
        }
    }

    public static String[] a(String str, String str2, String str3, String str4, String str5, int i) {
        SSDKLog.b().d("LOGCAT", "ffmpeg params makeVideo: textIimageUrl: " + str + " imageUrl: " + str2 + " musicUrl: " + str3 + " videoUrl: " + str4 + " outputUrl: " + str5);
        ArrayList arrayList = new ArrayList();
        arrayList.add("-i");
        arrayList.add(str4);
        String str6 = "";
        if (!str.equals("") || !str2.equals("")) {
            if (!str2.equals("")) {
                arrayList.add("-loop");
                arrayList.add("0");
                arrayList.add("-i");
                arrayList.add(str2);
            }
            if (!str.equals("")) {
                arrayList.add("-i");
                arrayList.add(str);
            }
            arrayList.add("-filter_complex");
            if (str.equals("")) {
                arrayList.add("[1:v]scale=" + b.f2787a + Constants.COLON_SEPARATOR + b.f2788b + "[s];[0:v][s]overlay=0:0");
            } else if (str2.equals("")) {
                arrayList.add("overlay=x='if(lte(t," + g.f2809c + "),(main_w-overlay_w)/2,NAN )':(main_h-overlay_h)/2");
            } else {
                arrayList.add("[1:v]scale=" + b.g + Constants.COLON_SEPARATOR + b.h + "[img1];[2:v]scale=" + g.f2807a + Constants.COLON_SEPARATOR + g.f2808b + "[img2];[0:v][img1]overlay=main_w-overlay_w-10:main_h-overlay_h-10[bkg];[bkg][img2]overlay=x='if(lte(t," + g.f2809c + "),(main_w-overlay_w)/2,NAN )':(main_h-overlay_h)/2");
            }
        }
        if (!str3.equals("")) {
            arrayList.add("-i");
            arrayList.add(str3);
        }
        arrayList.add(str5);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            strArr[i2] = (String) arrayList.get(i2);
            str6 = str6 + strArr[i2];
        }
        SSDKLog.b().d("LOGCAT", "ffmpeg command:" + str6 + size);
        return strArr;
    }
}
