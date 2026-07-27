package defpackage;

import android.app.Activity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.cj;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class jz1 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23202b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PluginRegistry.Registrar f23203a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void a(PluginRegistry.Registrar registrar) {
            pn1.f(registrar, "registrar");
            oz1.a("LogHelper#", "flutter plugin: registerWith...");
            MethodChannel methodChannel = new MethodChannel(registrar.messenger(), "flutter_log");
            methodChannel.setMethodCallHandler(new jz1(registrar));
            hz1.n().N(methodChannel);
        }
    }

    public jz1(PluginRegistry.Registrar registrar) {
        pn1.f(registrar, "registrar");
        this.f23203a = registrar;
    }

    private final void a(MethodCall methodCall, MethodChannel.Result result) {
    }

    private final void b(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        Activity activity = this.f23203a.activity();
        if (activity == null) {
            oz1.b("LogHelper#", "plugin can't launch scan activity, because plugin is not attached to any activity.");
            result.success(null);
            return;
        }
        oz1.a("LogHelper#", "flutter plugin: onEventCustomReport...");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scr", methodCall.argument("scr"));
        jSONObject.put("mx", methodCall.argument("mx"));
        jSONObject.put("my", methodCall.argument("my"));
        jSONObject.put("uuid", methodCall.argument("uuid"));
        jSONObject.put("uid", methodCall.argument("uid"));
        jSONObject.put("evt", methodCall.argument("evt"));
        jSONObject.put("logType", methodCall.argument("logType"));
        jSONObject.put("utmCnt_a", methodCall.argument("utmCnt_a"));
        jSONObject.put("utmCnt_b", methodCall.argument("utmCnt_b"));
        jSONObject.put("utmCnt_c", methodCall.argument("utmCnt_c"));
        jSONObject.put("utmCnt_d", methodCall.argument("utmCnt_d"));
        jSONObject.put("utmCnt_e", methodCall.argument("utmCnt_e"));
        jSONObject.put("bdata", methodCall.argument("bdata"));
        jSONObject.put("umEventId", methodCall.argument("umEventId"));
        jSONObject.put(RemoteMessageConst.Notification.PRIORITY, methodCall.argument(RemoteMessageConst.Notification.PRIORITY));
        jSONObject.put("tech", methodCall.argument("tech"));
        oz1.a("LogHelper#", "flutter plugin: onEventCustomReport call sdk...");
        hz1.n().C(activity, jSONObject);
    }

    private final void c(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        Activity activity = this.f23203a.activity();
        if (activity == null) {
            oz1.b("LogHelper#", "plugin can't launch scan activity, because plugin is not attached to any activity.");
            result.success(null);
            return;
        }
        oz1.a("LogHelper#", "flutter plugin: onEventInitReport...");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logType", methodCall.argument("logType"));
        jSONObject.put("uuid", methodCall.argument("uuid"));
        jSONObject.put("utmCnt_a", methodCall.argument("utmCnt_a"));
        jSONObject.put("bdata", methodCall.argument("bdata"));
        jSONObject.put("lver", methodCall.argument("lver"));
        jSONObject.put("channel", methodCall.argument("channel"));
        jSONObject.put("ipAdder", methodCall.argument("ipAdder"));
        jSONObject.put("lat", methodCall.argument("lat"));
        jSONObject.put("lng", methodCall.argument("lng"));
        jSONObject.put("phoneModel", methodCall.argument("phoneModel"));
        jSONObject.put("carrier", methodCall.argument("carrier"));
        jSONObject.put("network", methodCall.argument("network"));
        jSONObject.put("scr", methodCall.argument("scr"));
        jSONObject.put("os", methodCall.argument("os"));
        jSONObject.put("createTime", methodCall.argument("createTime"));
        jSONObject.put("b", methodCall.argument("b"));
        jSONObject.put("bdata", methodCall.argument("bdata"));
        jSONObject.put(RemoteMessageConst.Notification.PRIORITY, methodCall.argument(RemoteMessageConst.Notification.PRIORITY));
        jSONObject.put("umEventId", methodCall.argument("umEventId"));
        jSONObject.put(RemoteMessageConst.Notification.PRIORITY, methodCall.argument(RemoteMessageConst.Notification.PRIORITY));
        jSONObject.put("tech", methodCall.argument("tech"));
        oz1.a("LogHelper#", "flutter plugin: onEventInitReport call sdk...");
        hz1.n().E(activity, jSONObject);
    }

    private final void d(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        Activity activity = this.f23203a.activity();
        if (activity == null) {
            oz1.b("LogHelper#", "plugin can't launch scan activity, because plugin is not attached to any activity.");
            result.success(null);
            return;
        }
        oz1.a("LogHelper#", "flutter plugin: onEventPageReport...");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("utmCnt_a", methodCall.argument("utmCnt_a"));
        jSONObject.put("utmCnt_b", methodCall.argument("utmCnt_b"));
        jSONObject.put("utmCnt_e", methodCall.argument("utmCnt_e"));
        jSONObject.put("uuid", methodCall.argument("uuid"));
        jSONObject.put("utmUrl", methodCall.argument("utmUrl"));
        jSONObject.put("logType", methodCall.argument("logType"));
        jSONObject.put("umEventId", methodCall.argument("umEventId"));
        jSONObject.put("pageName", methodCall.argument("pageName"));
        jSONObject.put("bdata", methodCall.argument("bdata"));
        jSONObject.put("tech", methodCall.argument("tech"));
        jSONObject.put(RemoteMessageConst.Notification.PRIORITY, methodCall.argument(RemoteMessageConst.Notification.PRIORITY));
        jSONObject.put("tech", methodCall.argument("tech"));
        oz1.a("LogHelper#", "flutter plugin: onEventPageReport call sdk...");
        hz1.n().F(activity, jSONObject);
    }

    public static final void e(PluginRegistry.Registrar registrar) {
        f23202b.a(registrar);
    }

    private final void f(MethodCall methodCall, MethodChannel.Result result) {
        if (this.f23203a.activity() == null) {
            oz1.b("LogHelper#", "plugin can't launch scan activity, because plugin is not attached to any activity.");
            result.success(null);
            return;
        }
        String str = (String) methodCall.argument("pageName");
        String str2 = (String) methodCall.argument(com.umeng.ccg.a.z);
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                if (pn1.a(str2, cj.r)) {
                    oz1.a("LogHelper#", "####开始Umeng页面统计：" + str);
                    MobclickAgent.onPageStart(str);
                } else if (pn1.a(str2, cj.s)) {
                    oz1.a("LogHelper#", "####结束Umeng页面统计：" + str);
                    MobclickAgent.onPageEnd(str);
                } else {
                    oz1.a("LogHelper#", "未知的action：" + str);
                }
                result.success(null);
                return;
            }
        }
        oz1.b("LogHelper#", "pageInfo缺少必要字段");
        result.success(null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) throws JSONException {
        pn1.f(methodCall, "methodCall");
        pn1.f(result, "result");
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1642905409:
                    if (str.equals("onEventInitReport")) {
                        c(methodCall, result);
                        return;
                    }
                    break;
                case -1327257541:
                    if (str.equals("doInit")) {
                        a(methodCall, result);
                        return;
                    }
                    break;
                case -1064076458:
                    if (str.equals("umengPageTrack")) {
                        f(methodCall, result);
                        return;
                    }
                    break;
                case -614735106:
                    if (str.equals("onEventPageReport")) {
                        d(methodCall, result);
                        return;
                    }
                    break;
                case 221261728:
                    if (str.equals("onEventCustomReport")) {
                        b(methodCall, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
