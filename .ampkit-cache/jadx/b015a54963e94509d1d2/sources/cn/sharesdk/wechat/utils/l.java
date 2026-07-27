package cn.sharesdk.wechat.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.ShareSDKFileProvider;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.utils.i;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.ResHelper;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f3116b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f3117c;
    private String d;
    private String e;
    private boolean f;
    private int g;

    private l() {
    }

    public static l a() {
        if (f3115a == null) {
            f3115a = new l();
        }
        return f3115a;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(k kVar) throws Throwable {
        File parentFile;
        Platform platformB = kVar.b();
        Platform.ShareParams shareParamsA = kVar.a();
        PlatformActionListener platformActionListenerC = kVar.c();
        int shareType = shareParamsA.getShareType();
        if (shareType == 11 && e() < 620756993) {
            shareType = 4;
        }
        String title = shareParamsA.getTitle();
        String text = shareParamsA.getText();
        int scence = shareParamsA.getScence();
        String imagePath = shareParamsA.getImagePath();
        String imageFileProviderPath = shareParamsA.getImageFileProviderPath();
        String imageUrl = shareParamsA.getImageUrl();
        Bitmap imageData = shareParamsA.getImageData();
        String musicUrl = shareParamsA.getMusicUrl();
        String url = shareParamsA.getUrl();
        String filePath = shareParamsA.getFilePath();
        String extInfo = shareParamsA.getExtInfo();
        switch (shareType) {
            case 1:
                a(title, text, scence, kVar);
                return;
            case 2:
                if (imagePath != null && imagePath.length() > 0) {
                    b(MobSDK.getContext(), title, text, imagePath, scence, kVar);
                    return;
                }
                if (imageFileProviderPath != null && imageFileProviderPath.length() > 0) {
                    a(MobSDK.getContext(), title, text, imageFileProviderPath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    a(MobSDK.getContext(), title, text, imageData, scence, kVar);
                    return;
                }
                if (imageUrl == null || imageUrl.length() <= 0) {
                    b(MobSDK.getContext(), title, text, "", scence, kVar);
                    return;
                }
                String strDownloadBitmap = BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl);
                try {
                    if (!TextUtils.isEmpty(strDownloadBitmap) && (parentFile = new File(strDownloadBitmap).getParentFile()) != null && parentFile.isDirectory()) {
                        File file = new File(parentFile.getAbsolutePath(), ".nomedia");
                        if (!file.exists() || !file.isFile()) {
                            file.createNewFile();
                        }
                    }
                    break;
                } catch (Throwable th) {
                    SSDKLog.b().d("when share iamge wechat that create nomedia catch " + th, new Object[0]);
                }
                b(MobSDK.getContext(), title, text, strDownloadBitmap, scence, kVar);
                return;
            case 3:
            case 10:
            default:
                if (platformActionListenerC != null) {
                    platformActionListenerC.onError(platformB, 9, new IllegalArgumentException("shareType = " + shareType));
                    return;
                }
                return;
            case 4:
                String shortLintk = platformB.getShortLintk(url, false);
                kVar.a().setUrl(shortLintk);
                if (imagePath != null && imagePath.length() > 0) {
                    b(MobSDK.getContext(), title, text, shortLintk, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    b(MobSDK.getContext(), title, text, shortLintk, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    b(MobSDK.getContext(), title, text, shortLintk, "", scence, kVar);
                    return;
                } else {
                    b(MobSDK.getContext(), title, text, shortLintk, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 5:
                String shortLintk2 = platformB.getShortLintk(musicUrl + " " + url, false);
                String str = shortLintk2.split(" ")[0];
                String str2 = shortLintk2.split(" ")[1];
                if (imagePath != null && imagePath.length() > 0) {
                    a(MobSDK.getContext(), title, text, str, str2, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    a(MobSDK.getContext(), title, text, str, str2, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    a(MobSDK.getContext(), title, text, str, str2, "", scence, kVar);
                    return;
                } else {
                    a(MobSDK.getContext(), title, text, str, str2, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 6:
                String shortLintk3 = platformB.getShortLintk(url, false);
                kVar.a().setUrl(shortLintk3);
                if (imagePath != null && imagePath.length() > 0) {
                    a(MobSDK.getContext(), title, text, shortLintk3, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    a(MobSDK.getContext(), title, text, shortLintk3, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    a(MobSDK.getContext(), title, text, shortLintk3, "", scence, kVar);
                    return;
                } else {
                    a(MobSDK.getContext(), title, text, shortLintk3, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 7:
                if (scence == 1) {
                    throw new Throwable("WechatMoments does not support SAHRE_APP");
                }
                if (scence == 2) {
                    throw new Throwable("WechatFavorite does not support SAHRE_APP");
                }
                if (imagePath != null && imagePath.length() > 0) {
                    b(MobSDK.getContext(), title, text, filePath, extInfo, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    b(MobSDK.getContext(), title, text, filePath, extInfo, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    b(MobSDK.getContext(), title, text, filePath, extInfo, "", scence, kVar);
                    return;
                } else {
                    b(MobSDK.getContext(), title, text, filePath, extInfo, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 8:
                if (scence == 1) {
                    throw new Throwable("WechatMoments does not support SHARE_FILE");
                }
                if (imagePath != null && imagePath.length() > 0) {
                    c(MobSDK.getContext(), title, text, filePath, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    c(MobSDK.getContext(), title, text, filePath, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    c(MobSDK.getContext(), title, text, a(new File(filePath)), "", scence, kVar);
                    return;
                } else {
                    c(MobSDK.getContext(), title, text, filePath, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 9:
                if (scence == 1) {
                    throw new Throwable("WechatMoments does not support SHARE_EMOJI");
                }
                if (scence == 2) {
                    throw new Throwable("WechatFavorite does not support SHARE_EMOJI");
                }
                if (imagePath != null && imagePath.length() > 0) {
                    c(MobSDK.getContext(), title, text, imagePath, scence, kVar);
                    return;
                }
                if (imageUrl != null && imageUrl.length() > 0) {
                    c(MobSDK.getContext(), title, text, new NetworkHelper().downloadCache(MobSDK.getContext(), imageUrl, "images", true, null), scence, kVar);
                    return;
                } else if (imageData == null || imageData.isRecycled()) {
                    c(MobSDK.getContext(), title, text, "", scence, kVar);
                    return;
                } else {
                    b(MobSDK.getContext(), title, text, imageData, scence, kVar);
                    return;
                }
            case 11:
                if (scence == 1) {
                    throw new Throwable("WechatMoments does not support SAHRE_WXMINIPROGRAM");
                }
                if (scence == 2) {
                    throw new Throwable("WechatFavorite does not support SAHRE_WXMINIPROGRAM");
                }
                if (TextUtils.isEmpty(this.d)) {
                    platformActionListenerC.onError(platformB, 9, new Throwable("checkArgs fail, UserName or Path is invalid"));
                    return;
                }
                String shortLintk4 = platformB.getShortLintk(url, false);
                kVar.a().setUrl(shortLintk4);
                if (imagePath != null && imagePath.length() > 0) {
                    a(MobSDK.getContext(), shortLintk4, this.d, this.e, title, text, imagePath, scence, kVar);
                    return;
                }
                if (imageData != null && !imageData.isRecycled()) {
                    a(MobSDK.getContext(), shortLintk4, this.d, this.e, title, text, imageData, scence, kVar);
                    return;
                } else if (imageUrl == null || imageUrl.length() <= 0) {
                    a(MobSDK.getContext(), shortLintk4, this.d, this.e, title, text, "", scence, kVar);
                    return;
                } else {
                    a(MobSDK.getContext(), shortLintk4, this.d, this.e, title, text, BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl), scence, kVar);
                    return;
                }
            case 12:
                if (TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.e)) {
                    platformActionListenerC.onError(platformB, 9, new Throwable("checkArgs fail, UserName or Path is invalid"));
                    return;
                } else {
                    a(this.d, this.e);
                    return;
                }
        }
    }

    public boolean d() {
        return this.f3116b.c();
    }

    public final int e() {
        if (!new Wechat().isClientValid()) {
            return 0;
        }
        try {
            return MobSDK.getContext().getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getInt("com.tencent.mm.BuildInfo.OPEN_SDK_VERSION", 0);
        } catch (Exception e) {
            SSDKLog.b().d("WechatHelper getWXAppSupportAPI() get from metaData failed : " + e, new Object[0]);
            return 0;
        }
    }

    public boolean f() {
        String str;
        int i;
        try {
            str = MobSDK.getContext().getPackageManager().getPackageInfo("com.tencent.mm", 0).versionName;
            SSDKLog.b().i("wechat versionName ==>> " + str, new Object[0]);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            str = "0";
        }
        String[] strArrSplit = str.split(HXBridgeUtil.UNDERLINE_STR)[0].split("\\.");
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            try {
                iArr[i2] = ResHelper.parseInt(strArrSplit[i2]);
            } catch (Throwable th2) {
                SSDKLog.b().d(th2);
                iArr[i2] = 0;
            }
        }
        return length >= 3 && (((i = iArr[0]) == 7 && iArr[1] == 0 && iArr[2] >= 13) || i >= 8);
    }

    public boolean g() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public void b(k kVar) throws Throwable {
        this.f3117c = kVar;
        g gVar = new g();
        Platform.ShareParams shareParamsA = kVar.a();
        String strValueOf = String.valueOf(shareParamsA.getWxTemplateid());
        String strValueOf2 = String.valueOf(shareParamsA.getWxReserved());
        int scence = shareParamsA.getScence();
        gVar.f3098b = strValueOf;
        gVar.f3097a = scence;
        gVar.f3099c = strValueOf2;
        this.f3116b.a(gVar);
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(k kVar) throws Throwable {
        this.f3117c = kVar;
        a aVar = new a();
        aVar.f3087a = "snsapi_userinfo";
        aVar.f3088b = "sharesdk_wechat_auth";
        this.f3116b.a((m) aVar, false);
    }

    public void a(k kVar, Platform.ShareParams shareParams, PlatformActionListener platformActionListener) throws Throwable {
        Platform platformB = kVar.b();
        String str = ((Integer) shareParams.get(com.umeng.ccg.a.j, Integer.class)).intValue() == 1 ? "com.tencent.mm.ui.tools.ShareToTimeLineUI" : "com.tencent.mm.ui.tools.ShareImgUI";
        cn.sharesdk.framework.utils.g gVar = new cn.sharesdk.framework.utils.g();
        gVar.a("com.tencent.mm", str);
        gVar.a(shareParams, platformB);
        HashMap<String, Object> map = new HashMap<>();
        map.put("ShareParams", shareParams);
        platformActionListener.onComplete(platformB, 9, map);
    }

    public boolean b() {
        return this.f3116b.a();
    }

    private void b(Context context, String str, String str2, String str3, int i, k kVar) throws Throwable {
        WXImageObject wXImageObject = new WXImageObject();
        if (Build.VERSION.SDK_INT >= 24) {
            wXImageObject.imagePath = a(new File(str3));
        } else {
            wXImageObject.imagePath = str3;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        if (i != 0) {
            wXMediaMessage.title = str;
            wXMediaMessage.description = str2;
        }
        wXMediaMessage.thumbData = a(context, str3, false);
        a(wXMediaMessage, "img", i, kVar);
    }

    private void a(String str, String str2, int i, k kVar) throws Throwable {
        WXTextObject wXTextObject = new WXTextObject();
        wXTextObject.text = str2;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.mediaObject = wXTextObject;
        wXMediaMessage.description = str2;
        a(wXMediaMessage, "text", i, kVar);
    }

    private void b(Context context, String str, String str2, String str3, String str4, int i, k kVar) throws Throwable {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXWebpageObject;
        if (str4 != null && new File(str4).exists()) {
            byte[] bArrA = a(context, str4, false);
            wXMediaMessage.thumbData = bArrA;
            if (bArrA != null) {
                if (bArrA.length > 32768) {
                    throw new RuntimeException("checkArgs fail, thumbData is too large: " + wXMediaMessage.thumbData.length + " > 32768");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        }
        a(wXMediaMessage, "webpage", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, int i, k kVar) throws Throwable {
        WXImageObject wXImageObject = new WXImageObject();
        if (f()) {
            if (g()) {
                String strA = a(new File(str3));
                wXImageObject.imagePath = strA;
                SSDKLog.b().w("ShareSDK share file with FileProvider path is: " + strA);
            }
        } else if (kVar.c() != null) {
            kVar.c().onError(kVar.b(), 9, new Throwable("Wecaht Version is not new"));
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        if (i != 0) {
            wXMediaMessage.title = str;
            wXMediaMessage.description = str2;
        }
        wXMediaMessage.thumbData = a(context, str3, false);
        a(wXMediaMessage, "img", i, kVar);
    }

    private void b(Context context, String str, String str2, String str3, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXWebpageObject;
        if (bitmap != null && !bitmap.isRecycled()) {
            byte[] bArrA = a(context, bitmap, false);
            wXMediaMessage.thumbData = bArrA;
            if (bArrA != null) {
                if (bArrA.length > 32768) {
                    throw new RuntimeException("checkArgs fail, thumbData is too large: " + wXMediaMessage.thumbData.length + " > 32768");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        }
        a(wXMediaMessage, "webpage", i, kVar);
    }

    private void a(Context context, String str, String str2, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXImageObject wXImageObject = new WXImageObject();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        wXImageObject.imageData = byteArrayOutputStream.toByteArray();
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        if (i != 0) {
            wXMediaMessage.title = str;
            wXMediaMessage.description = str2;
        }
        wXMediaMessage.thumbData = a(context, bitmap, false);
        a(wXMediaMessage, "img", i, kVar);
    }

    private void b(Context context, String str, String str2, String str3, String str4, String str5, int i, k kVar) throws Throwable {
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.filePath = str3;
        wXAppExtendObject.extInfo = str4;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXAppExtendObject;
        wXMediaMessage.thumbData = a(context, str5, false);
        a(wXMediaMessage, "appdata", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, String str4, String str5, int i, k kVar) throws Throwable {
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = str4;
        wXMusicObject.musicDataUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.thumbData = a(context, str5, false);
        a(wXMediaMessage, "music", i, kVar);
    }

    private void b(Context context, String str, String str2, String str3, String str4, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.filePath = str3;
        wXAppExtendObject.extInfo = str4;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXAppExtendObject;
        wXMediaMessage.thumbData = a(context, bitmap, false);
        a(wXMediaMessage, "appdata", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, String str4, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = str4;
        wXMusicObject.musicDataUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.thumbData = a(context, bitmap, false);
        a(wXMediaMessage, "music", i, kVar);
    }

    private void b(Context context, String str, String str2, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXEmojiObject wXEmojiObject = new WXEmojiObject();
        byte[] bArrA = a(context, bitmap, false);
        wXEmojiObject.emojiData = bArrA;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.mediaObject = wXEmojiObject;
        wXMediaMessage.description = str2;
        wXMediaMessage.thumbData = bArrA;
        a(wXMediaMessage, "emoji", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, String str4, int i, k kVar) throws Throwable {
        WXVideoObject wXVideoObject = new WXVideoObject();
        wXVideoObject.videoUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXVideoObject;
        wXMediaMessage.thumbData = a(context, str4, false);
        a(wXMediaMessage, "video", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXVideoObject wXVideoObject = new WXVideoObject();
        wXVideoObject.videoUrl = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXVideoObject;
        wXMediaMessage.thumbData = a(context, bitmap, false);
        a(wXMediaMessage, "video", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, String str4, String str5, Bitmap bitmap, int i, k kVar) throws Throwable {
        String str6;
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.webpageUrl = str;
        if (!TextUtils.isEmpty(str2) && str2.endsWith("@app")) {
            wXMiniProgramObject.userName = str2;
        } else {
            wXMiniProgramObject.userName = str2 + "@app";
        }
        if (!TextUtils.isEmpty(str3)) {
            String[] strArrSplit = str3.split("\\?");
            if (strArrSplit.length > 1) {
                str6 = strArrSplit[0] + ".html?" + strArrSplit[1];
            } else {
                str6 = strArrSplit[0] + ".html";
            }
            wXMiniProgramObject.path = str6;
            wXMiniProgramObject.withShareTicket = this.f;
            wXMiniProgramObject.miniprogramType = this.g;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str4;
        wXMediaMessage.mediaObject = wXMiniProgramObject;
        wXMediaMessage.description = str5;
        if (bitmap != null && !bitmap.isRecycled()) {
            byte[] bArrA = a(context, bitmap, true);
            wXMediaMessage.thumbData = bArrA;
            if (bArrA != null) {
                if (bArrA.length > 131072) {
                    throw new RuntimeException("checkArgs fail, thumbData is too large: " + wXMediaMessage.thumbData.length + " > 131072");
                }
            } else {
                throw new RuntimeException("checkArgs fail, thumbData is null");
            }
        }
        a(wXMediaMessage, "webpage", i, kVar);
    }

    private void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i, k kVar) throws Throwable {
        String str7;
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.miniprogramType = this.g;
        wXMiniProgramObject.webpageUrl = str;
        if (!TextUtils.isEmpty(str2) && str2.endsWith("@app")) {
            wXMiniProgramObject.userName = str2;
        } else {
            wXMiniProgramObject.userName = str2 + "@app";
        }
        if (!TextUtils.isEmpty(str3)) {
            String[] strArrSplit = str3.split("\\?");
            if (strArrSplit.length > 1) {
                str7 = strArrSplit[0] + ".html?" + strArrSplit[1];
            } else {
                str7 = strArrSplit[0] + ".html";
            }
            wXMiniProgramObject.path = str7;
            wXMiniProgramObject.withShareTicket = this.f;
            wXMiniProgramObject.miniprogramType = this.g;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str4;
        wXMediaMessage.mediaObject = wXMiniProgramObject;
        wXMediaMessage.description = str5;
        wXMediaMessage.thumbData = a(context, str6, true);
        a(wXMediaMessage, "webpage", i, kVar);
    }

    private void c(Context context, String str, String str2, String str3, String str4, int i, k kVar) throws Throwable {
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.filePath = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        if (!TextUtils.isEmpty(str)) {
            wXMediaMessage.title = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            wXMediaMessage.description = str2;
        }
        wXMediaMessage.mediaObject = wXFileObject;
        if (!TextUtils.isEmpty(str4)) {
            wXMediaMessage.thumbData = a(context, str4, false);
        }
        a(wXMediaMessage, "filedata", i, kVar);
    }

    private void c(Context context, String str, String str2, String str3, Bitmap bitmap, int i, k kVar) throws Throwable {
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.filePath = str3;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.description = str2;
        wXMediaMessage.mediaObject = wXFileObject;
        wXMediaMessage.thumbData = a(context, bitmap, false);
        a(wXMediaMessage, "filedata", i, kVar);
    }

    private void a(String str, String str2) throws Throwable {
        i.a aVar = new i.a();
        aVar.f3108a = str;
        aVar.f3109b = str2;
        aVar.f3110c = this.g;
        this.f3116b.b(aVar);
    }

    private byte[] a(Context context, String str, boolean z) throws Throwable {
        if (new File(str).exists()) {
            return a(context, BitmapHelper.getBitmap(str), BitmapHelper.getBmpFormat(str), z);
        }
        throw new FileNotFoundException();
    }

    private void c(Context context, String str, String str2, String str3, int i, k kVar) throws Throwable {
        WXEmojiObject wXEmojiObject = new WXEmojiObject();
        if (Build.VERSION.SDK_INT >= 24) {
            wXEmojiObject.emojiPath = a(new File(str3));
        } else {
            wXEmojiObject.emojiPath = str3;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = str;
        wXMediaMessage.mediaObject = wXEmojiObject;
        wXMediaMessage.description = str2;
        wXMediaMessage.thumbData = a(context, str3, false);
        a(wXMediaMessage, "emoji", i, kVar);
    }

    private byte[] a(Context context, Bitmap bitmap, boolean z) throws Throwable {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                return a(context, bitmap, Bitmap.CompressFormat.PNG, z);
            }
            throw new RuntimeException("checkArgs fail, thumbData is recycled");
        }
        throw new RuntimeException("checkArgs fail, thumbData is null");
    }

    private byte[] a(Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat, boolean z) throws Throwable {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(compressFormat, 100, byteArrayOutputStream);
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                int length = byteArray.length;
                int i = z ? 131072 : 32768;
                while (length > i) {
                    bitmap = a(bitmap, ((double) length) / ((double) i));
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    bitmap.compress(compressFormat, 100, byteArrayOutputStream2);
                    byteArrayOutputStream2.flush();
                    byteArrayOutputStream2.close();
                    byteArray = byteArrayOutputStream2.toByteArray();
                    length = byteArray.length;
                }
                return byteArray;
            }
            throw new RuntimeException("checkArgs fail, thumbData is recycled");
        }
        throw new RuntimeException("checkArgs fail, thumbData is null");
    }

    public boolean c(String str) {
        return this.f3116b.a(str);
    }

    public boolean c() {
        return this.f3116b.b();
    }

    private Bitmap a(Bitmap bitmap, double d) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        double dSqrt = Math.sqrt(d);
        return Bitmap.createScaledBitmap(bitmap, (int) (((double) width) / dSqrt), (int) (((double) height) / dSqrt), true);
    }

    public boolean a(WechatHandlerActivity wechatHandlerActivity) {
        return this.f3116b.a(wechatHandlerActivity, this.f3117c);
    }

    private void a(WXMediaMessage wXMediaMessage, String str, int i, k kVar) throws Throwable {
        Class<?> cls;
        String str2 = DeviceHelper.getInstance(MobSDK.getContext()).getPackageName() + MMessageActV2.DEFAULT_ENTRY_CLASS_NAME;
        try {
            cls = Class.forName(str2);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            cls = null;
        }
        if (cls != null && !WechatHandlerActivity.class.isAssignableFrom(cls)) {
            new Throwable(str2 + " does not extend from " + WechatHandlerActivity.class.getName()).printStackTrace();
        }
        d dVar = new d();
        dVar.e = str + System.currentTimeMillis();
        dVar.f3093a = wXMediaMessage;
        dVar.f3094b = i;
        this.f3117c = kVar;
        this.f3116b.a(dVar, wXMediaMessage.mediaObject instanceof WXMiniProgramObject);
    }

    public String a(File file) {
        String packageName;
        if (file != null && file.exists()) {
            try {
                packageName = MobSDK.getContext().getPackageName();
            } catch (Throwable th) {
                SSDKLog.b().d("get packagename is catch: " + th, new Object[0]);
                packageName = null;
            }
            if (packageName != null) {
                Uri uriA = ShareSDKFileProvider.a(MobSDK.getContext(), packageName + ".cn.sharesdk.ShareSDKFileProvider", file);
                MobSDK.getContext().grantUriPermission("com.tencent.mm", uriA, 1);
                return uriA.toString();
            }
        }
        return null;
    }
}
