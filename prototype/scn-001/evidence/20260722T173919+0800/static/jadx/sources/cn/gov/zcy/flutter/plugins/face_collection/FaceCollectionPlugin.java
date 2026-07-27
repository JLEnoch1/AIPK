package cn.gov.zcy.flutter.plugins.face_collection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import cn.gov.zcy.flutter.plugins.face_collection.FaceCollectionPlugin;
import com.baidu.idl.face.platform.FaceConfig;
import com.baidu.idl.face.platform.FaceSDKManager;
import com.baidu.idl.face.platform.LivenessTypeEnum;
import com.baidu.idl.face.platform.listener.IInitCallback;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.hw;
import defpackage.k14;
import defpackage.k34;
import defpackage.pn1;
import defpackage.rv3;
import defpackage.vw3;
import defpackage.wx;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.o;
import kotlin.jvm.internal.Lambda;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;

/* JADX INFO: loaded from: classes.dex */
public final class FaceCollectionPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware, PluginRegistry.ActivityResultListener {
    private static boolean g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f2538c;
    private MethodChannel.Result d;
    private ActivityPluginBinding e;
    public static final a f = new a(null);
    private static final Pair<String, String> h = k14.a("face-zcy-face-android", "idl-license-zcy.face-android");
    private static final Pair<String, String> i = k14.a("LicenseID-ZCYAPP-face-android", "idl-license-supplier.face-android");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public static final class b implements IInitCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e31<Boolean, k34> f2539a;

        /* JADX WARN: Multi-variable type inference failed */
        b(e31<? super Boolean, k34> e31Var) {
            this.f2539a = e31Var;
        }

        @Override // com.baidu.idl.face.platform.listener.IInitCallback
        public void initFailure(int i, String str) {
            pn1.f(str, "errMsg");
            FaceCollectionPlugin.g = false;
            this.f2539a.invoke(Boolean.valueOf(FaceCollectionPlugin.g));
        }

