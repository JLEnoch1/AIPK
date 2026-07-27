package defpackage;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.handler.DownloadAndPreviewFileHandler;
import com.example.flutter_official_webview.handler.DownloadFileHandler;
import com.example.flutter_official_webview.handler.PickImageHandler;
import com.example.flutter_official_webview.handler.PreviewFileHandler;
import com.example.flutter_official_webview.handler.ScanQRHandler;
import com.example.flutter_official_webview.handler.ShowFileSelectorHandler;
import com.umeng.analytics.pro.ei;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes3.dex */
public class x01 implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f27609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f27610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ShowFileSelectorHandler f27611c;
    private final PluginRegistry.ActivityResultListener d = new a();

    class a implements PluginRegistry.ActivityResultListener {
        a() {
        }

        @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
        public boolean onActivityResult(int i, int i2, Intent intent) {
            System.out.println("requestCode333 => " + i + ", resultCode => " + i2);
            if (i != 1101) {
                return false;
            }
            if (x01.this.f27611c != null) {
                x01.this.f27611c.q(x01.this.f27610b, i2, intent);
            }
            return true;
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        System.out.println("requestCode => " + i + ", resultCode => " + i2);
        if (i != 1101) {
            return false;
        }
        ShowFileSelectorHandler showFileSelectorHandler = this.f27611c;
        if (showFileSelectorHandler != null) {
            showFileSelectorHandler.q(this.f27610b, i2, intent);
        }
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(@NonNull ActivityPluginBinding activityPluginBinding) {
        this.f27610b = activityPluginBinding.getActivity();
        activityPluginBinding.addActivityResultListener(this.d);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_official_webview");
        this.f27609a = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f27609a.setMethodCallHandler(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        LocalMethodCallHandler z91Var;
        uo0 uo0Var = null;
        this.f27611c = null;
        String str = methodCall.method;
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1729209087:
                if (str.equals("getLoginInfo")) {
                    b2 = 0;
                }
                break;
            case -1489008553:
                if (str.equals("getNativeData")) {
                    b2 = 1;
                }
                break;
            case -1460097768:
                if (str.equals("showFileSelector")) {
                    b2 = 2;
                }
                break;
            case -1457314374:
                if (str.equals("pickImage")) {
                    b2 = 3;
                }
                break;
            case -1415993419:
                if (str.equals("getNetInfo")) {
                    b2 = 4;
                }
                break;
            case -1325554172:
                if (str.equals("enterIMMessagesScene")) {
                    b2 = 5;
                }
                break;
            case -1315419101:
                if (str.equals("exitApp")) {
                    b2 = 6;
                }
                break;
            case -1291638428:
                if (str.equals("previewFile")) {
                    b2 = 7;
                }
                break;
            case -908188322:
                if (str.equals("scanQR")) {
                    b2 = 8;
                }
                break;
            case -714877341:
                if (str.equals("setNativeData")) {
                    b2 = 9;
                }
                break;
            case -156119035:
                if (str.equals("removeNativeData")) {
                    b2 = 10;
                }
                break;
            case 3059573:
                if (str.equals("copy")) {
                    b2 = 11;
                }
                break;
            case 109400031:
                if (str.equals("share")) {
                    b2 = 12;
                }
                break;
            case 248357623:
                if (str.equals("getLaunchInfo")) {
                    b2 = ei.k;
                }
                break;
            case 483103770:
                if (str.equals("getDeviceInfo")) {
                    b2 = ei.l;
                }
                break;
            case 805095346:
                if (str.equals("enterIMSessionScene")) {
                    b2 = ei.m;
                }
                break;
            case 1108651556:
                if (str.equals("downloadFile")) {
                    b2 = 16;
                }
                break;
            case 1635271521:
                if (str.equals("queryFilesStatus")) {
                    b2 = 17;
                }
                break;
            case 1942127857:
                if (str.equals("finishTopActivity")) {
                    b2 = 18;
                }
                break;
            case 1956356533:
                if (str.equals("downloadAndPreviewFile")) {
                    b2 = 19;
                }
                break;
        }
        switch (b2) {
            case 0:
                z91Var = new z91();
                break;
            case 1:
                z91Var = new aa1();
                break;
            case 2:
                ShowFileSelectorHandler showFileSelectorHandler = new ShowFileSelectorHandler();
                this.f27611c = showFileSelectorHandler;
                z91Var = showFileSelectorHandler;
                break;
            case 3:
                z91Var = new PickImageHandler();
                break;
            case 4:
                z91Var = new ba1();
                break;
            case 5:
                uo0Var = new uo0();
                result.notImplemented();
                z91Var = uo0Var;
                break;
            case 6:
                z91Var = new mr0();
                break;
            case 7:
                z91Var = new PreviewFileHandler();
                break;
            case 8:
                z91Var = new ScanQRHandler();
                break;
            case 9:
                z91Var = new di3();
                break;
            case 10:
                z91Var = new t53();
                break;
            case 11:
                z91Var = new x40();
                break;
            case 12:
                z91Var = new ri3();
                break;
            case 13:
                z91Var = new y91();
                break;
            case 14:
                z91Var = new x91();
                break;
            case 15:
                z91Var = new vo0();
                break;
            case 16:
                z91Var = new DownloadFileHandler();
                break;
            case 17:
                z91Var = new e33();
                break;
            case 18:
                z91Var = new lx0();
                break;
            case 19:
                z91Var = new DownloadAndPreviewFileHandler();
                break;
            default:
                result.notImplemented();
                z91Var = uo0Var;
                break;
        }
        if (z91Var != null) {
            z91Var.a(this.f27610b, methodCall.method, methodCall.arguments, result);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(@NonNull ActivityPluginBinding activityPluginBinding) {
    }
}
