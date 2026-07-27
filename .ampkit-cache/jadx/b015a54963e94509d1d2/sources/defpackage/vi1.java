package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import kotlin.text.p;

/* JADX INFO: loaded from: classes3.dex */
public final class vi1 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f27126c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f27127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f27128b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final Uri a(String str, String str2) {
        ContentResolver contentResolver;
        if (str2 == null) {
            str2 = String.valueOf(System.currentTimeMillis());
        }
        if (Build.VERSION.SDK_INT < 29) {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES);
            if (!file.exists()) {
                file.mkdir();
            }
            if (str.length() > 0) {
                str2 = str2 + '.' + str;
            }
            Uri uriFromFile = Uri.fromFile(new File(file, str2));
            pn1.e(uriFromFile, "fromFile(File(appDir, fileName))");
            return uriFromFile;
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        String strB = b(str);
        Uri uriInsert = null;
        if (!TextUtils.isEmpty(strB)) {
            contentValues.put("mime_type", strB);
            pn1.c(strB);
            if (p.z(strB, "video", false, 2, null)) {
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
            }
        }
        Context context = this.f27127a;
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            uriInsert = contentResolver.insert(uri, contentValues);
        }
        pn1.c(uriInsert);
        return uriInsert;
    }

    private final String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase();
        pn1.e(lowerCase, "(this as java.lang.String).toLowerCase()");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    private final void c(Context context, BinaryMessenger binaryMessenger) {
        this.f27127a = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "image_gallery_saver");
        this.f27128b = methodChannel;
        pn1.c(methodChannel);
        methodChannel.setMethodCallHandler(this);
    }

    private final HashMap<String, Object> d(String str, String str2) {
        ContentResolver contentResolver;
        Context context = this.f27127a;
        try {
            File file = new File(str);
            Uri uriA = a(uw0.e(file), str2);
            OutputStream outputStreamOpenOutputStream = (context == null || (contentResolver = context.getContentResolver()) == null) ? null : contentResolver.openOutputStream(uriA);
            pn1.c(outputStreamOpenOutputStream);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                outputStreamOpenOutputStream.write(bArr, 0, i);
            }
            outputStreamOpenOutputStream.flush();
            outputStreamOpenOutputStream.close();
            fileInputStream.close();
            pn1.c(context);
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriA));
            String string = uriA.toString();
            pn1.e(string, "fileUri.toString()");
            return new qb3(string.length() > 0, uriA.toString(), null).a();
        } catch (IOException e) {
            return new qb3(false, null, e.toString()).a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final HashMap<String, Object> e(Bitmap bitmap, int i, String str) {
        OutputStream outputStreamOpenOutputStream;
        Context context = this.f27127a;
        Uri uriA = a("jpg", str);
        if (context != null) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                outputStreamOpenOutputStream = contentResolver != null ? contentResolver.openOutputStream(uriA) : null;
            } catch (IOException e) {
                return new qb3(false, null, e.toString()).a();
            }
        }
        pn1.c(outputStreamOpenOutputStream);
        System.out.println((Object) ("ImageGallerySaverPlugin " + i));
        bitmap.compress(Bitmap.CompressFormat.JPEG, i, outputStreamOpenOutputStream);
        outputStreamOpenOutputStream.flush();
        outputStreamOpenOutputStream.close();
        pn1.c(context);
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriA));
        bitmap.recycle();
        String string = uriA.toString();
        pn1.e(string, "fileUri.toString()");
        return new qb3(string.length() > 0, uriA.toString(), null).a();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "binding.applicationContext");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "binding.binaryMessenger");
        c(applicationContext, binaryMessenger);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        this.f27127a = null;
        MethodChannel methodChannel = this.f27128b;
        pn1.c(methodChannel);
        methodChannel.setMethodCallHandler(null);
        this.f27128b = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Integer num;
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        if (!pn1.a(methodCall.method, "saveImageToGallery")) {
            if (!pn1.a(methodCall.method, "saveFileToGallery")) {
                result.notImplemented();
                return;
            }
            String str = (String) methodCall.argument("file");
            if (str == null) {
                return;
            }
            result.success(d(str, (String) methodCall.argument("name")));
            return;
        }
        byte[] bArr = (byte[]) methodCall.argument("imageBytes");
        if (bArr == null || (num = (Integer) methodCall.argument("quality")) == null) {
            return;
        }
        int iIntValue = num.intValue();
        String str2 = (String) methodCall.argument("name");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        pn1.e(bitmapDecodeByteArray, "decodeByteArray(image, 0, image.size)");
        result.success(e(bitmapDecodeByteArray, iIntValue, str2));
    }
}
