package defpackage;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.baidu.location.LocationConst;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.zcy.org.flutter_biometric_management.BiometricUtils;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class d01 implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f19986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FragmentActivity f19987b;

    public final void a(int i, String str, MethodChannel.Result result) {
        pn1.f(str, MediationConstant.KEY_ERROR_MSG);
        pn1.f(result, "result");
        result.success(b0.k(k14.a("errCode", Integer.valueOf(i)), k14.a("errString", str), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        Activity activity = activityPluginBinding.getActivity();
        pn1.d(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f19987b = (FragmentActivity) activity;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_biometric_management");
        this.f19986a = methodChannel;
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
        MethodChannel methodChannel = this.f19986a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    @RequiresApi(23)
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        BiometricUtils biometricUtils = new BiometricUtils();
        Object obj = methodCall.arguments;
        FragmentActivity fragmentActivity3 = null;
        if (!(obj instanceof HashMap)) {
            if (pn1.a(methodCall.method, "biometricState")) {
                FragmentActivity fragmentActivity4 = this.f19987b;
                if (fragmentActivity4 == null) {
                    pn1.x("activity");
                    fragmentActivity4 = null;
                }
                result.success(Integer.valueOf(biometricUtils.a(fragmentActivity4)));
            }
            if (pn1.a(methodCall.method, "openSystemConfig")) {
                Intent intent = new Intent("android.settings.SETTINGS");
                FragmentActivity fragmentActivity5 = this.f19987b;
                if (fragmentActivity5 == null) {
                    pn1.x("activity");
                } else {
                    fragmentActivity3 = fragmentActivity5;
                }
                fragmentActivity3.startActivity(intent);
                return;
            }
            return;
        }
        if (pn1.a(methodCall.method, "readBiometric")) {
            Map map = (Map) obj;
            String str = (String) map.get("secretKeyName");
            String str2 = (String) map.get("encryptToken");
            if (str == null || str2 == null) {
                a(1, "secretKeyName==null||token==null", result);
                return;
            }
            FragmentActivity fragmentActivity6 = this.f19987b;
            if (fragmentActivity6 == null) {
                pn1.x("activity");
                fragmentActivity = null;
            } else {
                fragmentActivity = fragmentActivity6;
            }
            FragmentActivity fragmentActivity7 = this.f19987b;
            if (fragmentActivity7 == null) {
                pn1.x("activity");
                fragmentActivity2 = null;
            } else {
                fragmentActivity2 = fragmentActivity7;
            }
            biometricUtils.d(result, str, str2, fragmentActivity, fragmentActivity2);
            return;
        }
        if (pn1.a(methodCall.method, "writeBiometric")) {
            String str3 = (String) ((Map) obj).get("token");
            if (str3 == null) {
                a(1, "token==null", result);
                return;
            }
            FragmentActivity fragmentActivity8 = this.f19987b;
            if (fragmentActivity8 == null) {
                pn1.x("activity");
                fragmentActivity8 = null;
            }
            FragmentActivity fragmentActivity9 = this.f19987b;
            if (fragmentActivity9 == null) {
                pn1.x("activity");
            } else {
                fragmentActivity3 = fragmentActivity9;
            }
            biometricUtils.f(result, str3, fragmentActivity8, fragmentActivity3);
            return;
        }
        if (!pn1.a(methodCall.method, "hasBiometricChanged")) {
            result.notImplemented();
            return;
        }
        Map map2 = (Map) obj;
        String str4 = (String) map2.get("secretKeyName");
        String str5 = (String) map2.get("encryptToken");
        if (str4 == null || str5 == null) {
            a(1, "token==null||secretKeyName==null", result);
            return;
        }
        FragmentActivity fragmentActivity10 = this.f19987b;
        if (fragmentActivity10 == null) {
            pn1.x("activity");
        } else {
            fragmentActivity3 = fragmentActivity10;
        }
        biometricUtils.c(result, str4, str5, fragmentActivity3);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
    }
}
