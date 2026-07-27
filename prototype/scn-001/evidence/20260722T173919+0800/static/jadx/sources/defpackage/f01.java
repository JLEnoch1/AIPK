package defpackage;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f01 implements MethodChannel.MethodCallHandler {
    public static final a f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MethodChannel f20659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, WeakReference<ia2>> f20660c;
    private boolean d;
    private ArrayList<mm2> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final f01 a(Context context, MethodChannel methodChannel) {
            pn1.f(context, f.X);
            pn1.f(methodChannel, "methodChannel");
            f01 f01Var = new f01(context, methodChannel, null);
            f01Var.e();
            return f01Var;
        }
    }

    private f01(Context context, MethodChannel methodChannel) {
        this.f20658a = context;
        this.f20659b = methodChannel;
        this.f20660c = new HashMap<>();
        this.e = new ArrayList<>();
    }

    public /* synthetic */ f01(Context context, MethodChannel methodChannel, ce0 ce0Var) {
        this(context, methodChannel);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d(io.flutter.plugin.common.MethodCall r5, io.flutter.plugin.common.MethodChannel.Result r6) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.d(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.f20659b.setMethodCallHandler(this);
    }

    private final boolean g(String str, Object obj, MethodChannel.Result result) {
        WeakReference<ia2> weakReference = this.f20660c.get(str);
        if ((weakReference != null ? weakReference.get() : null) == null) {
            return false;
        }
        ia2 ia2Var = weakReference.get();
        pn1.c(ia2Var);
        ia2Var.a(this.f20658a, str, obj, result);
        return true;
    }

    public final void b(mm2 mm2Var) {
        pn1.f(mm2Var, "listener");
        this.e.add(mm2Var);
    }

    public final void c(String str, ia2 ia2Var) {
        pn1.f(str, "methodName");
        pn1.f(ia2Var, "handler");
        this.f20660c.put(str, new WeakReference<>(ia2Var));
    }

    public final boolean f() {
        return this.d;
    }

    public final void h(mm2 mm2Var) {
        pn1.f(mm2Var, "listener");
        this.e.remove(mm2Var);
    }

    public final void i(String str) {
        pn1.f(str, "methodName");
        this.f20660c.remove(str);
    }

    public final void j(String[] strArr) {
        pn1.f(strArr, "methodNames");
        for (String str : strArr) {
            i(str);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        d(methodCall, result);
    }
}
