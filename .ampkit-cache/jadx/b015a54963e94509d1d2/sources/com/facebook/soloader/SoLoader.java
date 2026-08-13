package com.facebook.soloader;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import defpackage.ek0;
import defpackage.ym3;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class SoLoader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    static ym3 f9129b;

    @GuardedBy
    @Nullable
    private static i f;

    @GuardedBy
    @Nullable
    private static b g;

    @GuardedBy
    private static int k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f9130c = new ReentrantReadWriteLock();

    @GuardedBy
    @Nullable
    private static g[] d = null;
    private static int e = 0;

    @GuardedBy
    private static final HashSet<String> h = new HashSet<>();

    @GuardedBy
    private static final Map<String, Object> i = new HashMap();
    private static final Set<String> j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f9128a = true;

    @TargetApi(14)
    @ek0
    private static class Api14Utils {
        private Api14Utils() {
        }

        public static String a() {
            ClassLoader classLoader = SoLoader.class.getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                try {
                    return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]).invoke((BaseDexClassLoader) classLoader, new Object[0]);
                } catch (Exception e) {
                    throw new RuntimeException("Cannot call getLdLibraryPath", e);
                }
            }
            throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
        }
    }

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        WrongAbiError(Throwable th) {
            super("APK was built for a different platform");
            initCause(th);
        }
    }

    static class a implements ym3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f9132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9133c;
        final /* synthetic */ Runtime d;
        final /* synthetic */ Method e;

        a(boolean z, String str, String str2, Runtime runtime, Method method) {
            this.f9131a = z;
            this.f9132b = str;
            this.f9133c = str2;
            this.d = runtime;
            this.e = method;
        }

        private String b(String str) {
            try {
                File file = new File(str);
                MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                            fileInputStream.close();
                            return str2;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (IOException e) {
                return e.toString();
            } catch (NoSuchAlgorithmException e2) {
                return e2.toString();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
        
            if (r1 == null) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            android.util.Log.e("SoLoader", "Error when loading lib: " + r1 + " lib hash: " + b(r10) + " search path is " + r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
        
            return;
         */
        @Override // defpackage.ym3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(String str, int i) {
            if (!this.f9131a) {
                System.load(str);
                return;
            }
            String str2 = (i & 4) == 4 ? this.f9132b : this.f9133c;
            try {
                try {
                    synchronized (this.d) {
                        try {
                            String str3 = Build.VERSION.SDK_INT <= 27 ? (String) this.e.invoke(this.d, str, SoLoader.class.getClassLoader(), str2) : (String) this.e.invoke(this.d, str, SoLoader.class.getClassLoader());
                            try {
                                if (str3 != null) {
                                    throw new UnsatisfiedLinkError(str3);
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    if (0 != 0) {
                        Log.e("SoLoader", "Error when loading lib: " + ((String) null) + " lib hash: " + b(str) + " search path is " + str2);
                    }
                    throw th3;
                }
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new RuntimeException("Error: Cannot load " + str, e);
            }
        }
    }

    private static void a() {
        ReentrantReadWriteLock reentrantReadWriteLock = f9130c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (d == null) {
                throw new RuntimeException("SoLoader.init() not yet called");
            }
            reentrantReadWriteLock.readLock().unlock();
        } catch (Throwable th) {
            f9130c.readLock().unlock();
            throw th;
        }
    }

    private static void b(String str, int i2, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        ReentrantReadWriteLock reentrantReadWriteLock;
        boolean z;
        UnsatisfiedLinkError unsatisfiedLinkError;
        boolean z2;
        ReentrantReadWriteLock reentrantReadWriteLock2 = f9130c;
        reentrantReadWriteLock2.readLock().lock();
        try {
            if (d == null) {
                Log.e("SoLoader", "Could not load: " + str + " because no SO source exists");
                throw new UnsatisfiedLinkError("couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock2.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (f9128a) {
                Api18TraceUtils.a("SoLoader.loadLibrary[" + str + "]");
            }
            int iA = 0;
            do {
                try {
                    f9130c.readLock().lock();
                    int i3 = e;
                    int i4 = 0;
                    while (true) {
                        if (iA != 0) {
                            break;
                        }
                        try {
                            g[] gVarArr = d;
                            if (i4 < gVarArr.length) {
                                iA = gVarArr[i4].a(str, i2, threadPolicy);
                                if (iA == 3 && f != null) {
                                    Log.d("SoLoader", "Trying backup SoSource for " + str);
                                    f.m(str);
                                    iA = f.a(str, i2, threadPolicy);
                                    break;
                                }
                                i4++;
                            } else {
                                break;
                            }
                        } finally {
                        }
                    }
                    if (iA == 0) {
                        reentrantReadWriteLock.writeLock().lock();
                        try {
                            b bVar = g;
                            if (bVar != null && bVar.c()) {
                                e++;
                            }
                            z2 = e != i3;
                            reentrantReadWriteLock.writeLock().unlock();
                        } catch (Throwable th) {
                            f9130c.writeLock().unlock();
                            throw th;
                        }
                    } else {
                        z2 = false;
                    }
                } finally {
                    if (iA == 0 || iA == i) {
                    }
                }
            } while (z2);
            if (f9128a) {
                Api18TraceUtils.b();
            }
            if (z) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            if (iA == 0 || iA == 3) {
                String str2 = "couldn't find DSO to load: " + str;
                Log.e("SoLoader", str2);
                throw new UnsatisfiedLinkError(str2);
            }
        } finally {
        }
    }

    @Nullable
    private static Method c() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23) {
            return null;
        }
        try {
            Method declaredMethod = i2 <= 27 ? Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class) : Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException | SecurityException e2) {
            Log.w("SoLoader", "Cannot get nativeLoad method", e2);
            return null;
        }
    }

    public static void d(Context context, int i2) throws IOException {
        e(context, i2, null);
    }

    private static void e(Context context, int i2, @Nullable ym3 ym3Var) throws IOException {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            f(ym3Var);
            g(context, i2, ym3Var);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    private static synchronized void f(@Nullable ym3 ym3Var) {
        if (ym3Var != null) {
            f9129b = ym3Var;
            return;
        }
        Runtime runtime = Runtime.getRuntime();
        Method methodC = c();
        boolean z = methodC != null;
        String strA = z ? Api14Utils.a() : null;
        f9129b = new a(z, strA, l(strA), runtime, methodC);
    }

    private static void g(Context context, int i2, @Nullable ym3 ym3Var) throws IOException {
        int i3;
        f9130c.writeLock().lock();
        try {
            if (d == null) {
                Log.d("SoLoader", "init start");
                k = i2;
                ArrayList arrayList = new ArrayList();
                String str = System.getenv("LD_LIBRARY_PATH");
                if (str == null) {
                    str = "/vendor/lib:/system/lib";
                }
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                    Log.d("SoLoader", "adding system library source: " + strArrSplit[i4]);
                    arrayList.add(new c(new File(strArrSplit[i4]), 2));
                }
                if (context != null) {
                    if ((i2 & 1) != 0) {
                        f = null;
                        Log.d("SoLoader", "adding exo package source: lib-main");
                        arrayList.add(0, new d(context, "lib-main"));
                    } else {
                        int i5 = context.getApplicationInfo().flags;
                        if ((i5 & 1) != 0 && (i5 & 128) == 0) {
                            i3 = 0;
                        } else {
                            g = new b(context, 0);
                            Log.d("SoLoader", "adding application source: " + g.toString());
                            arrayList.add(0, g);
                            i3 = 1;
                        }
                        f = new com.facebook.soloader.a(context, "lib-main", i3);
                        Log.d("SoLoader", "adding backup  source: " + f.toString());
                        arrayList.add(0, f);
                    }
                }
                g[] gVarArr = (g[]) arrayList.toArray(new g[arrayList.size()]);
                int iM = m();
                int length = gVarArr.length;
                while (true) {
                    int i6 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    Log.d("SoLoader", "Preparing SO source: " + gVarArr[i6]);
                    gVarArr[i6].b(iM);
                    length = i6;
                }
                d = gVarArr;
                e++;
                Log.d("SoLoader", "init finish: " + d.length + " SO sources prepared");
            }
        } finally {
            Log.d("SoLoader", "init exiting");
            f9130c.writeLock().unlock();
        }
    }

    public static boolean h(String str) throws IOException {
        return i(str, 0);
    }

    public static boolean i(String str, int i2) throws IOException, UnsatisfiedLinkError {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = f9130c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (d == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        z = !h.contains(str);
                        if (z) {
                            System.loadLibrary(str);
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return z;
                }
                a();
            }
            reentrantReadWriteLock.readLock().unlock();
            String strB = f.b(str);
            return k(System.mapLibraryName(strB != null ? strB : str), str, strB, i2, null);
        } catch (Throwable th) {
            f9130c.readLock().unlock();
            throw th;
        }
    }

    static void j(String str, int i2, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        k(str, null, null, i2, threadPolicy);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9 A[Catch: all -> 0x0112, PHI: r3
      0x00a9: PHI (r3v3 boolean) = (r3v2 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:22:0x003b, B:33:0x004d, B:39:0x0085] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:24:0x003f, B:29:0x0049, B:34:0x004f, B:36:0x006a, B:42:0x0088, B:44:0x008a, B:46:0x0090, B:48:0x0098, B:49:0x009d, B:50:0x009e, B:52:0x00a0, B:53:0x00a5, B:56:0x00a8, B:57:0x00a9, B:59:0x00af, B:64:0x00bc, B:66:0x00c0, B:69:0x0101, B:71:0x0106, B:73:0x010a, B:74:0x010d, B:75:0x010e, B:76:0x010f, B:67:0x00d9, B:37:0x006b, B:38:0x0084, B:25:0x0040, B:28:0x0048, B:32:0x004c), top: B:84:0x003f, inners: #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0 A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x003f, B:29:0x0049, B:34:0x004f, B:36:0x006a, B:42:0x0088, B:44:0x008a, B:46:0x0090, B:48:0x0098, B:49:0x009d, B:50:0x009e, B:52:0x00a0, B:53:0x00a5, B:56:0x00a8, B:57:0x00a9, B:59:0x00af, B:64:0x00bc, B:66:0x00c0, B:69:0x0101, B:71:0x0106, B:73:0x010a, B:74:0x010d, B:75:0x010e, B:76:0x010f, B:67:0x00d9, B:37:0x006b, B:38:0x0084, B:25:0x0040, B:28:0x0048, B:32:0x004c), top: B:84:0x003f, inners: #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0101 A[Catch: all -> 0x0112, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x003f, B:29:0x0049, B:34:0x004f, B:36:0x006a, B:42:0x0088, B:44:0x008a, B:46:0x0090, B:48:0x0098, B:49:0x009d, B:50:0x009e, B:52:0x00a0, B:53:0x00a5, B:56:0x00a8, B:57:0x00a9, B:59:0x00af, B:64:0x00bc, B:66:0x00c0, B:69:0x0101, B:71:0x0106, B:73:0x010a, B:74:0x010d, B:75:0x010e, B:76:0x010f, B:67:0x00d9, B:37:0x006b, B:38:0x0084, B:25:0x0040, B:28:0x0048, B:32:0x004c), top: B:84:0x003f, inners: #1, #3, #4, #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean k(String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable StrictMode.ThreadPolicy threadPolicy) throws IOException {
        boolean z;
        Object obj;
        boolean z2;
        boolean z3 = false;
        if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
            return false;
        }
        synchronized (SoLoader.class) {
            HashSet<String> hashSet = h;
            if (!hashSet.contains(str)) {
                z = false;
            } else {
                if (str3 == null) {
                    return false;
                }
                z = true;
            }
            Map<String, Object> map = i;
            if (map.containsKey(str)) {
                obj = map.get(str);
            } else {
                Object obj2 = new Object();
                map.put(str, obj2);
                obj = obj2;
            }
            synchronized (obj) {
                if (!z) {
                    synchronized (SoLoader.class) {
                        if (hashSet.contains(str)) {
                            if (str3 == null) {
                                return false;
                            }
                            z = true;
                        }
                        if (z) {
                            if (!TextUtils.isEmpty(str2)) {
                                z3 = true;
                            }
                            if (str3 != null) {
                                z2 = f9128a;
                                if (z2) {
                                }
                                Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                f.a(str2);
                                j.add(str2);
                                if (z2) {
                                }
                            }
                            return !z;
                        }
                        try {
                            try {
                                Log.d("SoLoader", "About to load: " + str);
                                b(str, i2, threadPolicy);
                                synchronized (SoLoader.class) {
                                    Log.d("SoLoader", "Loaded: " + str);
                                    hashSet.add(str);
                                }
                                if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
                                    z3 = true;
                                }
                                if (str3 != null && !z3) {
                                    z2 = f9128a;
                                    if (z2) {
                                        Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[" + str2 + "]");
                                    }
                                    try {
                                        Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                        f.a(str2);
                                        j.add(str2);
                                        if (z2) {
                                            Api18TraceUtils.b();
                                        }
                                    } catch (Throwable th) {
                                        if (f9128a) {
                                            Api18TraceUtils.b();
                                        }
                                        throw th;
                                    }
                                }
                                return !z;
                            } catch (UnsatisfiedLinkError e2) {
                                String message = e2.getMessage();
                                if (message == null || !message.contains("unexpected e_machine:")) {
                                    throw e2;
                                }
                                throw new WrongAbiError(e2);
                            }
                        } catch (IOException e3) {
                            throw new RuntimeException(e3);
                        }
                    }
                }
            }
        }
    }

    @Nullable
    public static String l(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(Constants.COLON_SEPARATOR, arrayList);
    }

    private static int m() {
        ReentrantReadWriteLock reentrantReadWriteLock = f9130c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i2 = (k & 2) != 0 ? 1 : 0;
            reentrantReadWriteLock.writeLock().unlock();
            return i2;
        } catch (Throwable th) {
            f9130c.writeLock().unlock();
            throw th;
        }
    }
}
