package cn.sharesdk.alipay.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.i;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.ResHelper;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f2596b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f2597a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2598c;

    private d() {
    }

    public static d a() {
        if (f2596b == null) {
            f2596b = new d();
        }
        return f2596b;
    }

    public void a(String str) {
        try {
            this.f2598c = str;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }

    public void a(final String str, final ShareSDKCallback<Boolean> shareSDKCallback, final int i) {
        DH.requester(MobSDK.getContext()).getPInfoForce(true, str, 64).request(new DH.DHResponder() { // from class: cn.sharesdk.alipay.utils.d.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    PackageInfo pInfoForce = dHResponse.getPInfoForce(new int[0]);
                    if (pInfoForce == null) {
                        pInfoForce = i.a(str, 64);
                    }
                    if (pInfoForce == null) {
                        ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                        if (shareSDKCallback2 != null) {
                            shareSDKCallback2.onCallback(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    int i2 = pInfoForce.versionCode;
                    ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                    if (shareSDKCallback3 != null) {
                        shareSDKCallback3.onCallback(Boolean.valueOf(i2 >= i));
                    }
                } catch (Throwable unused) {
                    ShareSDKCallback shareSDKCallback4 = shareSDKCallback;
                    if (shareSDKCallback4 != null) {
                        shareSDKCallback4.onCallback(Boolean.FALSE);
                    }
                }
            }
        });
    }

    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("alipay_message_content");
        int intExtra = intent.getIntExtra("alipay_message_sdkVersion", 0);
        String stringExtra2 = intent.getStringExtra("alipay_message_appPackage");
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            return;
        }
        byte[] byteArrayExtra = intent.getByteArrayExtra("alipay_message_checksum");
        StringBuffer stringBuffer = new StringBuffer();
        if (stringExtra != null) {
            stringBuffer.append(stringExtra);
        }
        stringBuffer.append(intExtra);
        stringBuffer.append(stringExtra2);
        stringBuffer.append("alipay");
        if (!a(byteArrayExtra, Data.MD5(stringBuffer.toString().substring(1, 9).getBytes()).getBytes())) {
            SSDKLog.b().d("Alipay checksum fail", new Object[0]);
            return;
        }
        int intExtra2 = intent.getIntExtra("alipay_command_type", 0);
        if (intExtra2 == 1 || intExtra2 == 2) {
            this.f2597a.a(new c(intent.getExtras()));
        }
    }

    public void a(b bVar, int i, PlatformActionListener platformActionListener) throws Throwable {
        this.f2597a = bVar;
        Platform.ShareParams shareParamsA = bVar.a();
        String url = shareParamsA.getUrl();
        String text = shareParamsA.getText();
        String title = shareParamsA.getTitle();
        String imageUrl = shareParamsA.getImageUrl();
        String imagePath = shareParamsA.getImagePath();
        Bitmap imageData = shareParamsA.getImageData();
        int shareType = shareParamsA.getShareType();
        if (shareType == 1) {
            if (i != 1) {
                a(text, i, platformActionListener);
                return;
            }
            throw new RuntimeException("checkArgs fail, alipay moments only support to share webpage");
        }
        if (shareType != 2) {
            if (shareType != 4) {
                return;
            }
            a(title, text, url, imagePath, imageData, imageUrl, i, platformActionListener);
        } else {
            if (i != 1) {
                a(imagePath, imageData, imageUrl, i, platformActionListener);
                return;
            }
            throw new RuntimeException("checkArgs fail, alipay moments only support to share webpage");
        }
    }

    private void a(String str, final int i, final PlatformActionListener platformActionListener) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            this.f2597a.b().getShortLintk(str, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.alipay.utils.d.2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onCallback(String str2) {
                    PlatformActionListener platformActionListener2;
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            PlatformActionListener platformActionListener3 = platformActionListener;
                            if (platformActionListener3 != null) {
                                platformActionListener3.onError(d.this.f2597a.b(), 9, new Throwable("getShortLintk null"));
                                return;
                            }
                            return;
                        }
                        d.this.f2597a.a().setText(str2);
                        if (str2.length() > 10240 && (platformActionListener2 = platformActionListener) != null) {
                            platformActionListener2.onError(d.this.f2597a.b(), 9, new Throwable("The params of text is too long !"));
                        }
                        Bundle bundle = new Bundle();
                        bundle.putInt("alipay_object_sdkVer", 0);
                        bundle.putString("alipay_object_title", null);
                        bundle.putString("alipay_object_description", null);
                        bundle.putByteArray("alipay_object_thumb_data", null);
                        bundle.putString("alipay_object_thumb_url", null);
                        bundle.putString("alipay_object_identifier", "APTextObject");
                        bundle.putString("alipay_textobject_text", str2);
                        d.this.a("text", bundle, i);
                    } catch (Throwable th) {
                        SSDKLog.b().a("s t" + th, new Object[0]);
                    }
                }
            });
            return;
        }
        throw new Throwable("The params of text is empty !");
    }

    private void a(final String str, final String str2, String str3, final String str4, final Bitmap bitmap, final String str5, final int i, final PlatformActionListener platformActionListener) throws Throwable {
        if (str != null && str.length() > 512) {
            throw new Throwable("Alipay share title is too long");
        }
        if (str2 != null && str2.length() > 1024) {
            throw new Throwable("Alipay share description is too long");
        }
        this.f2597a.b().getShortLintk(str3, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.alipay.utils.d.3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(String str6) {
                byte[] bArrA;
                String str7;
                try {
                    if (TextUtils.isEmpty(str6)) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(d.this.f2597a.b(), 9, new Throwable("getShortLintk null"));
                            return;
                        }
                        return;
                    }
                    d.this.f2597a.a().setUrl(str6);
                    Bundle bundle = new Bundle();
                    byte[] bArr = null;
                    if (!TextUtils.isEmpty(str5)) {
                        str7 = str5;
                    } else if (TextUtils.isEmpty(str4) || !new File(str4).exists()) {
                        Bitmap bitmap2 = bitmap;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                            byteArrayOutputStream.flush();
                            byteArrayOutputStream.close();
                            bArrA = d.this.a(MobSDK.getContext(), byteArrayOutputStream.toByteArray());
                            bArr = bArrA;
                            str7 = null;
                        }
                        str7 = null;
                    } else {
                        try {
                            bArrA = d.this.a(MobSDK.getContext(), str4);
                            bArr = bArrA;
                            str7 = null;
                        } catch (Throwable th) {
                            SSDKLog.b().a(th);
                            str7 = null;
                        }
                    }
                    if (bArr != null && bArr.length > 32768) {
                        throw new Throwable("Alipay share thumbData is too large");
                    }
                    bundle.putInt("alipay_object_sdkVer", 0);
                    bundle.putString("alipay_object_title", str);
                    bundle.putString("alipay_object_description", str2);
                    bundle.putByteArray("alipay_object_thumb_data", bArr);
                    bundle.putString("alipay_object_thumb_url", str7);
                    bundle.putString("alipay_object_identifier", "APWebPageObject");
                    bundle.putString("alipay_webpageobject_webpageUrl", str6);
                    d.this.a("webpage", bundle, i);
                } catch (Throwable th2) {
                    SSDKLog.b().a("s w" + th2, new Object[0]);
                }
            }
        });
    }

    private void a(String str, Bitmap bitmap, String str2, int i, PlatformActionListener platformActionListener) throws Throwable {
        byte[] bArr;
        byte[] bArrA;
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("alipay_imageobject_imageUrl", str2);
            bArrA = null;
            bArr = null;
        } else if (!TextUtils.isEmpty(str)) {
            bundle.putString("alipay_imageobject_imagePath", str);
            bArrA = a(MobSDK.getContext(), str);
            bArr = null;
        } else if (bitmap != null && !bitmap.isRecycled()) {
            byte[] bArrA2 = a(bitmap);
            bArr = bArrA2;
            bArrA = a(MobSDK.getContext(), bArrA2);
        } else {
            throw new Throwable("The params of image is empty !");
        }
        if (bArrA != null && bArrA.length > 32768) {
            throw new Throwable("Alipay share thumbData is too large");
        }
        bundle.putInt("alipay_object_sdkVer", 0);
        bundle.putString("alipay_object_title", null);
        bundle.putString("alipay_object_description", null);
        bundle.putByteArray("alipay_object_thumb_data", bArrA);
        bundle.putString("alipay_object_thumb_url", null);
        bundle.putString("alipay_object_identifier", "APImageObject");
        bundle.putByteArray("alipay_imageobject_imageData", bArr);
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        a("image", bundle, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] a(Context context, byte[] bArr) throws Throwable {
        Bitmap.CompressFormat bmpFormat = BitmapHelper.getBmpFormat(bArr);
        int iDipToPx = ResHelper.dipToPx(context, 120);
        if (Bitmap.CompressFormat.PNG == bmpFormat) {
            iDipToPx = ResHelper.dipToPx(context, 90);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (bArr.length > 32768) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            options.inSampleSize = a(options, iDipToPx, iDipToPx);
        }
        options.inJustDecodeBounds = false;
        return a(context, BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options), bmpFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] a(Context context, String str) throws Throwable {
        File file = new File(str);
        if (file.exists()) {
            Bitmap.CompressFormat bmpFormat = BitmapHelper.getBmpFormat(str);
            int iDipToPx = ResHelper.dipToPx(context, 120);
            if (Bitmap.CompressFormat.PNG == bmpFormat) {
                iDipToPx = ResHelper.dipToPx(context, 90);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (file.length() > PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                options.inSampleSize = a(options, iDipToPx, iDipToPx);
            }
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            if (bitmapDecodeFile != null) {
                return a(context, bitmapDecodeFile, bmpFormat);
            }
            file.delete();
            throw new RuntimeException("checkArgs fail, thumbData is null");
        }
        throw new FileNotFoundException();
    }

    private byte[] a(Context context, Bitmap bitmap, Bitmap.CompressFormat compressFormat) throws Throwable {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                int i = 120;
                while (i > 40 && a(bitmap, compressFormat) > 32768) {
                    int iDipToPx = ResHelper.dipToPx(context, i);
                    i -= 5;
                    bitmap = a(bitmap, iDipToPx);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(compressFormat, 100, byteArrayOutputStream);
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            throw new RuntimeException("checkArgs fail, thumbData is recycled");
        }
        throw new RuntimeException("checkArgs fail, thumbData is null");
    }

    private static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth / 2;
        int i5 = i3 / 2;
        int i6 = 1;
        while (true) {
            if (i4 / i6 <= i && i5 / i6 <= i2) {
                return i6 + 2;
            }
            i6 *= 2;
        }
    }

    private int a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        int size = byteArrayOutputStream.size();
        byteArrayOutputStream.close();
        return size;
    }

    private Bitmap a(Bitmap bitmap, int i) {
        double d;
        double d2;
        double d3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height > i || width > i) {
            if (height > width) {
                d = i;
                d2 = height;
            } else {
                d = i;
                d2 = width;
            }
            d3 = d / d2;
        } else {
            d3 = 1.0d;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (((double) width) * d3), (int) (d3 * ((double) height)), true);
    }

    private byte[] a(Bitmap bitmap) {
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Exception e) {
            e.printStackTrace();
            return byteArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Bundle bundle, int i) throws Throwable {
        String str2;
        String str3 = "alipays://sendreq?appid=" + this.f2598c;
        Bundle bundle2 = new Bundle();
        bundle2.putInt("alipay_command_type", 1);
        bundle2.putString("alipay_basereq_transaction", str + System.currentTimeMillis());
        bundle2.putAll(bundle);
        bundle2.putInt("alipay_sendmessag_req_scene", i);
        if (MobSDK.getContext() != null && (str2 = this.f2598c) != null && str2.length() != 0) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startapp?appId=20000167&actionType=outShare"));
            intent.putExtras(bundle2);
            String packageName = MobSDK.getContext().getPackageName();
            intent.putExtra("alipay_message_sdkVersion", 20150630);
            intent.putExtra("alipay_message_appPackage", packageName);
            intent.putExtra("alipay_message_content", str3);
            intent.putExtra("actionType", "outShare");
            intent.putExtra("alipay_message_checksum", a(str3, packageName));
            if (Build.VERSION.SDK_INT > 23) {
                intent.addFlags(268435456).addFlags(134217728);
            } else {
                intent.addFlags(268435456);
            }
            MobSDK.getContext().startActivity(intent);
            SSDKLog.b().a("send alipay message, intent=" + intent, new Object[0]);
            return;
        }
        throw new Throwable("Alipay share send fail, invalid arguments");
    }

    private byte[] a(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(20150630);
        stringBuffer.append(str2);
        stringBuffer.append("alipay");
        return Data.MD5(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }

    private static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0) {
            if (bArr.length != bArr2.length) {
                SSDKLog.b().d("Alipay checkSumConsistent fail, length is different", new Object[0]);
                return false;
            }
            for (int i = 0; i < bArr.length; i++) {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
            }
            return true;
        }
        SSDKLog.b().d("Alipay checkSumConsistent fail, invalid arguments", new Object[0]);
        return false;
    }
}