        @Override // com.baidu.idl.face.platform.listener.IInitCallback
        public void initSuccess() {
            FaceCollectionPlugin.g = true;
            this.f2539a.invoke(Boolean.valueOf(FaceCollectionPlugin.g));
        }
    }

    /* JADX INFO: renamed from: cn.gov.zcy.flutter.plugins.face_collection.FaceCollectionPlugin$onActivityResult$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements c31<k34> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ MethodChannel.Result $result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Activity activity, MethodChannel.Result result) {
            super(0);
            this.$imagePath = str;
            this.$activity = activity;
            this.$result = result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(String str, MethodChannel.Result result) {
            pn1.f(result, "$result");
            if (str != null) {
                result.success(str);
            } else {
                result.error(ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN, "人脸采集数据为空", null);
            }
        }

        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ k34 invoke() throws IOException {
            invoke2();
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws IOException {
            final String strK = FaceCollectionPlugin.this.k(this.$imagePath);
            Activity activity = this.$activity;
            final MethodChannel.Result result = this.$result;
            activity.runOnUiThread(new Runnable() { // from class: cn.gov.zcy.flutter.plugins.face_collection.a
                @Override // java.lang.Runnable
                public final void run() {
                    FaceCollectionPlugin.AnonymousClass1.invoke$lambda$0(strK, result);
                }
            });
        }
    }

    private final List<LivenessTypeEnum> e(List<String> list) {
        LivenessTypeEnum[] livenessTypeEnumArrValues = LivenessTypeEnum.values();
        ArrayList arrayList = new ArrayList();
        for (LivenessTypeEnum livenessTypeEnum : livenessTypeEnumArrValues) {
            if (list.contains(livenessTypeEnum.name())) {
                arrayList.add(livenessTypeEnum);
            }
        }
        return arrayList;
    }

    private final ActivityPluginBinding f() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(MethodCall methodCall, MethodChannel.Result result) {
        ActivityPluginBinding activityPluginBindingF = f();
        if (activityPluginBindingF == null || !g) {
            result.error(ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN, "SDK初始化异常", null);
            return;
        }
        Boolean bool = (Boolean) methodCall.argument("checkAlive");
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = (Boolean) methodCall.argument("encryptImage");
        if (bool2 == null) {
            bool2 = Boolean.FALSE;
        }
        boolean zBooleanValue2 = bool2.booleanValue();
        List<String> listJ = (List) methodCall.argument("livenessTypes");
        if (listJ == null) {
            listJ = o.j();
        }
        FaceConfig faceConfig = FaceSDKManager.getInstance().getFaceConfig();
        faceConfig.setSecType(zBooleanValue2 ? 1 : 0);
        faceConfig.setLivenessTypeList(e(listJ));
        Activity activity = activityPluginBindingF.getActivity();
        pn1.e(activity, "binding.activity");
        this.d = result;
        activity.startActivityForResult(new Intent(activity, (Class<?>) (zBooleanValue ? FaceLivenessImplActivity.class : FaceDetectImplActivity.class)), 4345);
    }

    private final void h(BinaryMessenger binaryMessenger, Context context) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "cn.gov.zcy.flutter.plugins.face_collection");
        this.f2536a = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.f2538c = context;
    }

    private final void i(Context context, e31<? super Boolean, k34> e31Var) {
        String first;
        String second;
        FaceConfig faceConfig = FaceSDKManager.getInstance().getFaceConfig();
        pn1.e(faceConfig, "getInstance().faceConfig");
        faceConfig.setMinFaceSize(200);
        faceConfig.setNotFaceValue(0.6f);
        faceConfig.setBlurnessValue(0.3f);
        faceConfig.setBrightnessValue(82.0f);
        faceConfig.setOcclusionValue(0.5f);
        faceConfig.setHeadPitchValue(8);
        faceConfig.setHeadYawValue(8);
        faceConfig.setEyeClosedValue(0.7f);
        faceConfig.setCacheImageNum(3);
        faceConfig.setOpenMask(true);
        faceConfig.setMaskValue(0.7f);
        faceConfig.setLivenessTypeList(o.m(LivenessTypeEnum.Eye, LivenessTypeEnum.Mouth, LivenessTypeEnum.HeadRight, LivenessTypeEnum.HeadLeft, LivenessTypeEnum.HeadUp, LivenessTypeEnum.HeadDown, LivenessTypeEnum.HeadLeftOrRight));
        faceConfig.setLivenessRandom(true);
        faceConfig.setSound(false);
        faceConfig.setScale(1.0f);
        faceConfig.setCropHeight(640);
        faceConfig.setEnlargeRatio(1.5f);
        faceConfig.setSecType(0);
        FaceSDKManager.getInstance().setFaceConfig(faceConfig);
        String packageName = context.getPackageName();
        if (pn1.a(packageName, "cn.gov.zcy.gpcclient")) {
            Pair<String, String> pair = h;
            first = pair.getFirst();
            second = pair.getSecond();
        } else {
            if (!pn1.a(packageName, "cn.gov.zcy.supplier.client")) {
                return;
            }
            Pair<String, String> pair2 = i;
            first = pair2.getFirst();
            second = pair2.getSecond();
        }
        FaceSDKManager.getInstance().initialize(context, first, second, new b(e31Var));
    }

    private final void j(e31<? super Boolean, k34> e31Var) {
        if (this.f2537b) {
            e31Var.invoke(Boolean.valueOf(g));
            return;
        }
        this.f2537b = true;
        if (Build.VERSION.SDK_INT < 23) {
            g = false;
            e31Var.invoke(false);
            return;
        }
        Context context = this.f2538c;
        if (context == null) {
            pn1.x(f.X);
            context = null;
        }
        i(context, e31Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String k(String str) throws IOException {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), hw.f22010b);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String strD = rv3.d(bufferedReader);
            wx.a(bufferedReader, null);
            file.delete();
            return strD;
        } finally {
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        MethodChannel.Result result;
        ActivityPluginBinding activityPluginBinding = this.e;
        Activity activity = activityPluginBinding != null ? activityPluginBinding.getActivity() : null;
        if (i2 != 4345 || activity == null || (result = this.d) == null) {
            MethodChannel.Result result2 = this.d;
            if (result2 == null) {
                return false;
            }
            result2.error(ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN, null, null);
            return false;
        }
        pn1.c(result);
        if (i3 != -1) {
            switch (i3) {
                case 1002:
                case 1003:
                case 1004:
                    result.error(String.valueOf(i3), null, null);
                    break;
                default:
                    result.error(ILinkedEncrypt.DEFAULT_DEF_CFG_PATTERN, null, null);
                    break;
            }
        } else {
            vw3.a((31 & 1) != 0, (31 & 2) != 0 ? false : false, (31 & 4) != 0 ? null : null, (31 & 8) != 0 ? null : null, (31 & 16) != 0 ? -1 : 0, new AnonymousClass1(intent != null ? intent.getStringExtra("FACE_IMAGE") : null, activity, result));
        }
        this.d = null;
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.e = activityPluginBinding;
        activityPluginBinding.addActivityResultListener(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "flutterPluginBinding");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "flutterPluginBinding.binaryMessenger");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        pn1.e(applicationContext, "flutterPluginBinding.applicationContext");
        h(binaryMessenger, applicationContext);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.f2536a;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull final MethodCall methodCall, @NonNull final MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        if (pn1.a(methodCall.method, "detect")) {
            j(new e31<Boolean, k34>() { // from class: cn.gov.zcy.flutter.plugins.face_collection.FaceCollectionPlugin.onMethodCall.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return k34.f23233a;
                }

                public final void invoke(boolean z) {
                    FaceCollectionPlugin.this.g(methodCall, result);
                }
            });
        } else {
            result.notImplemented();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        pn1.f(activityPluginBinding, "binding");
        this.e = activityPluginBinding;
    }
}
