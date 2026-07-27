package cn.gov.zcy.gpcclient.ui.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import anetwork.channel.util.RequestConstant;
import cn.gov.zcy.gpcclient.GPCClientApp;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import com.example.config.APPConfig;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.umeng.analytics.pro.f;
import defpackage.bd3;
import defpackage.c31;
import defpackage.c82;
import defpackage.ce0;
import defpackage.ec3;
import defpackage.f01;
import defpackage.g01;
import defpackage.hz1;
import defpackage.ia2;
import defpackage.ii3;
import defpackage.k34;
import defpackage.ke;
import defpackage.mh0;
import defpackage.mm2;
import defpackage.pn1;
import defpackage.sb1;
import defpackage.t23;
import defpackage.t54;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes.dex */
public final class ZcyMainActivity extends WrapperFlutterActivity implements ia2, c82 {
    public static final a j = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f2576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f01 f2577c;
    private mh0 d;
    private ec3 e;
    private String f;
    public Map<Integer, View> i = new LinkedHashMap();
    private ArrayList<Runnable> g = new ArrayList<>();
    private final sb1 h = new sb1();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final void a(Intent intent, Intent intent2) {
            if (intent2 != null && intent2.hasExtra(FlutterShellArgs.ARG_KEY_START_PAUSED)) {
                intent.putExtra(FlutterShellArgs.ARG_KEY_START_PAUSED, intent2.getBooleanExtra(FlutterShellArgs.ARG_KEY_START_PAUSED, false));
            }
            if (intent2 != null && intent2.hasExtra(FlutterShellArgs.ARG_KEY_ENABLE_DART_PROFILING)) {
                intent.putExtra(FlutterShellArgs.ARG_KEY_ENABLE_DART_PROFILING, intent2.getBooleanExtra(FlutterShellArgs.ARG_KEY_ENABLE_DART_PROFILING, false));
            }
            if (intent2 != null && intent2.hasExtra("enable-checked-mode")) {
                intent.putExtra("enable-checked-mode", intent2.getBooleanExtra("enable-checked-mode", false));
            }
            if (intent2 == null || !intent2.hasExtra("verify-entry-points")) {
                return;
            }
            intent.putExtra("verify-entry-points", intent2.getBooleanExtra("verify-entry-points", false));
        }

