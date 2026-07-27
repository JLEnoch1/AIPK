package defpackage;

import android.content.Context;
import android.util.Log;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class p01 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f25093c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MethodChannel f25095b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final p01 a(Context context, MethodChannel methodChannel) {
            pn1.f(context, f.X);
            pn1.f(methodChannel, "methodChannel");
            return new p01(context, methodChannel, null);
        }
    }

    private p01(Context context, MethodChannel methodChannel) {
        this.f25094a = context;
        this.f25095b = methodChannel;
    }

    public /* synthetic */ p01(Context context, MethodChannel methodChannel, ce0 ce0Var) {
        this(context, methodChannel);
    }

    public static /* synthetic */ void c(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.b(obj, result);
    }

    public static /* synthetic */ void e(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.d(obj, result);
    }

    public static /* synthetic */ void g(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.f(obj, result);
    }

    public static /* synthetic */ void i(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.h(obj, result);
    }

    public static /* synthetic */ void l(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.k(obj, result);
    }

    public static /* synthetic */ void p(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.o(obj, result);
    }

    public static /* synthetic */ void s(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.r(obj, result);
    }

    public static /* synthetic */ void u(p01 p01Var, Object obj, MethodChannel.Result result, int i, Object obj2) {
        if ((i & 2) != 0) {
            result = null;
        }
        p01Var.t(obj, result);
    }

    public final void a() {
        j("goBack", null, null);
    }

    public final void b(Object obj, MethodChannel.Result result) {
        j("bindDevice", obj, result);
    }

    public final void d(Object obj, MethodChannel.Result result) {
        j("enterCommonWebview", obj, result);
    }

    public final void f(Object obj, MethodChannel.Result result) {
        j("enterIMSessionScene", obj, result);
    }

    public final void h(Object obj, MethodChannel.Result result) {
        j("enterMessagesScene", obj, result);
    }

    public final void j(String str, Object obj, MethodChannel.Result result) {
        pn1.f(str, "methodName");
        if (result == null) {
            this.f25095b.invokeMethod(str, obj);
        } else {
            this.f25095b.invokeMethod(str, obj, result);
        }
    }

    public final void k(Object obj, MethodChannel.Result result) {
        Log.d("LogHelper#", "onEventCustomReport... do invoke:onEventCustomReport,methodChannel:");
        j("onEventCustomReport", obj, result);
    }

    public final void m(Object obj) {
        j("onNotification", obj, null);
    }

    public final void n(Object obj) {
        j("onNotificationOpened", obj, null);
    }

    public final void o(Object obj, MethodChannel.Result result) {
        j("openPush", obj, result);
    }

    public final void q(MethodChannel.Result result) {
        j("queryIMMessageStatus", null, result);
    }

    public final void r(Object obj, MethodChannel.Result result) {
        j("recvOperatorPushNotices", obj, result);
    }

    public final void t(Object obj, MethodChannel.Result result) {
        j("refreshCommonWebview", obj, result);
    }

    public final void v(Object obj) {
        j("runKoi", obj, null);
    }

    public final void w(String str, MethodChannel.Result result) {
        pn1.f(str, "arguments");
        j("switchTab", str, result);
    }
}
