package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public class x74 implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static String d = "ThumbnailPlugin";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f27670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f27671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MethodChannel f27672c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f27674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f27675c;
        final /* synthetic */ HashMap d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;
        final /* synthetic */ int i;
        final /* synthetic */ MethodChannel.Result j;

        a(String str, Map map, String str2, HashMap map2, int i, int i2, int i3, int i4, int i5, MethodChannel.Result result) {
            this.f27673a = str;
            this.f27674b = map;
            this.f27675c = str2;
            this.d = map2;
            this.e = i;
            this.f = i2;
            this.g = i3;
            this.h = i4;
            this.i = i5;
            this.j = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objD;
            Object obj = null;
            boolean z = false;
            try {
                boolean z2 = true;
                if (this.f27673a.equals("file")) {
                    objD = x74.this.e(this.f27675c, this.d, (String) this.f27674b.get(FileAttachment.KEY_PATH), this.e, this.f, this.g, this.h, this.i);
                } else if (this.f27673a.equals("data")) {
                    objD = x74.this.d(this.f27675c, this.d, this.e, this.f, this.g, this.h, this.i);
                } else {
                    objD = null;
                    z2 = false;
                }
                e = null;
                obj = objD;
                z = z2;
            } catch (Exception e) {
                e = e;
            }
            x74.this.i(this.j, obj, z, e);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f27677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Exception f27678c;
        final /* synthetic */ Object d;

        b(boolean z, MethodChannel.Result result, Exception exc, Object obj) {
            this.f27676a = z;
            this.f27677b = result;
            this.f27678c = exc;
            this.d = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f27676a) {
                this.f27677b.notImplemented();
                return;
            }
            Exception exc = this.f27678c;
            if (exc == null) {
                this.f27677b.success(this.d);
            } else {
                exc.printStackTrace();
                this.f27677b.error("exception", this.f27678c.getMessage(), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] d(String str, HashMap<String, String> map, int i, int i2, int i3, int i4, int i5) {
        Bitmap bitmapF = f(str, map, i2, i3, i4);
        bitmapF.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapF.compress(h(i), i5, byteArrayOutputStream);
        bitmapF.recycle();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str, HashMap<String, String> map, String str2, int i, int i2, int i3, int i4, int i5) {
        byte[] bArrD = d(str, map, i, i2, i3, i4, i5);
        String strG = g(i);
        String str3 = str.substring(0, str.lastIndexOf(".") + 1) + strG;
        String absolutePath = (str2 != null || (str.startsWith(HXBridgeUtil.SPLIT_MARK) || str.startsWith("file://"))) ? str2 : this.f27670a.getCacheDir().getAbsolutePath();
        if (absolutePath != null) {
            if (absolutePath.endsWith(strG)) {
                str3 = absolutePath;
            } else {
                int iLastIndexOf = str3.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
                if (absolutePath.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                    str3 = absolutePath + str3.substring(iLastIndexOf + 1);
                } else {
                    str3 = absolutePath + str3.substring(iLastIndexOf);
                }
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str3);
            fileOutputStream.write(bArrD);
            fileOutputStream.close();
            Log.d(d, String.format("buildThumbnailFile( written:%d )", Integer.valueOf(bArrD.length)));
            return str3;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private static String g(int i) {
        return i != 1 ? i != 2 ? "jpg" : "webp" : "png";
    }

    private static Bitmap.CompressFormat h(int i) {
        return i != 1 ? i != 2 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(MethodChannel.Result result, Object obj, boolean z, Exception exc) {
        j(new b(z, result, exc, obj));
    }

    private static void j(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    private static void k(String str, MediaMetadataRetriever mediaMetadataRetriever) throws IOException {
        mediaMetadataRetriever.setDataSource(new FileInputStream(new File(str).getAbsolutePath()).getFD());
    }

    public Bitmap f(String str, HashMap<String, String> map, int i, int i2, int i3) {
        Bitmap bitmapCreateScaledBitmap;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                if (str.startsWith(HXBridgeUtil.SPLIT_MARK)) {
                    k(str, mediaMetadataRetriever);
                } else if (str.startsWith("file://")) {
                    k(str.substring(7), mediaMetadataRetriever);
                } else {
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    mediaMetadataRetriever.setDataSource(str, map);
                }
                if (i == 0 && i2 == 0) {
                    bitmapCreateScaledBitmap = mediaMetadataRetriever.getFrameAtTime(i3 * 1000, 3);
                } else if (Build.VERSION.SDK_INT < 27 || i == 0 || i2 == 0) {
                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(i3 * 1000, 3);
                    if (frameAtTime != null) {
                        int width = frameAtTime.getWidth();
                        int height = frameAtTime.getHeight();
                        if (i2 == 0) {
                            i2 = Math.round((i / height) * width);
                        }
                        if (i == 0) {
                            i = Math.round((i2 / width) * height);
                        }
                        Log.d(d, String.format("original w:%d, h:%d => %d, %d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(i2), Integer.valueOf(i)));
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, i2, i, true);
                    } else {
                        bitmapCreateScaledBitmap = frameAtTime;
                    }
                } else {
                    bitmapCreateScaledBitmap = mediaMetadataRetriever.getScaledFrameAtTime(i3 * 1000, 3, i2, i);
                }
                try {
                    mediaMetadataRetriever.release();
                    return bitmapCreateScaledBitmap;
                } catch (IOException | RuntimeException e) {
                    e.printStackTrace();
                    return bitmapCreateScaledBitmap;
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException | RuntimeException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                return null;
            } catch (RuntimeException e5) {
                e = e5;
                e.printStackTrace();
                return null;
            }
            return null;
        } catch (IllegalArgumentException e6) {
            e6.printStackTrace();
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e7) {
                e = e7;
                e.printStackTrace();
                return null;
            } catch (RuntimeException e8) {
                e = e8;
                e.printStackTrace();
                return null;
            }
            return null;
        } catch (RuntimeException e9) {
            e9.printStackTrace();
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e10) {
                e = e10;
                e.printStackTrace();
                return null;
            } catch (RuntimeException e11) {
                e = e11;
                e.printStackTrace();
                return null;
            }
            return null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f27670a = flutterPluginBinding.getApplicationContext();
        this.f27671b = Executors.newCachedThreadPool();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "plugins.justsoft.xyz/video_thumbnail");
        this.f27672c = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f27672c.setMethodCallHandler(null);
        this.f27672c = null;
        this.f27671b.shutdown();
        this.f27671b = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        String str = (String) map.get("video");
        HashMap map2 = (HashMap) map.get("headers");
        int iIntValue = ((Integer) map.get("format")).intValue();
        int iIntValue2 = ((Integer) map.get("maxh")).intValue();
        int iIntValue3 = ((Integer) map.get("maxw")).intValue();
        int iIntValue4 = ((Integer) map.get("timeMs")).intValue();
        int iIntValue5 = ((Integer) map.get("quality")).intValue();
        this.f27671b.execute(new a(methodCall.method, map, str, map2, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, result));
    }
}
