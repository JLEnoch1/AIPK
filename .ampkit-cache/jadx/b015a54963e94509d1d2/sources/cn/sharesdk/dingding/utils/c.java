package cn.sharesdk.dingding.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.g;
import com.luck.picture.lib.compress.Checker;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.DeviceHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URLConnection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f2627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2628b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f2629c;

    private c() {
    }

    public static c a() {
        if (f2627a == null) {
            f2627a = new c();
        }
        return f2627a;
    }

    private void a(String str, String str2, String str3, Bitmap bitmap, int i, b bVar) throws Throwable {
    }

    private void a(String str, String str2, String str3, String str4, int i, b bVar) throws Throwable {
    }

    private void a(String str, String str2, String str3, String str4, Bitmap bitmap, int i, b bVar) throws Throwable {
    }

    private void a(String str, String str2, String str3, String str4, String str5, int i, b bVar) throws Throwable {
    }

    private void c(String str, String str2, String str3, Bitmap bitmap, int i, b bVar) throws Throwable {
        DDZhiFuBaoMesseage dDZhiFuBaoMesseage = new DDZhiFuBaoMesseage();
        dDZhiFuBaoMesseage.url = str3;
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDZhiFuBaoMesseage;
        if (bitmap != null && !bitmap.isRecycled()) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byte[] bArrA = a(byteArrayOutputStream.toByteArray());
            dDMediaMessage.thumbData = bArrA;
            if (bArrA == null) {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
            if (bArrA.length > 32768) {
                throw new RuntimeException("checkArgs fail, thumbData is too large: " + dDMediaMessage.thumbData.length + " > 32768");
            }
        }
        a(dDMediaMessage, "zfb", i, bVar);
    }

    private String d(String str) {
        String strGuessContentTypeFromStream;
        String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(str);
        if (contentTypeFor != null && contentTypeFor.length() > 0) {
            return contentTypeFor;
        }
        if (str.toLowerCase().endsWith("jpg") || str.toLowerCase().endsWith("jepg")) {
            return Checker.MIME_TYPE_JPEG;
        }
        if (str.toLowerCase().endsWith("png")) {
            return "image/png";
        }
        if (str.toLowerCase().endsWith("gif")) {
            return "image/gif";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(fileInputStream);
            fileInputStream.close();
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            strGuessContentTypeFromStream = null;
        }
        String str2 = strGuessContentTypeFromStream;
        return (str2 == null || str2.length() <= 0) ? "application/octet-stream" : str2;
    }

    public boolean b() {
        return this.f2628b.a();
    }

    private void b(String str, String str2, String str3, Bitmap bitmap, int i, b bVar) throws Throwable {
        DDWebpageMessage dDWebpageMessage = new DDWebpageMessage();
        dDWebpageMessage.url = str3;
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDWebpageMessage;
        if (bitmap != null && !bitmap.isRecycled()) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byte[] bArrA = a(byteArrayOutputStream.toByteArray());
            dDMediaMessage.thumbData = bArrA;
            if (bArrA == null) {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
            if (bArrA.length > 32768) {
                throw new RuntimeException("checkArgs fail, thumbData is too large: " + dDMediaMessage.thumbData.length + " > 32768");
            }
        }
        a(dDMediaMessage, "webpage", i, bVar);
    }

    public boolean a(String str) {
        return this.f2628b.a(str);
    }

    public void a(b bVar, Platform.ShareParams shareParams, PlatformActionListener platformActionListener) throws Throwable {
        Platform platformB = bVar.b();
        g gVar = new g();
        gVar.a("com.alibaba.android.rimet");
        gVar.a(shareParams, platformB);
        HashMap<String, Object> map = new HashMap<>();
        map.put("ShareParams", shareParams);
        platformActionListener.onComplete(platformB, 9, map);
    }

    public void a(b bVar) throws Throwable {
        Platform platformB = bVar.b();
        Platform.ShareParams shareParamsA = bVar.a();
        PlatformActionListener platformActionListenerC = bVar.c();
        int shareType = shareParamsA.getShareType();
        String title = shareParamsA.getTitle();
        String text = shareParamsA.getText();
        int scence = shareParamsA.getScence();
        String imagePath = shareParamsA.getImagePath();
        String imageUrl = shareParamsA.getImageUrl();
        Bitmap imageData = shareParamsA.getImageData();
        String musicUrl = shareParamsA.getMusicUrl();
        String url = shareParamsA.getUrl();
        if (shareType == 1) {
            a(title, text, scence, bVar);
            return;
        }
        if (shareType == 2) {
            if (imagePath != null && imagePath.length() > 0) {
                a(title, text, imagePath, scence, bVar);
                return;
            }
            if (imageData != null && !imageData.isRecycled()) {
                a(title, text, imageData, scence, bVar);
                return;
            } else if (imageUrl != null && imageUrl.length() > 0) {
                a(title, text, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, bVar);
                return;
            } else {
                a(title, text, "", scence, bVar);
                return;
            }
        }
        if (shareType == 4) {
            String shortLintk = platformB.getShortLintk(url, false);
            bVar.a().setUrl(shortLintk);
            if (imagePath != null && imagePath.length() > 0) {
                b(title, text, shortLintk, imagePath, scence, bVar);
                return;
            }
            if (imageData != null && !imageData.isRecycled()) {
                b(title, text, shortLintk, imageData, scence, bVar);
                return;
            } else if (imageUrl != null && imageUrl.length() > 0) {
                b(title, text, shortLintk, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, bVar);
                return;
            } else {
                b(title, text, shortLintk, "", scence, bVar);
                return;
            }
        }
        if (shareType == 5) {
            String shortLintk2 = platformB.getShortLintk(musicUrl + " " + url, false);
            String str = shortLintk2.split(" ")[0];
            String str2 = shortLintk2.split(" ")[1];
            if (imagePath != null && imagePath.length() > 0) {
                a(title, text, str, str2, imagePath, scence, bVar);
                return;
            }
            if (imageData != null && !imageData.isRecycled()) {
                a(title, text, str, str2, imageData, scence, bVar);
                return;
            } else if (imageUrl != null && imageUrl.length() > 0) {
                a(title, text, str, str2, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, bVar);
                return;
            } else {
                a(title, text, str, str2, "", scence, bVar);
                return;
            }
        }
        if (shareType == 6) {
            String shortLintk3 = platformB.getShortLintk(url, false);
            bVar.a().setUrl(shortLintk3);
            if (imagePath != null && imagePath.length() > 0) {
                a(title, text, shortLintk3, imagePath, scence, bVar);
                return;
            }
            if (imageData != null && !imageData.isRecycled()) {
                a(title, text, shortLintk3, imageData, scence, bVar);
                return;
            } else if (imageUrl != null && imageUrl.length() > 0) {
                a(title, text, shortLintk3, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, bVar);
                return;
            } else {
                a(title, text, shortLintk3, "", scence, bVar);
                return;
            }
        }
        if (shareType != 10) {
            if (platformActionListenerC != null) {
                platformActionListenerC.onError(platformB, 9, new IllegalArgumentException("shareType = " + shareType));
                return;
            }
            return;
        }
        String shortLintk4 = platformB.getShortLintk(url, false);
        bVar.a().setUrl(shortLintk4);
        if (imagePath != null && imagePath.length() > 0) {
            c(title, text, shortLintk4, imagePath, scence, bVar);
            return;
        }
        if (imageData != null && !imageData.isRecycled()) {
            c(title, text, shortLintk4, imageData, scence, bVar);
        } else if (imageUrl != null && imageUrl.length() > 0) {
            c(title, text, shortLintk4, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, bVar);
        } else {
            c(title, text, shortLintk4, "", scence, bVar);
        }
    }

    private void c(String str, String str2, String str3, String str4, int i, b bVar) throws Throwable {
        DDZhiFuBaoMesseage dDZhiFuBaoMesseage = new DDZhiFuBaoMesseage();
        dDZhiFuBaoMesseage.url = str3;
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDZhiFuBaoMesseage;
        if (str4 != null && new File(str4).exists()) {
            byte[] bArrC = c(str4);
            dDMediaMessage.thumbData = bArrC;
            if (bArrC != null) {
                if (bArrC.length > 32768) {
                    throw new RuntimeException("checkArgs fail, thumbData is too large: " + dDMediaMessage.thumbData.length + " > 32768");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        }
        a(dDMediaMessage, "zfb", i, bVar);
    }

    private void b(String str, String str2, String str3, String str4, int i, b bVar) throws Throwable {
        DDWebpageMessage dDWebpageMessage = new DDWebpageMessage();
        dDWebpageMessage.url = str3;
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDWebpageMessage;
        if (str4 != null && new File(str4).exists()) {
            byte[] bArrC = c(str4);
            dDMediaMessage.thumbData = bArrC;
            if (bArrC != null) {
                if (bArrC.length > 32768) {
                    throw new RuntimeException("checkArgs fail, thumbData is too large: " + dDMediaMessage.thumbData.length + " > 32768");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        }
        a(dDMediaMessage, "webpage", i, bVar);
    }

    private byte[] c(String str) throws Throwable {
        byte[] byteArray;
        if (new File(str).exists()) {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            String strD = d(str);
            if (strD.endsWith("png") || strD.endsWith("gif")) {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            double length = (r0.length() / 32768.0d) - 1.0d;
            do {
                length += 1.0d;
                Bitmap bitmap = BitmapHelper.getBitmap(str, (int) Math.ceil(length));
                if (bitmap != null) {
                    if (!bitmap.isRecycled()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray == null) {
                            break;
                        }
                    } else {
                        throw new RuntimeException("checkArgs fail, thumbData is recycled");
                    }
                } else {
                    throw new RuntimeException("checkArgs fail, thumbData is null");
                }
            } while (byteArray.length > 32768);
            return byteArray;
        }
        throw new FileNotFoundException();
    }

    private byte[] b(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            for (int i = fileInputStream.read(bArr); i > 0; i = fileInputStream.read(bArr)) {
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byteArrayOutputStream.flush();
            fileInputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            return null;
        }
    }

    private void a(String str, String str2, int i, b bVar) throws Throwable {
        DDTextMessage dDTextMessage = new DDTextMessage();
        dDTextMessage.text = str2;
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDTextMessage;
        a(dDMediaMessage, "text", i, bVar);
    }

    private void a(String str, String str2, Bitmap bitmap, int i, b bVar) throws Throwable {
        DDImageMessage dDImageMessage = new DDImageMessage();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        dDImageMessage.imageData = byteArrayOutputStream.toByteArray();
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDImageMessage;
        a(dDMediaMessage, "img", i, bVar);
    }

    private void a(String str, String str2, String str3, int i, b bVar) throws Throwable {
        DDImageMessage dDImageMessage = new DDImageMessage();
        if (str3.startsWith("/data/")) {
            dDImageMessage.imageData = b(str3);
        } else {
            dDImageMessage.imagePath = str3;
        }
        DDMediaMessage dDMediaMessage = new DDMediaMessage();
        dDMediaMessage.title = str;
        dDMediaMessage.content = str2;
        dDMediaMessage.mediaObject = dDImageMessage;
        dDMediaMessage.thumbData = c(str3);
        a(dDMediaMessage, "img", i, bVar);
    }

    private void a(DDMediaMessage dDMediaMessage, String str, int i, b bVar) throws Throwable {
        Class<?> cls;
        String str2 = DeviceHelper.getInstance(MobSDK.getContext()).getPackageName() + ".ddshare.DDShareActivity";
        try {
            cls = Class.forName(str2);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            cls = null;
        }
        if (cls != null && !DingdingHandlerActivity.class.isAssignableFrom(cls)) {
            new Throwable(str2 + " does not extend from " + DingdingHandlerActivity.class.getName()).printStackTrace();
        }
        e eVar = new e();
        eVar.f2630a = str + System.currentTimeMillis();
        eVar.f2631b = dDMediaMessage;
        eVar.f2632c = i;
        this.f2629c = bVar;
        this.f2628b.a(eVar);
    }

    private byte[] a(byte[] bArr) throws Throwable {
        byte[] byteArray;
        double length = (((double) bArr.length) / 32768.0d) - 1.0d;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(byteArrayInputStream);
        byteArrayInputStream.close();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        if (strGuessContentTypeFromStream != null && (strGuessContentTypeFromStream.endsWith("png") || strGuessContentTypeFromStream.endsWith("gif"))) {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        do {
            length += 1.0d;
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inSampleSize = (int) Math.ceil(length);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(byteArrayInputStream2, null, options);
            byteArrayInputStream2.close();
            if (bitmapDecodeStream != null) {
                if (!bitmapDecodeStream.isRecycled()) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapDecodeStream.compress(compressFormat, 100, byteArrayOutputStream);
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    if (!bitmapDecodeStream.isRecycled()) {
                        bitmapDecodeStream.recycle();
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray == null) {
                        break;
                    }
                } else {
                    throw new RuntimeException("checkArgs fail, thumbData is recycled");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        } while (byteArray.length > 32768);
        return byteArray;
    }

    public boolean a(DingdingHandlerActivity dingdingHandlerActivity) {
        return this.f2628b.a(dingdingHandlerActivity, this.f2629c);
    }
}
