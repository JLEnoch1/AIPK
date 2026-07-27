package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.ei;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class io3 implements FlutterPlugin, MethodChannel.MethodCallHandler {
    static String h;
    private static u80 l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f22817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Map<String, Integer> f22815c = new HashMap();

    @SuppressLint({"UseSparseArrays"})
    static final Map<Integer, l80> d = new HashMap();
    private static final Object e = new Object();
    private static final Object f = new Object();
    static int g = 0;
    private static int i = 0;
    private static int j = 1;
    private static int k = 0;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l80 f22818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f22819b;

        a(l80 l80Var, MethodChannel.Result result) {
            this.f22818a = l80Var;
            this.f22819b = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (io3.f) {
                io3.this.l(this.f22818a);
            }
            this.f22819b.success(null);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l80 f22821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f22822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f22823c;

        b(l80 l80Var, String str, MethodChannel.Result result) {
            this.f22821a = l80Var;
            this.f22822b = str;
            this.f22823c = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (io3.f) {
                l80 l80Var = this.f22821a;
                if (l80Var != null) {
                    io3.this.l(l80Var);
                }
                try {
                    if (iz1.c(io3.g)) {
                        Log.d("Sqflite", "delete database " + this.f22822b);
                    }
                    l80.o(this.f22822b);
                } catch (Exception e) {
                    Log.e("Sqflite", "error " + e + " while closing database " + io3.k);
                }
            }
            this.f22823c.success(null);
        }
    }

    private void A(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) methodCall.argument("id")).intValue();
        l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        if (iz1.b(l80VarN.d)) {
            Log.d("Sqflite", l80VarN.A() + "closing " + iIntValue + " " + l80VarN.f23843b);
        }
        String str = l80VarN.f23843b;
        synchronized (e) {
            d.remove(Integer.valueOf(iIntValue));
            if (l80VarN.f23842a) {
                f22815c.remove(str);
            }
        }
        l.b(l80VarN, new a(l80VarN, result));
    }

    private void B(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Boolean.valueOf(l80.x((String) methodCall.argument(FileAttachment.KEY_PATH))));
    }

    private void C(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument(com.taobao.agoo.a.a.b.JSON_CMD);
        HashMap map = new HashMap();
        if ("get".equals(str)) {
            int i2 = g;
            if (i2 > 0) {
                map.put("logLevel", Integer.valueOf(i2));
            }
            Map<Integer, l80> map2 = d;
            if (!map2.isEmpty()) {
                HashMap map3 = new HashMap();
                for (Map.Entry<Integer, l80> entry : map2.entrySet()) {
                    l80 value = entry.getValue();
                    HashMap map4 = new HashMap();
                    map4.put(FileAttachment.KEY_PATH, value.f23843b);
                    map4.put("singleInstance", Boolean.valueOf(value.f23842a));
                    int i3 = value.d;
                    if (i3 > 0) {
                        map4.put("logLevel", Integer.valueOf(i3));
                    }
                    map3.put(entry.getKey().toString(), map4);
                }
                map.put("databases", map3);
            }
        }
        result.success(map);
    }

    private void D(MethodCall methodCall, MethodChannel.Result result) {
        f90.f20730a = Boolean.TRUE.equals(methodCall.arguments());
        f90.f20732c = f90.f20731b && f90.f20730a;
        if (!f90.f20730a) {
            g = 0;
        } else if (f90.f20732c) {
            g = 2;
        } else if (f90.f20730a) {
            g = 1;
        }
        result.success(null);
    }

    private void E(MethodCall methodCall, MethodChannel.Result result) {
        l80 l80Var;
        Map<Integer, l80> map;
        String str = (String) methodCall.argument(FileAttachment.KEY_PATH);
        synchronized (e) {
            if (iz1.c(g)) {
                Log.d("Sqflite", "Look for " + str + " in " + f22815c.keySet());
            }
            Map<String, Integer> map2 = f22815c;
            Integer num = map2.get(str);
            if (num == null || (l80Var = (map = d).get(num)) == null || !l80Var.i.isOpen()) {
                l80Var = null;
            } else {
                if (iz1.c(g)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(l80Var.A());
                    sb.append("found single instance ");
                    sb.append(l80Var.E() ? "(in transaction) " : "");
                    sb.append(num);
                    sb.append(" ");
                    sb.append(str);
                    Log.d("Sqflite", sb.toString());
                }
                map.remove(num);
                map2.remove(str);
            }
        }
        b bVar = new b(l80Var, str, result);
        u80 u80Var = l;
        if (u80Var != null) {
            u80Var.b(l80Var, bVar);
        } else {
            bVar.run();
        }
    }

    private void F(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: do3
            @Override // java.lang.Runnable
            public final void run() {
                io3.q(methodCall, result, l80VarN);
            }
        });
    }

    private void H(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: ao3
            @Override // java.lang.Runnable
            public final void run() {
                io3.r(methodCall, result, l80VarN);
            }
        });
    }

    private void I(final MethodCall methodCall, final MethodChannel.Result result) {
        final int i2;
        l80 l80Var;
        final String str = (String) methodCall.argument(FileAttachment.KEY_PATH);
        final Boolean bool = (Boolean) methodCall.argument("readOnly");
        final boolean zO = o(str);
        boolean z = (Boolean.FALSE.equals(methodCall.argument("singleInstance")) || zO) ? false : true;
        if (z) {
            synchronized (e) {
                if (iz1.c(g)) {
                    Log.d("Sqflite", "Look for " + str + " in " + f22815c.keySet());
                }
                Integer num = f22815c.get(str);
                if (num != null && (l80Var = d.get(num)) != null) {
                    if (l80Var.i.isOpen()) {
                        if (iz1.c(g)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(l80Var.A());
                            sb.append("re-opened single instance ");
                            sb.append(l80Var.E() ? "(in transaction) " : "");
                            sb.append(num);
                            sb.append(" ");
                            sb.append(str);
                            Log.d("Sqflite", sb.toString());
                        }
                        result.success(x(num.intValue(), true, l80Var.E()));
                        return;
                    }
                    if (iz1.c(g)) {
                        Log.d("Sqflite", l80Var.A() + "single instance database of " + str + " not opened");
                    }
                }
            }
        }
        Object obj = e;
        synchronized (obj) {
            i2 = k + 1;
            k = i2;
        }
        final l80 l80Var2 = new l80(this.f22816a, str, i2, z, g);
        synchronized (obj) {
            if (l == null) {
                u80 u80VarB = t80.b("Sqflite", j, i);
                l = u80VarB;
                u80VarB.start();
                if (iz1.b(l80Var2.d)) {
                    Log.d("Sqflite", l80Var2.A() + "starting worker pool with priority " + i);
                }
            }
            l80Var2.h = l;
            if (iz1.b(l80Var2.d)) {
                Log.d("Sqflite", l80Var2.A() + "opened " + i2 + " " + str);
            }
            final boolean z2 = z;
            l.b(l80Var2, new Runnable() { // from class: fo3
                @Override // java.lang.Runnable
                public final void run() {
                    io3.s(zO, str, result, bool, l80Var2, methodCall, z2, i2);
                }
            });
        }
    }

    private void K(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: eo3
            @Override // java.lang.Runnable
            public final void run() {
                io3.t(methodCall, result, l80VarN);
            }
        });
    }

    private void L(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: bo3
            @Override // java.lang.Runnable
            public final void run() {
                io3.u(methodCall, result, l80VarN);
            }
        });
    }

    private void M(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: go3
            @Override // java.lang.Runnable
            public final void run() {
                io3.v(methodCall, l80VarN, result);
            }
        });
    }

    private void N(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: co3
            @Override // java.lang.Runnable
            public final void run() {
                io3.w(methodCall, result, l80VarN);
            }
        });
    }

    private Context getContext() {
        return this.f22816a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(l80 l80Var) {
        try {
            if (iz1.b(l80Var.d)) {
                Log.d("Sqflite", l80Var.A() + "closing database ");
            }
            l80Var.k();
        } catch (Exception e2) {
            Log.e("Sqflite", "error " + e2 + " while closing database " + k);
        }
        synchronized (e) {
            if (d.isEmpty() && l != null) {
                if (iz1.b(l80Var.d)) {
                    Log.d("Sqflite", l80Var.A() + "stopping thread");
                }
                l.c();
                l = null;
            }
        }
    }

    private l80 m(int i2) {
        return d.get(Integer.valueOf(i2));
    }

    private l80 n(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) methodCall.argument("id")).intValue();
        l80 l80VarM = m(iIntValue);
        if (l80VarM != null) {
            return l80VarM;
        }
        result.error("sqlite_error", "database_closed " + iIntValue, null);
        return null;
    }

    static boolean o(String str) {
        return str == null || str.equals(":memory:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(MethodCall methodCall, MethodChannel.Result result, l80 l80Var) {
        l80Var.v(new ua2(methodCall, result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(MethodCall methodCall, MethodChannel.Result result, l80 l80Var) {
        l80Var.insert(new ua2(methodCall, result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(boolean z, String str, MethodChannel.Result result, Boolean bool, l80 l80Var, MethodCall methodCall, boolean z2, int i2) {
        synchronized (f) {
            if (!z) {
                try {
                    File file = new File(new File(str).getParent());
                    if (!file.exists() && !file.mkdirs() && !file.exists()) {
                        result.error("sqlite_error", "open_failed " + str, null);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                if (Boolean.TRUE.equals(bool)) {
                    l80Var.M();
                } else {
                    l80Var.L();
                }
                synchronized (e) {
                    if (z2) {
                        f22815c.put(str, Integer.valueOf(i2));
                        d.put(Integer.valueOf(i2), l80Var);
                    } else {
                        d.put(Integer.valueOf(i2), l80Var);
                    }
                }
                if (iz1.b(l80Var.d)) {
                    Log.d("Sqflite", l80Var.A() + "opened " + i2 + " " + str);
                }
                result.success(x(i2, false, false));
            } catch (Exception e2) {
                l80Var.D(e2, new ua2(methodCall, result));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(MethodCall methodCall, MethodChannel.Result result, l80 l80Var) {
        l80Var.query(new ua2(methodCall, result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(MethodCall methodCall, MethodChannel.Result result, l80 l80Var) {
        l80Var.N(new ua2(methodCall, result));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v(MethodCall methodCall, l80 l80Var, MethodChannel.Result result) {
        try {
            l80Var.i.setLocale(w54.d((String) methodCall.argument("locale")));
            result.success(null);
        } catch (Exception e2) {
            result.error("sqlite_error", "Error calling setLocale: " + e2.getMessage(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(MethodCall methodCall, MethodChannel.Result result, l80 l80Var) {
        l80Var.update(new ua2(methodCall, result));
    }

    static Map x(int i2, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(i2));
        if (z) {
            map.put("recovered", Boolean.TRUE);
        }
        if (z2) {
            map.put("recoveredInTransaction", Boolean.TRUE);
        }
        return map;
    }

    private void y(Context context, BinaryMessenger binaryMessenger) {
        this.f22816a = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.f22817b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    private void z(final MethodCall methodCall, final MethodChannel.Result result) {
        final l80 l80VarN = n(methodCall, result);
        if (l80VarN == null) {
            return;
        }
        l.b(l80VarN, new Runnable() { // from class: ho3
            @Override // java.lang.Runnable
            public final void run() {
                l80VarN.h(methodCall, result);
            }
        });
    }

    void G(MethodCall methodCall, MethodChannel.Result result) {
        if (h == null) {
            h = this.f22816a.getDatabasePath("tekartik_sqflite.db").getParent();
        }
        result.success(h);
    }

    void J(MethodCall methodCall, MethodChannel.Result result) {
        Object objArgument = methodCall.argument("androidThreadPriority");
        if (objArgument != null) {
            i = ((Integer) objArgument).intValue();
        }
        Object objArgument2 = methodCall.argument("androidThreadCount");
        if (objArgument2 != null && !objArgument2.equals(Integer.valueOf(j))) {
            j = ((Integer) objArgument2).intValue();
            u80 u80Var = l;
            if (u80Var != null) {
                u80Var.c();
                l = null;
            }
        }
        Integer numA = iz1.a(methodCall);
        if (numA != null) {
            g = numA.intValue();
        }
        result.success(null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        y(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f22816a = null;
        this.f22817b.setMethodCallHandler(null);
        this.f22817b = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1319569547:
                if (str.equals("execute")) {
                    b2 = 0;
                }
                break;
            case -1253581933:
                if (str.equals("closeDatabase")) {
                    b2 = 1;
                }
                break;
            case -1249474914:
                if (str.equals("options")) {
                    b2 = 2;
                }
                break;
            case -1183792455:
                if (str.equals("insert")) {
                    b2 = 3;
                }
                break;
            case -838846263:
                if (str.equals("update")) {
                    b2 = 4;
                }
                break;
            case -396289107:
                if (str.equals("androidSetLocale")) {
                    b2 = 5;
                }
                break;
            case -263511994:
                if (str.equals("deleteDatabase")) {
                    b2 = 6;
                }
                break;
            case -198450538:
                if (str.equals("debugMode")) {
                    b2 = 7;
                }
                break;
            case -17190427:
                if (str.equals("openDatabase")) {
                    b2 = 8;
                }
                break;
            case 93509434:
                if (str.equals(com.umeng.ccg.a.y)) {
                    b2 = 9;
                }
                break;
            case 95458899:
                if (str.equals("debug")) {
                    b2 = 10;
                }
                break;
            case 107944136:
                if (str.equals("query")) {
                    b2 = 11;
                }
                break;
            case 956410295:
                if (str.equals("databaseExists")) {
                    b2 = 12;
                }
                break;
            case 1193546321:
                if (str.equals("queryCursorNext")) {
                    b2 = ei.k;
                }
                break;
            case 1385449135:
                if (str.equals("getPlatformVersion")) {
                    b2 = ei.l;
                }
                break;
            case 1863829223:
                if (str.equals("getDatabasesPath")) {
                    b2 = ei.m;
                }
                break;
        }
        switch (b2) {
            case 0:
                F(methodCall, result);
                break;
            case 1:
                A(methodCall, result);
                break;
            case 2:
                J(methodCall, result);
                break;
            case 3:
                H(methodCall, result);
                break;
            case 4:
                N(methodCall, result);
                break;
            case 5:
                M(methodCall, result);
                break;
            case 6:
                E(methodCall, result);
                break;
            case 7:
                D(methodCall, result);
                break;
            case 8:
                I(methodCall, result);
                break;
            case 9:
                z(methodCall, result);
                break;
            case 10:
                C(methodCall, result);
                break;
            case 11:
                K(methodCall, result);
                break;
            case 12:
                B(methodCall, result);
                break;
            case 13:
                L(methodCall, result);
                break;
            case 14:
                result.success("Android " + Build.VERSION.RELEASE);
                break;
            case 15:
                G(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
