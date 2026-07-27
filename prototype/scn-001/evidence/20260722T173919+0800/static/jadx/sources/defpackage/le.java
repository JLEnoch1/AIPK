package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.example.app_zc_image_picker_plugin.R;
import com.luck.picture.lib.c;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class le implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f23893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f23895c;
    private MethodChannel.Result d;
    private a e = new a();

    public static final class a extends fd2 {
        a() {
        }

        @Override // defpackage.fd2, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            pn1.f(activity, "activity");
            super.onActivityDestroyed(activity);
            if (!pn1.a(activity.getClass().getName(), "com.luck.picture.lib.PictureSelectorActivity") || le.this.d == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put("result", new ArrayList());
            MethodChannel.Result result = le.this.d;
            pn1.c(result);
            result.success(map);
            le.this.b();
        }
    }

    public static final class b implements xm2<LocalMedia> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f23897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le f23898b;

        b(MethodChannel.Result result, le leVar) {
            this.f23897a = result;
            this.f23898b = leVar;
        }

        @Override // defpackage.xm2
        public void a(List<LocalMedia> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (LocalMedia localMedia : list) {
                    if (localMedia.c() != null) {
                        arrayList.add(localMedia.c());
                    } else {
                        arrayList.add(localMedia.q());
                    }
                }
            }
            HashMap map = new HashMap();
            map.put("result", arrayList);
            this.f23897a.success(map);
            this.f23898b.b();
        }

        @Override // defpackage.xm2
        public void onCancel() {
            HashMap map = new HashMap();
            map.put("result", new ArrayList());
            this.f23897a.success(map);
            this.f23898b.b();
        }
    }

    public final void b() {
        this.d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        Activity activity = activityPluginBinding.getActivity();
        pn1.e(activity, "binding.activity");
        this.f23895c = activity;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "app_zc_image_picker_plugin");
        this.f23893a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.applicationContext");
        this.f23894b = applicationContext;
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
        MethodChannel methodChannel = this.f23893a;
        Context context = null;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        if (this.f23894b == null) {
            pn1.x(f.X);
        }
        Context context2 = this.f23894b;
        if (context2 == null) {
            pn1.x(f.X);
        } else {
            context = context2;
        }
        ((Application) context).unregisterActivityLifecycleCallbacks(this.e);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        Activity activity = null;
        if (pn1.a(methodCall.method, "pickImage")) {
            this.d = result;
            Object obj = methodCall.arguments;
            pn1.d(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }");
            HashMap map = (HashMap) obj;
            map.get("mainThemeColor");
            map.get("sourceType");
            Object obj2 = map.get("maxCount");
            Object obj3 = map.get("compressed");
            Activity activity2 = this.f23895c;
            if (activity2 == null) {
                pn1.x("activity");
                activity2 = null;
            }
            com.luck.picture.lib.b bVarG = c.a(activity2).e(jv2.q()).d(com.example.app_zc_image_picker_plugin.a.i(false, null, null)).g(true);
            pn1.d(obj2, "null cannot be cast to non-null type kotlin.Int");
            com.luck.picture.lib.b bVarM = bVarG.j(((Integer) obj2).intValue()).l(1).k(1).e(4).i(false).b(true).a(!md3.a()).o(-1).m(1024);
            pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            bVarM.f(((Boolean) obj3).booleanValue()).c(new b(result, this));
            return;
        }
        if (pn1.a(methodCall.method, "previewImage")) {
            Log.e("onMethodCall", "previewImage");
            Object obj4 = methodCall.arguments;
            pn1.d(obj4, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.Any> }");
            HashMap map2 = (HashMap) obj4;
            Object obj5 = map2.get("data");
            pn1.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            List<String> list = (List) obj5;
            Object obj6 = map2.get("currentIndex");
            pn1.d(obj6, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj6).intValue();
            Boolean bool = (Boolean) map2.get("addWatermark");
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            String str = (String) map2.get(Constants.KEY_PACKAGE_NAME);
            String str2 = (String) map2.get("fileName");
            ArrayList arrayList = new ArrayList();
            for (String str3 : list) {
                LocalMedia localMedia = new LocalMedia();
                localMedia.S(str3);
                arrayList.add(localMedia);
            }
            Activity activity3 = this.f23895c;
            if (activity3 == null) {
                pn1.x("activity");
            } else {
                activity = activity3;
            }
            c.a(activity).h(R.style.picture_default_style).o(-1).h(true).d(com.example.app_zc_image_picker_plugin.a.i(bool.booleanValue(), str, str2)).n(iIntValue, arrayList);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
    }
}
