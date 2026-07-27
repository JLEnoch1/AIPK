package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import cn.gov.zcy.gpcclient.GPCClientApp;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class mh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p01 f24237a;

    public static final class a implements MethodChannel.Result {
        a() {
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void error(String str, String str2, Object obj) {
            pn1.f(str, "p0");
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void notImplemented() {
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void success(Object obj) {
        }
    }

    public static final class b implements MethodChannel.Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f24238a;

        b(Context context) {
            this.f24238a = context;
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void error(String str, String str2, Object obj) {
            pn1.f(str, "errorCode");
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void notImplemented() {
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void success(Object obj) {
            if (obj != null) {
                Context context = this.f24238a;
                Intent intent = new Intent("EVALUATE_MESSAGE_STATUS_ACTION");
                intent.putExtra("arguments", obj.toString());
                LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
            }
        }
    }

    public mh0(p01 p01Var) {
        pn1.f(p01Var, "flutterInvoker");
        this.f24237a = p01Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(Context context, String str, String str2) {
        Activity activity;
        pn1.f(context, f.X);
        if (str != null) {
            switch (str.hashCode()) {
                case -1732438934:
                    if (str.equals("onNotification")) {
                        this.f24237a.m(str2);
                        break;
                    }
                    break;
                case -1660171280:
                    if (str.equals("IM_MESSAGE_STATUS_ACTION")) {
                        this.f24237a.q(new b(context));
                        break;
                    }
                    break;
                case -937733773:
                    if (str.equals("onNotificationOpened")) {
                        this.f24237a.n(str2);
                        break;
                    }
                    break;
                case -919839494:
                    if (str.equals("runKoi")) {
                        this.f24237a.v(str2);
                        break;
                    }
                    break;
                case 2030823:
                    if (str.equals("BACK") && (activity = d40.f20014a.getActivity()) != null) {
                        if (!(activity instanceof ZcyMainActivity)) {
                            GPCClientApp.f2550c.d().d();
                        } else {
                            this.f24237a.a();
                        }
                    }
                    break;
                case 27246993:
                    if (str.equals("operator_message_list")) {
                        p01.s(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 67411951:
                    if (str.equals("OPEN_PUSH")) {
                        p01.p(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 68158247:
                    if (str.equals("H5WEB")) {
                        p01.e(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 94983500:
                    if (str.equals("RefreshH5WEB")) {
                        p01.u(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 638654045:
                    if (str.equals("ON_EVENT_CUSTOM_REPORT")) {
                        p01.l(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 639092870:
                    if (str.equals("DEVICE_BIND")) {
                        p01.c(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 1346481000:
                    if (str.equals("TAB_INDEX") && str2 != null) {
                        this.f24237a.w(str2, null);
                    }
                    break;
                case 1389667398:
                    if (str.equals("ENTER_IM_SESSION_SCENE_ACTION")) {
                        p01.g(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
                case 1776391937:
                    if (str.equals("pushback")) {
                        this.f24237a.j("pushback", str2, new a());
                        break;
                    }
                    break;
                case 1926859610:
                    if (str.equals("ENTER_IM_MESSAGE_PAGE_ACTION")) {
                        p01.i(this.f24237a, str2, null, 2, null);
                        break;
                    }
                    break;
            }
        }
    }
}
