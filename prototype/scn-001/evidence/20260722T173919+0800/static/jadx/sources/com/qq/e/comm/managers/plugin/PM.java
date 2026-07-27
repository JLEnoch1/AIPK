package com.qq.e.comm.managers.plugin;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.qq.e.comm.constants.Sig;
import com.qq.e.comm.managers.status.SDKStatus;
import com.qq.e.comm.pi.POFactory;
import com.qq.e.comm.util.GDTLogger;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PM {
    public static final int CALL_START_BY_DEV = 1;
    private static final Map<Class<?>, String> s = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f17704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17705c;
    private File d;
    private volatile int e;
    private DexClassLoader f;
    private RandomAccessFile g;
    private FileLock h;
    private boolean i;
    private volatile POFactory j;
    private int k;
    private int l;
    private Future<Boolean> m;
    private boolean o;
    private String p;
    private JSONObject q;
    private int r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExecutorService f17703a = Executors.newSingleThreadExecutor();
    private boolean n = false;

    class a implements Callable<Boolean> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            h.b(PM.this.f17704b);
            PM.this.q();
            if (!PM.this.i) {
                PM pm = PM.this;
                pm.i = pm.tryLockUpdate();
            }
            if (PM.this.p()) {
                PM.this.l = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                PM.this.l();
            }
            PM.this.k = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            return Boolean.TRUE;
        }
    }

    class b extends HashMap<Class<?>, String> {
        b() {
            put(POFactory.class, "com.qq.e.comm.plugin.POFactoryImpl");
        }
    }

    public PM(Context context, f fVar) {
        this.f17704b = context.getApplicationContext();
        i.a(context);
        o();
    }

    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            int pluginVersion = getPluginVersion();
            if (pluginVersion > 10000) {
                jSONObject.put("vas", this.p);
            }
            jSONObject.put(com.umeng.analytics.pro.f.T, pluginVersion);
            jSONObject.put("sig", this.f17705c);
            jSONObject.put(com.aliyun.ams.emas.push.notification.b.APP_ID, com.qq.e.comm.managers.a.b().a());
            jSONObject.put("pn", i.a(this.f17704b));
            jSONObject.put("ict", this.k);
            jSONObject.put("mup", this.i);
            jSONObject.put("ifg", this.r);
            jSONObject.put("pct", this.l);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private void f() {
    }

    private ClassLoader h() {
        return Sig.ASSET_PLUGIN_SIG == null ? getClass().getClassLoader() : this.f;
    }

    private boolean j() {
        if (!this.i) {
            return false;
        }
        try {
            this.r = 1;
            Context context = this.f17704b;
            com.qq.e.comm.managers.plugin.b.a(context, h.m(context), h.n(this.f17704b));
            this.f17705c = Sig.ASSET_PLUGIN_SIG;
            this.d = h.m(this.f17704b);
            this.e = SDKStatus.getBuildInPluginVersion();
            return true;
        } catch (Throwable th) {
            GDTLogger.e("插件初始化失败 ");
            com.qq.e.comm.managers.plugin.a.a(th, th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        File file = this.d;
        if (file != null) {
            file.getAbsolutePath();
        }
        if (this.f17705c == null || this.d == null) {
            this.f = null;
            return;
        }
        try {
            this.f = new DexClassLoader(this.d.getAbsolutePath(), h.h(this.f17704b).getAbsolutePath(), null, getClass().getClassLoader());
            r();
        } catch (Throwable th) {
            GDTLogger.e("插件ClassLoader构造发生异常", th);
            f();
            com.qq.e.comm.managers.plugin.a.a(th, th.getMessage());
        }
    }

    private boolean n() {
        if (this.o) {
            return false;
        }
        if (this.i) {
            g gVar = new g(h.j(this.f17704b), h.k(this.f17704b));
            if (gVar.c(this.f17704b, false)) {
                this.r = 3;
                h.c(this.f17704b);
                gVar.d(h.m(this.f17704b), h.n(this.f17704b), this.f17704b);
            }
        }
        g gVar2 = new g(h.m(this.f17704b), h.n(this.f17704b));
        if (!gVar2.c(this.f17704b, true)) {
            return false;
        }
        if (gVar2.e() < SDKStatus.getBuildInPluginVersion()) {
            SDKStatus.getBuildInPluginVersion();
            return false;
        }
        if (this.r == 0) {
            this.r = 2;
        }
        this.f17705c = gVar2.b();
        this.e = gVar2.e();
        this.d = h.m(this.f17704b);
        this.p = gVar2.c();
        this.n = true;
        return true;
    }

    private void o() {
        this.n = false;
        this.m = this.f17703a.submit(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean p() {
        /*
            r3 = this;
            r0 = 0
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L15
            boolean r1 = r3.n()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L10
            boolean r1 = r3.j()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L11
        L10:
            r0 = 1
        L11:
            java.lang.System.currentTimeMillis()
            return r0
        L15:
            r1 = move-exception
            java.lang.String r2 = "插件加载出现异常"
            com.qq.e.comm.util.GDTLogger.e(r2, r1)     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = r1.getMessage()     // Catch: java.lang.Throwable -> L26
            com.qq.e.comm.managers.plugin.a.a(r1, r2)     // Catch: java.lang.Throwable -> L26
            java.lang.System.currentTimeMillis()
            return r0
        L26:
            r0 = move-exception
            java.lang.System.currentTimeMillis()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qq.e.comm.managers.plugin.PM.p():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        SharedPreferences sharedPreferences = this.f17704b.getSharedPreferences("start_crash", 0);
        if (sharedPreferences.getInt("crash_count", 0) >= 2) {
            this.o = true;
            sharedPreferences.edit().remove("crash_count").commit();
            GDTLogger.e("加载本地插件");
        }
    }

    private void r() {
    }

    private void s() {
        Future<Boolean> future = this.m;
        if (future != null) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public <T> T getFactory(Class<T> cls) throws e {
        s();
        Objects.toString(cls);
        ClassLoader classLoaderH = h();
        getClass().getClassLoader();
        if (classLoaderH == null) {
            throw new e("Fail to init GDTADPLugin,PluginClassLoader == null;while loading factory impl for:" + cls);
        }
        try {
            String str = s.get(cls);
            if (TextUtils.isEmpty(str)) {
                throw new e("factory  implemention name is not specified for interface:" + cls.getName());
            }
            Class<?> clsLoadClass = classLoaderH.loadClass(str);
            T tCast = cls.cast(clsLoadClass.getDeclaredMethod("getInstance", Context.class, JSONObject.class).invoke(clsLoadClass, this.f17704b, c()));
            Objects.toString(tCast);
            return tCast;
        } catch (Throwable th) {
            throw new e("Fail to getfactory implement instance for interface:" + cls.getName(), th);
        }
    }

    public POFactory getPOFactory() throws e {
        return getPOFactory(true, false);
    }

    public int getPluginVersion() {
        s();
        return this.e;
    }

    public JSONObject getStartCaller(int i) {
        if (this.q == null) {
            this.q = new JSONObject();
        }
        try {
            this.q.put("scr", i);
        } catch (JSONException unused) {
        }
        return this.q;
    }

    public boolean tryLockUpdate() {
        try {
            File fileI = h.i(this.f17704b);
            if (!fileI.exists()) {
                fileI.createNewFile();
                h.e("lock", fileI);
            }
            if (!fileI.exists()) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(fileI, "rw");
            this.g = randomAccessFile;
            FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
            this.h = fileLockTryLock;
            if (fileLockTryLock == null) {
                return false;
            }
            this.g.writeByte(37);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public POFactory getPOFactory(boolean z, boolean z2) throws e {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    try {
                        this.j = (POFactory) getFactory(POFactory.class);
                    } catch (e e) {
                        if (!this.n) {
                            throw e;
                        }
                        GDTLogger.e("插件加载错误，回退到内置版本");
                        this.o = true;
                        o();
                        this.j = (POFactory) getFactory(POFactory.class);
                    }
                }
            }
        }
        if (z && this.j != null) {
            this.j.start(getStartCaller(z2 ? 0 : 2));
        }
        return this.j;
    }
}
