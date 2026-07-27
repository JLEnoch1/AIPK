package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import com.example.app_barcode_scanner_plugin.CustomScannerActivity;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.integration.android.b;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Hashtable;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class rb implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f25857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel.Result f25858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f25859c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final void a() {
        Activity activity = this.f25859c;
        if (activity == null) {
            pn1.x("mActivity");
            activity = null;
        }
        new com.google.zxing.integration.android.a(activity).o("").n(false).l(CustomScannerActivity.class).k(false).j(true).m("CODE_128").f();
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        b bVarH = com.google.zxing.integration.android.a.h(i, i2, intent);
        if (bVarH == null || bVarH.a() == null) {
            return false;
        }
        Log.i("AppBarcodeScannerPlugin", bVarH.toString());
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(bVarH.a());
        pn1.e(bitmapDecodeFile, "decodeFile(result.barcodeImagePath)");
        int[] iArr = new int[bitmapDecodeFile.getWidth() * bitmapDecodeFile.getHeight()];
        bitmapDecodeFile.getPixels(iArr, 0, bitmapDecodeFile.getWidth(), 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
        vl vlVar = new vl(new qe1(new j33(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), iArr)));
        Hashtable hashtable = new Hashtable();
        hashtable.put(DecodeHintType.TRY_HARDER, pp.f25299a);
        n91 n91Var = new n91(new sc2());
        ArrayList arrayList = new ArrayList();
        try {
            g83[] g83VarArrA = n91Var.a(vlVar, hashtable);
            pn1.e(g83VarArrA, "multimeter.decodeMultiple(bitmap, hints)");
            for (g83 g83Var : g83VarArrA) {
                String string = g83Var.toString();
                pn1.e(string, "kp.toString()");
                arrayList.add(string);
            }
            Log.i("AppBarcodeScannerPlugin", CollectionsKt___CollectionsKt.U(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            MethodChannel.Result result = this.f25858b;
            if (result == null) {
                pn1.x("mResult");
                result = null;
            }
            result.success(arrayList);
            return true;
        } catch (NotFoundException e) {
            e.printStackTrace();
            Log.i("AppBarcodeScannerPlugin", "识别异常:" + e);
            MethodChannel.Result result2 = this.f25858b;
            if (result2 == null) {
                pn1.x("mResult");
                result2 = null;
            }
            result2.success(arrayList);
            return true;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        Activity activity = activityPluginBinding.getActivity();
        pn1.e(activity, "binding.activity");
        this.f25859c = activity;
        activityPluginBinding.addActivityResultListener(this);
        activityPluginBinding.addRequestPermissionsResultListener(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "app_barcode_scanner_plugin");
        this.f25857a = methodChannel;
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
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f25857a;
        if (methodChannel == null) {
            pn1.x("mChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        if (!pn1.a(methodCall.method, "scan")) {
            result.notImplemented();
            return;
        }
        Activity activity = this.f25859c;
        Activity activity2 = null;
        if (activity == null) {
            pn1.x("mActivity");
            activity = null;
        }
        if (activity.checkSelfPermission("android.permission.CAMERA") != 0) {
            Activity activity3 = this.f25859c;
            if (activity3 == null) {
                pn1.x("mActivity");
            } else {
                activity2 = activity3;
            }
            ActivityCompat.requestPermissions(activity2, new String[]{"android.permission.CAMERA"}, 100);
        } else {
            a();
        }
        this.f25858b = result;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        if (i == 100) {
            if ((!(iArr.length == 0)) && iArr[0] == 0) {
                Log.i("AppBarcodeScannerPlugin", "有相机权限，开始扫描");
                a();
                return true;
            }
            Log.i("AppBarcodeScannerPlugin", "相机权限被拒绝");
        }
        return false;
    }
}
