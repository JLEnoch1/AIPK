package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.webkit.internal.AssetHelper;
import com.facebook.stetho.dumpapp.Framer;
import com.litepal_n.parser.LitePalParser;
import com.luck.picture.lib.compress.Checker;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b11 implements PlatformView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1972a = "PreviewPlatformView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f1973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MethodChannel f1974c;
    private String d;
    private final String e;
    private final Context f;

    class a implements MethodChannel.MethodCallHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1975a;

        a(Context context) {
            this.f1975a = context;
        }

        @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
            if (methodCall.method.equals("openByOtherApp")) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setAction("android.intent.action.VIEW");
                String str = (String) methodCall.argument("filePath");
                if (str == null || str.isEmpty()) {
                    return;
                }
                File file = new File(str);
                if (file.exists()) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent.addFlags(1);
                        intent.setDataAndType(FileProvider.getUriForFile(this.f1975a, this.f1975a.getApplicationContext().getPackageName() + ".zcy.app.fileprovider", file), b11.this.b(str));
                    } else {
                        intent.setDataAndType(Uri.fromFile(file), b11.this.b(str));
                    }
                    this.f1975a.startActivity(intent);
                    Intent.createChooser(intent, "请选择对应的软件打开该附件！");
                }
            }
        }
    }

    public b11(Context context, BinaryMessenger binaryMessenger, int i, Map<String, Object> map) {
        this.d = String.valueOf(map.get(FileAttachment.KEY_PATH));
        this.e = String.valueOf(map.get("fileName"));
        xs3.f27859a = String.valueOf(map.get("tbsLicenseKey"));
        this.f = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f1973b = frameLayout;
        frameLayout.setBackgroundColor(-1);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "FilePreviewFlutterPlatformView");
        this.f1974c = methodChannel;
        methodChannel.setMethodCallHandler(new a(context));
        c(new File(this.d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(String str) {
        String[] strArrSplit = str.split("\\.");
        byte b2 = 1;
        String lowerCase = strArrSplit[strArrSplit.length - 1].toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase.hashCode()) {
            case -1137141488:
                b2 = !lowerCase.equals("torrent") ? (byte) -1 : (byte) 0;
                break;
            case 99:
                if (!lowerCase.equals(bt.aD)) {
                }
                break;
            case 104:
                if (lowerCase.equals("h")) {
                    b2 = 2;
                    break;
                }
                break;
            case 122:
                if (lowerCase.equals("z")) {
                    b2 = 3;
                    break;
                }
                break;
            case 3315:
                if (lowerCase.equals("gz")) {
                    b2 = 4;
                    break;
                }
                break;
            case 3401:
                if (lowerCase.equals("js")) {
                    b2 = 5;
                    break;
                }
                break;
            case 3633:
                if (lowerCase.equals("rc")) {
                    b2 = 6;
                    break;
                }
                break;
            case 3669:
                if (lowerCase.equals("sh")) {
                    b2 = 7;
                    break;
                }
                break;
            case 52316:
                if (lowerCase.equals("3gp")) {
                    b2 = 8;
                    break;
                }
                break;
            case 96884:
                if (lowerCase.equals("asf")) {
                    b2 = 9;
                    break;
                }
                break;
            case 96980:
                if (lowerCase.equals("avi")) {
                    b2 = 10;
                    break;
                }
                break;
            case 97543:
                if (lowerCase.equals("bin")) {
                    b2 = 11;
                    break;
                }
                break;
            case 97669:
                if (lowerCase.equals("bmp")) {
                    b2 = 12;
                    break;
                }
                break;
            case 98723:
                if (lowerCase.equals("cpp")) {
                    b2 = ei.k;
                    break;
                }
                break;
            case 98822:
                if (lowerCase.equals("csv")) {
                    b2 = ei.l;
                    break;
                }
                break;
            case 99640:
                if (lowerCase.equals("doc")) {
                    b2 = ei.m;
                    break;
                }
                break;
            case 100882:
                if (lowerCase.equals("exe")) {
                    b2 = 16;
                    break;
                }
                break;
            case 102340:
                if (lowerCase.equals("gif")) {
                    b2 = 17;
                    break;
                }
                break;
            case 102575:
                if (lowerCase.equals("gpx")) {
                    b2 = 18;
                    break;
                }
                break;
            case 103649:
                if (lowerCase.equals("htm")) {
                    b2 = 19;
                    break;
                }
                break;
            case 104987:
                if (lowerCase.equals("jar")) {
                    b2 = 20;
                    break;
                }
                break;
            case 105441:
                if (lowerCase.equals("jpg")) {
                    b2 = 21;
                    break;
                }
                break;
            case 106314:
                if (lowerCase.equals("kml")) {
                    b2 = 22;
                    break;
                }
                break;
            case 106447:
                if (lowerCase.equals("m3u")) {
                    b2 = 23;
                    break;
                }
                break;
            case 106458:
                if (lowerCase.equals("m4a")) {
                    b2 = 24;
                    break;
                }
                break;
            case 106459:
                if (lowerCase.equals("m4b")) {
                    b2 = 25;
                    break;
                }
                break;
            case 106473:
                if (lowerCase.equals("m4p")) {
                    b2 = 26;
                    break;
                }
                break;
            case 106478:
                if (lowerCase.equals("m4u")) {
                    b2 = 27;
                    break;
                }
                break;
            case 106479:
                if (lowerCase.equals("m4v")) {
                    b2 = 28;
                    break;
                }
                break;
            case 107332:
                if (lowerCase.equals("log")) {
                    b2 = 29;
                    break;
                }
                break;
            case 108271:
                if (lowerCase.equals("mp2")) {
                    b2 = 30;
                    break;
                }
                break;
            case 108272:
                if (lowerCase.equals("mp3")) {
                    b2 = 31;
                    break;
                }
                break;
            case 108273:
                if (lowerCase.equals("mp4")) {
                    b2 = 32;
                    break;
                }
                break;
            case 108308:
                if (lowerCase.equals("mov")) {
                    b2 = Framer.ENTER_FRAME_PREFIX;
                    break;
                }
                break;
            case 108320:
                if (lowerCase.equals("mpc")) {
                    b2 = 34;
                    break;
                }
                break;
            case 108322:
                if (lowerCase.equals("mpe")) {
                    b2 = 35;
                    break;
                }
                break;
            case 108324:
                if (lowerCase.equals("mpg")) {
                    b2 = 36;
                    break;
                }
                break;
            case 108417:
                if (lowerCase.equals("msg")) {
                    b2 = 37;
                    break;
                }
                break;
            case 109967:
                if (lowerCase.equals("ogg")) {
                    b2 = 38;
                    break;
                }
                break;
            case 110834:
                if (lowerCase.equals("pdf")) {
                    b2 = 39;
                    break;
                }
                break;
            case 111145:
                if (lowerCase.equals("png")) {
                    b2 = 40;
                    break;
                }
                break;
            case 111219:
                if (lowerCase.equals("pps")) {
                    b2 = 41;
                    break;
                }
                break;
            case 111220:
                if (lowerCase.equals("ppt")) {
                    b2 = 42;
                    break;
                }
                break;
            case 113252:
                if (lowerCase.equals("rtf")) {
                    b2 = 43;
                    break;
                }
                break;
            case 114597:
                if (lowerCase.equals("tar")) {
                    b2 = 44;
                    break;
                }
                break;
            case 114791:
                if (lowerCase.equals("tgz")) {
                    b2 = Framer.STDIN_FRAME_PREFIX;
                    break;
                }
                break;
            case 115312:
                if (lowerCase.equals("txt")) {
                    b2 = 46;
                    break;
                }
                break;
            case 117484:
                if (lowerCase.equals("wav")) {
                    b2 = 47;
                    break;
                }
                break;
            case 117835:
                if (lowerCase.equals("wma")) {
                    b2 = 48;
                    break;
                }
                break;
            case 117856:
                if (lowerCase.equals("wmv")) {
                    b2 = Framer.STDOUT_FRAME_PREFIX;
                    break;
                }
                break;
            case 117946:
                if (lowerCase.equals("wps")) {
                    b2 = Framer.STDERR_FRAME_PREFIX;
                    break;
                }
                break;
            case 118783:
                if (lowerCase.equals("xls")) {
                    b2 = 51;
                    break;
                }
                break;
            case 118807:
                if (lowerCase.equals("xml")) {
                    b2 = 52;
                    break;
                }
                break;
            case 120609:
                if (lowerCase.equals("zip")) {
                    b2 = 53;
                    break;
                }
                break;
            case 3059492:
                if (lowerCase.equals("conf")) {
                    b2 = 54;
                    break;
                }
                break;
            case 3088960:
                if (lowerCase.equals("docx")) {
                    b2 = 55;
                    break;
                }
                break;
            case 3183070:
                if (lowerCase.equals("gtar")) {
                    b2 = 56;
                    break;
                }
                break;
            case 3213227:
                if (lowerCase.equals("html")) {
                    b2 = 57;
                    break;
                }
                break;
            case 3254818:
                if (lowerCase.equals("java")) {
                    b2 = 58;
                    break;
                }
                break;
            case 3268712:
                if (lowerCase.equals("jpeg")) {
                    b2 = 59;
                    break;
                }
                break;
            case 3358085:
                if (lowerCase.equals("mpeg")) {
                    b2 = 60;
                    break;
                }
                break;
            case 3358096:
                if (lowerCase.equals("mpg4")) {
                    b2 = 61;
                    break;
                }
                break;
            case 3358141:
                if (lowerCase.equals("mpga")) {
                    b2 = 62;
                    break;
                }
                break;
            case 3447940:
                if (lowerCase.equals("pptx")) {
                    b2 = 63;
                    break;
                }
                break;
            case 3449699:
                if (lowerCase.equals("prop")) {
                    b2 = 64;
                    break;
                }
                break;
            case 3504679:
                if (lowerCase.equals("rmvb")) {
                    b2 = 65;
                    break;
                }
                break;
            case 3682393:
                if (lowerCase.equals("xlsx")) {
                    b2 = 66;
                    break;
                }
                break;
            case 94742904:
                if (lowerCase.equals(LitePalParser.ATTR_CLASS)) {
                    b2 = 67;
                    break;
                }
                break;
        }
        switch (b2) {
            case 0:
                return "application/x-bittorrent";
            case 1:
            case 2:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 3:
                return "application/x-compress";
            case 4:
                return "application/x-gzip";
            case 5:
                return "application/x-javascript";
            case 6:
            case 7:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 8:
                return "video/3gpp";
            case 9:
                return "video/x-ms-asf";
            case 10:
                return "video/x-msvideo";
            case 11:
            case 16:
            case 67:
                return "application/octet-stream";
            case 12:
                return "image/bmp";
            case 13:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 14:
            case 51:
                return "application/vnd.ms-excel";
            case 15:
                return "application/msword";
            case 17:
                return "image/gif";
            case 18:
                return "application/gpx+xml";
            case 19:
                return "text/html";
            case 20:
                return "application/java-archive";
            case 21:
                return Checker.MIME_TYPE_JPEG;
            case 22:
                return "application/vnd.google-earth.kml+xml";
            case 23:
                return "audio/x-mpegurl";
            case 24:
            case 25:
            case 26:
                return "audio/mp4a-latm";
            case 27:
                return "video/vnd.mpegurl";
            case 28:
                return "video/x-m4v";
            case 29:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 30:
            case 31:
                return "audio/x-mpeg";
            case 32:
                return "video/mp4";
            case 33:
                return "video/quicktime";
            case 34:
                return "application/vnd.mpohun.certificate";
            case 35:
            case 36:
                return "video/mpeg";
            case 37:
                return "application/vnd.ms-outlook";
            case 38:
                return "audio/ogg";
            case 39:
                return "application/pdf";
            case 40:
                return "image/png";
            case 41:
            case 42:
                return "application/vnd.ms-powerpoint";
            case 43:
                return "application/rtf";
            case 44:
                return "application/x-tar";
            case 45:
                return "application/x-compressed";
            case 46:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 47:
                return "audio/x-wav";
            case 48:
                return "audio/x-ms-wma";
            case 49:
                return "audio/x-ms-wmv";
            case 50:
                return "application/vnd.ms-works";
            case 52:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 53:
                return "application/x-zip-compressed";
            case 54:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 55:
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case 56:
                return "application/x-gtar";
            case 57:
                return "text/html";
            case 58:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 59:
                return Checker.MIME_TYPE_JPEG;
            case 60:
                return "video/mpeg";
            case 61:
                return "video/mp4";
            case 62:
                return "audio/mpeg";
            case 63:
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case 64:
                return AssetHelper.DEFAULT_MIME_TYPE;
            case 65:
                return "audio/x-pn-realaudio";
            case 66:
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            default:
                return "*/*";
        }
    }

    private void c(File file) {
        if (file == null || TextUtils.isEmpty(file.toString())) {
            Log.e("PreviewPlatformView", "文件路径无效！");
            return;
        }
        File file2 = new File("/storage/emulated/0/TbsReaderTemp");
        if (!file2.exists()) {
            Log.d("PreviewPlatformView", "准备创建/storage/emulated/0/TbsReaderTemp！！");
            if (!file2.mkdir()) {
                Log.e("PreviewPlatformView", "创建/storage/emulated/0/TbsReaderTemp失败！！！！！");
            }
        }
        if (!file.exists()) {
            Log.e("PreviewPlatformView", "文件不存在，" + file.getPath());
        }
        Bundle bundle = new Bundle();
        bundle.putString("filePath", file.getPath());
        Log.e("PreviewPlatformView", (String) bundle.get("filePath"));
        bundle.putString("tempPath", Environment.getExternalStorageDirectory() + "/TbsReaderTemp");
        Log.e("PreviewPlatformView", (String) bundle.get("tempPath"));
        xs3.a(this.f);
        String str = this.e;
        bundle.putString("fileExt", (str == null || str.length() <= 0) ? nv0.b(nv0.b(file.toString())) : nv0.b(this.e));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        this.f1973b.removeAllViews();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    @Nullable
    public View getView() {
        return this.f1973b;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewAttached(View view) {
        bx2.a(this, view);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewDetached() {
        bx2.b(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionLocked() {
        bx2.c(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionUnlocked() {
        bx2.d(this);
    }
}
