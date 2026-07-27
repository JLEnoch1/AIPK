package defpackage;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g11 implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f21419b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21420a = "flutter_video_info";

    String a(int i, MediaMetadataRetriever mediaMetadataRetriever) {
        try {
            return mediaMetadataRetriever.extractMetadata(i);
        } catch (Exception unused) {
            return null;
        }
    }

    String b(String str) {
        String strA;
        double length;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        String strA6;
        String strA7;
        String strA8;
        String strA9;
        File file = new File(str);
        boolean zExists = file.exists();
        if (zExists) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(f21419b, Uri.fromFile(file));
            } catch (Exception e) {
                e.printStackTrace();
            }
            strA = a(3, mediaMetadataRetriever);
            strA3 = a(5, mediaMetadataRetriever);
            try {
                strA3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSS", Locale.getDefault()).parse(strA3));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            strA4 = a(12, mediaMetadataRetriever);
            strA5 = a(23, mediaMetadataRetriever);
            strA6 = a(25, mediaMetadataRetriever);
            strA7 = a(9, mediaMetadataRetriever);
            strA8 = a(18, mediaMetadataRetriever);
            strA9 = a(19, mediaMetadataRetriever);
            length = file.length();
            strA2 = a(24, mediaMetadataRetriever);
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } else {
            strA = "";
            length = 0.0d;
            strA2 = "";
            strA3 = strA2;
            strA4 = strA3;
            strA5 = strA4;
            strA6 = strA5;
            strA7 = strA6;
            strA8 = strA7;
            strA9 = strA8;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(FileAttachment.KEY_PATH, str);
            jSONObject.put("mimetype", strA4);
            jSONObject.put("author", strA);
            jSONObject.put("date", strA3);
            jSONObject.put(MediaFormat.KEY_WIDTH, strA8);
            jSONObject.put(MediaFormat.KEY_HEIGHT, strA9);
            jSONObject.put(MapController.LOCATION_LAYER_TAG, strA5);
            jSONObject.put("framerate", strA6);
            jSONObject.put("duration", strA7);
            jSONObject.put("filesize", length);
            jSONObject.put("orientation", strA2);
            jSONObject.put("isfileexist", zExists);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return jSONObject.toString();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_video_info").setMethodCallHandler(new g11());
        f21419b = flutterPluginBinding.getApplicationContext();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        if (methodCall.method.equals("getVidInfo")) {
            result.success(b((String) methodCall.argument(FileAttachment.KEY_PATH)));
        } else {
            result.notImplemented();
        }
    }
}