        public final void b(Context context, Intent intent) {
            pn1.f(context, f.X);
            pn1.f(intent, "intent");
            Intent intent2 = new Intent(context, (Class<?>) ZcyMainActivity.class);
            if (intent.hasExtra("extraMap")) {
                intent2.putExtra("extraMap", intent.getStringExtra("extraMap"));
                intent2.putExtra("title", intent.getStringExtra("title"));
                intent2.putExtra("content", intent.getStringExtra("summary"));
            }
            ZcyMainActivity.j.a(intent2, intent);
            context.startActivity(intent2);
        }
    }

    public static final class b implements mm2 {
        b() {
        }

        @Override // defpackage.mm2
        public void onSuccess() {
            Iterator it = ZcyMainActivity.this.g.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ZcyMainActivity.this.g.clear();
            f01 f01Var = ZcyMainActivity.this.f2577c;
            if (f01Var == null) {
                pn1.x("flutterChannel");
                f01Var = null;
            }
            f01Var.h(this);
        }
    }

    private final void A(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("utmCnt_b", "msg_push");
        jSONObject.put("utmCnt_a", APPConfig.INSTANCE.getBuildConfig().getBaseInfo().getAppType());
        jSONObject.put("scr", bd3.b(this));
        jSONObject.put("mx", 0);
        jSONObject.put("my", 0);
        jSONObject.put("uuid", ii3.m(this));
        jSONObject.put("uid", ii3.g(this));
        jSONObject.put("evt", AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK);
        jSONObject.put("logType", "2");
        jSONObject.put("utmCnt_c", "todo_msg");
        jSONObject.put("utmCnt_d", str);
        jSONObject.put("utmCnt_e", System.currentTimeMillis());
        jSONObject.put(RemoteMessageConst.Notification.PRIORITY, 10);
        jSONObject.put("umEventId", "EVENT_TODO_PUSH_UM");
        hz1.n().C(this, jSONObject);
    }

    private final String B(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Map map = (Map) this.h.i(str, Map.class);
            pn1.e(map, "messageMap");
            Object obj = map.get("extension");
            String string = obj != null ? obj.toString() : null;
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            Map map2 = (Map) this.h.i(string, Map.class);
            pn1.e(map2, "extensionMap");
            Object obj2 = map2.get("accessChannelCode");
            if (obj2 != null) {
                return obj2.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String C(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Map map = (Map) this.h.i(str, Map.class);
            pn1.e(map, "messageMap");
            Object obj = map.get("extension");
            String string = obj != null ? obj.toString() : null;
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            Map map2 = (Map) this.h.i(string, Map.class);
            pn1.e(map2, "extensionMap");
            Object obj2 = map2.get("sessionId");
            if (obj2 != null) {
                return obj2.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void D(Intent intent) throws JSONException {
        String stringExtra;
        String str;
        Set<String> setKeySet;
        Log.e("data", String.valueOf(intent.getStringExtra("extraMap")));
        JSONObject jSONObject = new JSONObject();
        Bundle extras = intent.getExtras();
        if (extras != null && (setKeySet = extras.keySet()) != null) {
            for (String str2 : setKeySet) {
                jSONObject.put(str2, extras.get(str2));
            }
        }
        String string = jSONObject.toString();
        pn1.e(string, "arguments.toString()");
        I(string);
        if (intent.hasExtra("appletId")) {
            String string2 = jSONObject.toString();
            pn1.e(string2, "arguments.toString()");
            K(string2);
            return;
        }
        if (!intent.hasExtra("bizType") || (stringExtra = intent.getStringExtra("bizType")) == null) {
            return;
        }
        int iHashCode = stringExtra.hashCode();
        if (iHashCode == 3565638) {
            if (stringExtra.equals("todo")) {
                String strF = t54.f26395a.f(intent.getStringExtra("content"));
                String stringExtra2 = intent.getStringExtra("operatorIds");
                if (strF == null) {
                    str = APPConfig.INSTANCE.getBuildConfig().getHost() + "/m/todo/index.html?operatorId=" + stringExtra2 + "&source=push";
                } else if (ke.f23322a.g()) {
                    str = p.v(APPConfig.INSTANCE.getBuildConfig().getHost(), "://m", "://h", false, 4, null) + "/merchant-app/order-detail.html?orderId=" + strF;
                } else {
                    str = APPConfig.INSTANCE.getBuildConfig().getHost() + "/order-center/detail?orderId=" + strF;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", str);
                jSONObject2.put("pagetype", "_RefreshH5WEB_TODO_PAGETYPE");
                jSONObject2.put("showAppBar", false);
                if (stringExtra2 != null) {
                    jSONObject2.put("operatorId", stringExtra2);
                }
                String string3 = jSONObject2.toString();
                pn1.e(string3, "arguments.toString()");
                K(string3);
                A("offline");
                return;
            }
            return;
        }
        if (iHashCode == 27246993) {
            if (stringExtra.equals("operator_message_list")) {
                String stringExtra3 = intent.getStringExtra("url");
                if (stringExtra3 == null) {
                    stringExtra3 = "";
                }
                K("{\"url\":\"" + (stringExtra3 + (StringsKt__StringsKt.C(stringExtra3, "?", false, 2, null) ? "&" : "?") + "source=push") + "\",\"pagetype\":\"_RefreshH5WEB_OPERATOR_MESSAGE_LIST_PAGETYPE\"}");
                return;
            }
            return;
        }
        if (iHashCode == 177080114 && stringExtra.equals("link_h5")) {
            String stringExtra4 = intent.getStringExtra("url");
            boolean booleanExtra = intent.getBooleanExtra("share", false);
            K("{\"url\":\"" + (stringExtra4 + ((stringExtra4 == null || !StringsKt__StringsKt.C(stringExtra4, "?", false, 2, null)) ? "?" : "&") + "share=" + booleanExtra + "&source=push") + "\",\"pagetype\":\"_RefreshH5WEB_LINK_H5_PAGETYPE\"}");
        }
    }

    private final void E(Intent intent) throws JSONException {
        Log.e("receiver", "handlePushMessage, intent: " + intent);
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    if (pn1.a("sessionId", str) && !TextUtils.isEmpty(str)) {
                        final String string = extras.getString(str);
                        final String string2 = extras.getString("toSessionId");
                        String string3 = extras.getString("imMsg");
                        if (!TextUtils.isEmpty(string)) {
                            final String strC = C(string3);
                            final String strB = B(string3);
                            f01 f01Var = this.f2577c;
                            if (f01Var == null) {
                                pn1.x("flutterChannel");
                                f01Var = null;
                            }
                            if (f01Var.f()) {
                                pn1.c(string);
                                R(string, string2, strC, strB);
                                return;
                            } else {
                                this.g.add(new Runnable() { // from class: ei4
                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        ZcyMainActivity.F(this.f20497a, string, string2, strC, strB);
                                    }
                                });
                                this.f = string;
                                return;
                            }
                        }
                    }
                }
            }
            if (intent.hasExtra(NimIntent.EXTRA_NOTIFY_CONTENT)) {
                G(intent);
            } else {
                D(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(ZcyMainActivity zcyMainActivity, String str, String str2, String str3, String str4) throws JSONException {
        pn1.f(zcyMainActivity, "this$0");
        pn1.c(str);
        zcyMainActivity.R(str, str2, str3, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v40, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v20, types: [T, java.lang.String] */
    private final void G(Intent intent) throws JSONException {
        Log.e("receiver", "handleYXIMPushMessage");
        Serializable serializableExtra = intent.getSerializableExtra(NimIntent.EXTRA_NOTIFY_CONTENT);
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
        if (serializableExtra != null) {
            ArrayList arrayList = (ArrayList) serializableExtra;
            if (arrayList.size() == 1) {
                ref$ObjectRef.element = ((IMMessage) arrayList.get(0)).getSessionId();
                if (((IMMessage) arrayList.get(0)).getPushPayload() != null && ((IMMessage) arrayList.get(0)).getPushPayload().get("toSessionId") != null) {
                    ref$ObjectRef2.element = String.valueOf(((IMMessage) arrayList.get(0)).getPushPayload().get("toSessionId"));
                }
                if (((IMMessage) arrayList.get(0)).getRemoteExtension() != null && ((IMMessage) arrayList.get(0)).getRemoteExtension().get("sessionId") != null) {
                    ref$ObjectRef3.element = String.valueOf(((IMMessage) arrayList.get(0)).getRemoteExtension().get("sessionId"));
                }
                if (((IMMessage) arrayList.get(0)).getRemoteExtension() != null && ((IMMessage) arrayList.get(0)).getRemoteExtension().get("accessChannelCode") != null) {
                    ref$ObjectRef4.element = String.valueOf(((IMMessage) arrayList.get(0)).getRemoteExtension().get("accessChannelCode"));
                }
            }
        }
        f01 f01Var = null;
        if (ref$ObjectRef.element != 0) {
            f01 f01Var2 = this.f2577c;
            if (f01Var2 == null) {
                pn1.x("flutterChannel");
            } else {
                f01Var = f01Var2;
            }
            if (f01Var.f()) {
                R((String) ref$ObjectRef.element, (String) ref$ObjectRef2.element, (String) ref$ObjectRef3.element, (String) ref$ObjectRef4.element);
                return;
            } else {
                this.g.add(new Runnable() { // from class: hi4
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        ZcyMainActivity.H(this.f21880a, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4);
                    }
                });
                return;
            }
        }
        mh0 mh0Var = this.d;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(this, "ENTER_IM_MESSAGE_PAGE_ACTION", null);
        mh0 mh0Var2 = this.d;
        if (mh0Var2 == null) {
            pn1.x("flutterInvoker");
            mh0Var2 = null;
        }
        mh0Var2.a(this, "OPEN_PUSH", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(ZcyMainActivity zcyMainActivity, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4) throws JSONException {
        pn1.f(zcyMainActivity, "this$0");
        pn1.f(ref$ObjectRef, "$sessionId");
        pn1.f(ref$ObjectRef2, "$toSessionId");
        pn1.f(ref$ObjectRef3, "$zcySessionId");
        pn1.f(ref$ObjectRef4, "$accessChannelCode");
        zcyMainActivity.R((String) ref$ObjectRef.element, (String) ref$ObjectRef2.element, (String) ref$ObjectRef3.element, (String) ref$ObjectRef4.element);
    }

    private final void I(final String str) {
        f01 f01Var = this.f2577c;
        mh0 mh0Var = null;
        if (f01Var == null) {
            pn1.x("flutterChannel");
            f01Var = null;
        }
        if (!f01Var.f()) {
            this.g.add(new Runnable() { // from class: ci4
                @Override // java.lang.Runnable
                public final void run() {
                    ZcyMainActivity.J(this.f2503a, str);
                }
            });
            return;
        }
        mh0 mh0Var2 = this.d;
        if (mh0Var2 == null) {
            pn1.x("flutterInvoker");
        } else {
            mh0Var = mh0Var2;
        }
        mh0Var.a(this, "onNotificationOpened", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ZcyMainActivity zcyMainActivity, String str) {
        pn1.f(zcyMainActivity, "this$0");
        pn1.f(str, "$arguments");
        mh0 mh0Var = zcyMainActivity.d;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(zcyMainActivity, "onNotificationOpened", str);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity$openPush$callback$1] */
    private final void K(final String str) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = new c31<k34>() { // from class: cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity$openPush$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // defpackage.c31
            public /* bridge */ /* synthetic */ k34 invoke() {
                invoke2();
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                mh0 mh0Var = this.this$0.d;
                mh0 mh0Var2 = null;
                if (mh0Var == null) {
                    pn1.x("flutterInvoker");
                    mh0Var = null;
                }
                mh0Var.a(this.this$0, "H5WEB", str);
                mh0 mh0Var3 = this.this$0.d;
                if (mh0Var3 == null) {
                    pn1.x("flutterInvoker");
                } else {
                    mh0Var2 = mh0Var3;
                }
                mh0Var2.a(this.this$0, "OPEN_PUSH", str);
            }
        };
        f01 f01Var = this.f2577c;
        if (f01Var == null) {
            pn1.x("flutterChannel");
            f01Var = null;
        }
        if (f01Var.f()) {
            ((c31) ref$ObjectRef.element).invoke();
        } else {
            this.g.add(new Runnable() { // from class: di4
                @Override // java.lang.Runnable
                public final void run() {
                    ZcyMainActivity.L(ref$ObjectRef);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(Ref$ObjectRef ref$ObjectRef) {
        pn1.f(ref$ObjectRef, "$callback");
        ((c31) ref$ObjectRef.element).invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    private final void M(Intent intent) throws JSONException {
        final String strDecode;
        Uri uri;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str : extras.keySet()) {
                Log.e("ZcyMainActivity", "key = " + str + ", value = " + extras.get(str));
            }
        } else {
            Log.e("ZcyMainActivity", "extras is null");
        }
        String stringExtra = intent.getStringExtra("targetOption");
        String stringExtra2 = intent.getStringExtra("targetPath");
        boolean z = true;
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            if (stringExtra2 != null && stringExtra2.length() != 0) {
                z = false;
            }
            if (!z) {
                P(stringExtra, stringExtra2, intent.getExtras());
                return;
            }
        }
        String stringExtra3 = intent.getStringExtra("eurl");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = intent.getStringExtra("title");
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = intent.getBooleanExtra("showHeader", false);
        final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
        if (stringExtra3 == null || (uri = Uri.parse((strDecode = Uri.decode(stringExtra3)))) == null) {
            return;
        }
        pn1.e(uri, "parse(eurl)");
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        pn1.e(host, "it.getHost() ?: \"\"");
        mh0 mh0Var = null;
        if (p.n(host, ".zcygov.cn", false, 2, null) || p.n(host, ".cai-inc.com", false, 2, null)) {
            String str2 = "{\"url\":\"" + strDecode + "\",\"keyword\":\"" + strDecode + "\",\"showAppBar\":" + ref$BooleanRef.element + ",\"title\":\"" + ((String) ref$ObjectRef.element) + "\",\"isColdStart\":" + ref$BooleanRef2.element + '}';
            f01 f01Var = this.f2577c;
            if (f01Var == null) {
                pn1.x("flutterChannel");
                f01Var = null;
            }
            if (!f01Var.f()) {
                this.g.add(new Runnable() { // from class: fi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZcyMainActivity.N(ref$BooleanRef2, strDecode, ref$BooleanRef, ref$ObjectRef, this);
                    }
                });
                return;
            }
            mh0 mh0Var2 = this.d;
            if (mh0Var2 == null) {
                pn1.x("flutterInvoker");
            } else {
                mh0Var = mh0Var2;
            }
            mh0Var.a(this, "H5WEB", str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void N(Ref$BooleanRef ref$BooleanRef, String str, Ref$BooleanRef ref$BooleanRef2, Ref$ObjectRef ref$ObjectRef, ZcyMainActivity zcyMainActivity) {
        pn1.f(ref$BooleanRef, "$isColdStart");
        pn1.f(ref$BooleanRef2, "$showHeader");
        pn1.f(ref$ObjectRef, "$title");
        pn1.f(zcyMainActivity, "this$0");
        ref$BooleanRef.element = true;
        String str2 = "{\"url\":\"" + str + "\",\"keyword\":\"" + str + "\",\"showAppBar\":" + ref$BooleanRef2.element + ",\"title\":\"" + ((String) ref$ObjectRef.element) + "\",\"isColdStart\":" + ref$BooleanRef.element + '}';
        mh0 mh0Var = zcyMainActivity.d;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(zcyMainActivity, "H5WEB", str2);
    }

    private final void O() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ENTER_IM_SESSION_SCENE_ACTION");
        intentFilter.addAction("ENTER_IM_MESSAGE_PAGE_ACTION");
        intentFilter.addAction("IM_MESSAGE_STATUS_ACTION");
        intentFilter.addAction("DEVICE_BIND");
        intentFilter.addAction("H5WEB");
        intentFilter.addAction("TAB_INDEX");
        intentFilter.addAction("BACK");
        this.f2576b = new BroadcastReceiver() { // from class: cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity$registerBroadcaster$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int iHashCode;
                if (intent != null) {
                    ZcyMainActivity zcyMainActivity = this.f2579a;
                    String action = intent.getAction();
                    Bundle extras = intent.getExtras();
                    mh0 mh0Var = null;
                    String string = extras != null ? extras.getString("arguments") : null;
                    if (action != null && ((iHashCode = action.hashCode()) == 1346481000 ? action.equals("TAB_INDEX") : !(iHashCode == 1389667398 ? !action.equals("ENTER_IM_SESSION_SCENE_ACTION") : !(iHashCode == 1926859610 && action.equals("ENTER_IM_MESSAGE_PAGE_ACTION"))))) {
                        GPCClientApp.f2550c.d().b();
                    }
                    mh0 mh0Var2 = zcyMainActivity.d;
                    if (mh0Var2 == null) {
                        pn1.x("flutterInvoker");
                    } else {
                        mh0Var = mh0Var2;
                    }
                    mh0Var.a(zcyMainActivity, action, string);
                }
            }
        };
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        BroadcastReceiver broadcastReceiver = this.f2576b;
        if (broadcastReceiver == null) {
            pn1.x("receiver");
            broadcastReceiver = null;
        }
        localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
    }

    private final void P(String str, String str2, Bundle bundle) throws JSONException {
        Set<String> setKeySet;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str3 : setKeySet) {
                Object obj = bundle.get(str3);
                if (obj != null) {
                    jSONObject.put(str3, obj);
                }
            }
        }
        final String string = jSONObject.toString();
        pn1.e(string, "jsonObject.toString()");
        Log.e("ZcyMainActivity", "ZcyMainActivity runKoi: " + str + ", " + str2 + ", " + string);
        f01 f01Var = this.f2577c;
        mh0 mh0Var = null;
        if (f01Var == null) {
            pn1.x("flutterChannel");
            f01Var = null;
        }
        if (!f01Var.f()) {
            this.g.add(new Runnable() { // from class: gi4
                @Override // java.lang.Runnable
                public final void run() {
                    ZcyMainActivity.Q(this.f21574a, string);
                }
            });
            return;
        }
        mh0 mh0Var2 = this.d;
        if (mh0Var2 == null) {
            pn1.x("flutterInvoker");
        } else {
            mh0Var = mh0Var2;
        }
        mh0Var.a(this, "runKoi", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(ZcyMainActivity zcyMainActivity, String str) {
        pn1.f(zcyMainActivity, "this$0");
        pn1.f(str, "$arguments");
        mh0 mh0Var = zcyMainActivity.d;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(zcyMainActivity, "runKoi", str);
    }

    private final void R(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("accId", str);
        if (str2 != null) {
            jSONObject.put("toSessionId", str2);
        }
        if (str3 != null) {
            jSONObject.put("zcySessionId", str3);
        }
        if (str4 != null) {
            jSONObject.put("accessChannelCode", str4);
        }
        mh0 mh0Var = this.d;
        mh0 mh0Var2 = null;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(this, "ENTER_IM_SESSION_SCENE_ACTION", jSONObject.toString());
        mh0 mh0Var3 = this.d;
        if (mh0Var3 == null) {
            pn1.x("flutterInvoker");
        } else {
            mh0Var2 = mh0Var3;
        }
        mh0Var2.a(this, "OPEN_PUSH", jSONObject.toString());
    }

    private final void S(String str) {
        if (this.d == null) {
            pn1.x("flutterInvoker");
        }
        mh0 mh0Var = this.d;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(this, "pushback", str);
    }

    private final void z() {
        f01 f01Var = this.f2577c;
        if (f01Var == null) {
            pn1.x("flutterChannel");
            f01Var = null;
        }
        f01Var.b(new b());
    }

    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) throws JSONException {
        pn1.f(flutterEngine, "flutterEngine");
        GeneratedPluginRegistrant.registerWith(flutterEngine);
        g01.a aVar = g01.f21411a;
        BinaryMessenger binaryMessenger = flutterEngine.getDartExecutor().getBinaryMessenger();
        pn1.e(binaryMessenger, "flutterEngine.dartExecutor.binaryMessenger");
        Pair pairB = g01.a.b(aVar, this, binaryMessenger, null, 4, null);
        f01 f01Var = (f01) pairB.component1();
        mh0 mh0Var = (mh0) pairB.component2();
        this.f2577c = f01Var;
        this.d = mh0Var;
        z();
        this.e = new ec3();
        f01 f01Var2 = this.f2577c;
        f01 f01Var3 = null;
        if (f01Var2 == null) {
            pn1.x("flutterChannel");
            f01Var2 = null;
        }
        ec3 ec3Var = this.e;
        pn1.c(ec3Var);
        f01Var2.c("requestPermission", ec3Var);
        f01 f01Var4 = this.f2577c;
        if (f01Var4 == null) {
            pn1.x("flutterChannel");
            f01Var4 = null;
        }
        ec3 ec3Var2 = this.e;
        pn1.c(ec3Var2);
        f01Var4.c("getRecentPhotos", ec3Var2);
        f01 f01Var5 = this.f2577c;
        if (f01Var5 == null) {
            pn1.x("flutterChannel");
        } else {
            f01Var3 = f01Var5;
        }
        ec3 ec3Var3 = this.e;
        pn1.c(ec3Var3);
        f01Var3.c("getThumbnail", ec3Var3);
        Intent intent = getIntent();
        pn1.e(intent, "intent");
        E(intent);
        Intent intent2 = getIntent();
        pn1.e(intent2, "intent");
        M(intent2);
    }

    @Override // defpackage.c82
    public void e(Context context, String str, String str2, Map<String, String> map) {
        Log.e("onNotification", "ZcyMainActivity onNotification, title: " + str + ", content: " + str2 + ", extMap: " + map);
        String strR = this.h.r(map);
        mh0 mh0Var = this.d;
        mh0 mh0Var2 = null;
        if (mh0Var == null) {
            pn1.x("flutterInvoker");
            mh0Var = null;
        }
        mh0Var.a(this, "onNotification", strR);
        if (map != null) {
            if (map.containsKey("operatorIds")) {
                mh0 mh0Var3 = this.d;
                if (mh0Var3 == null) {
                    pn1.x("flutterInvoker");
                } else {
                    mh0Var2 = mh0Var3;
                }
                mh0Var2.a(this, "RefreshH5WEB", "{\"pagetype\":\"_RefreshH5WEB_TODO_PAGETYPE\"}");
                return;
            }
            String str3 = map.get("bizType");
            if (str3 != null) {
                if (pn1.a(str3, "operator_message_list")) {
                    mh0 mh0Var4 = this.d;
                    if (mh0Var4 == null) {
                        pn1.x("flutterInvoker");
                    } else {
                        mh0Var2 = mh0Var4;
                    }
                    mh0Var2.a(this, "RefreshH5WEB", "{\"pagetype\":\"_RefreshH5WEB_OPERATOR_MESSAGE_LIST_PAGETYPE\"}");
                    return;
                }
                if (pn1.a(str3, "link_h5")) {
                    mh0 mh0Var5 = this.d;
                    if (mh0Var5 == null) {
                        pn1.x("flutterInvoker");
                    } else {
                        mh0Var2 = mh0Var5;
                    }
                    mh0Var2.a(this, "RefreshH5WEB", "{\"pagetype\":\"_RefreshH5WEB_LINK_H5_PAGETYPE\"}");
                }
            }
        }
    }

    @Override // defpackage.c82
    public void g(Context context, String str, String str2, String str3) throws JSONException {
        String string;
        Log.e("onNotificationOpened", "ZcyMainActivity onNotificationOpened, title: " + str + ", content: " + str2 + ", extMap: " + str3);
        if (str3 != null) {
            if (str3.length() == 0) {
                return;
            }
            I(str3);
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.has("appletId")) {
                K(str3);
                return;
            }
            if (jSONObject.has("operatorIds")) {
                String strF = t54.f26395a.f(str2);
                String strOptString = jSONObject.optString("operatorIds");
                pn1.e(strOptString, "jsonObject.optString(\"operatorIds\")");
                if (strF == null) {
                    string = APPConfig.INSTANCE.getBuildConfig().getHost() + "/m/todo/index.html?operatorId=" + strOptString + "&source=push";
                } else if (ke.f23322a.g()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(p.v(APPConfig.INSTANCE.getBuildConfig().getHost() + "/m", "://m", "://h", false, 4, null));
                    sb.append("/merchant-app/order-detail.html?orderId=");
                    sb.append(strF);
                    string = sb.toString();
                } else {
                    string = APPConfig.INSTANCE.getBuildConfig().getHost() + "/order-center/detail?orderId=" + strF;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", string);
                jSONObject2.put("pagetype", "_RefreshH5WEB_TODO_PAGETYPE");
                jSONObject2.put("operatorId", strOptString);
                String string2 = jSONObject2.toString();
                pn1.e(string2, "arguments.toString()");
                K(string2);
                A(RequestConstant.ENV_ONLINE);
                return;
            }
            if (jSONObject.has("bizType")) {
                String strOptString2 = jSONObject.optString("bizType");
                String strOptString3 = jSONObject.optString("url");
                if (pn1.a(strOptString2, "link_h5")) {
                    boolean zOptBoolean = jSONObject.has("share") ? jSONObject.optBoolean("share") : false;
                    K("{\"url\":\"" + (strOptString3 + ((strOptString3 == null || !StringsKt__StringsKt.C(strOptString3, "?", false, 2, null)) ? "?" : "&") + "share=" + zOptBoolean + "&source=push") + "\",\"pagetype\":\"_RefreshH5WEB_LINK_H5_PAGETYPE\"}");
                    return;
                }
                if (pn1.a(strOptString2, "operator_message_list")) {
                    pn1.e(strOptString3, "url");
                    K("{\"url\":\"" + (strOptString3 + (StringsKt__StringsKt.C(strOptString3, "?", false, 2, null) ? "&" : "?") + "source=push") + "\",\"pagetype\":\"_RefreshH5WEB_OPERATOR_MESSAGE_LIST_PAGETYPE\"}");
                }
            }
        }
    }

    @Override // defpackage.c82
    public void k(Context context, String str, String str2, String str3, String str4) {
        S(str3);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t23.a().d(this);
        O();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        try {
            super.onDestroy();
            t23.a().e(this);
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
            BroadcastReceiver broadcastReceiver = this.f2576b;
            f01 f01Var = null;
            if (broadcastReceiver == null) {
                pn1.x("receiver");
                broadcastReceiver = null;
            }
            localBroadcastManager.unregisterReceiver(broadcastReceiver);
            f01 f01Var2 = this.f2577c;
            if (f01Var2 == null) {
                pn1.x("flutterChannel");
            } else {
                f01Var = f01Var2;
            }
            f01Var.j(new String[]{"closeFlutterView", "getFlutterViewVisibility", "gotoLoginPage", "H5WEB", "requestPermission", "getRecentPhotos", "getThumbnail"});
        } catch (Exception unused) {
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) throws JSONException {
        pn1.f(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        Intent intent2 = getIntent();
        if (intent2.hasExtra("fromBadger")) {
            if (this.d == null) {
                pn1.x("flutterInvoker");
            }
            mh0 mh0Var = this.d;
            if (mh0Var == null) {
                pn1.x("flutterInvoker");
                mh0Var = null;
            }
            mh0Var.a(this, "ENTER_IM_SESSION_SCENE_ACTION", intent2.getStringExtra("arguments"));
        }
        if (intent2.hasExtra("extraMap")) {
            g(this, intent2.getStringExtra("title"), intent2.getStringExtra("summary"), intent2.getStringExtra("extraMap"));
            return;
        }
        pn1.e(intent2, "tint");
        E(intent2);
        M(intent2);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        ec3 ec3Var = this.e;
        if (ec3Var != null) {
            ec3Var.m(i, iArr);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        super.startActivity(intent);
    }
}
