package com.baidu.liantian.core;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.liantian.LiantianProvider;
import com.baidu.liantian.LiantianService;
import com.baidu.liantian.ac.Callback;
import com.baidu.liantian.ac.F;
import com.baidu.liantian.g.u;
import com.baidu.liantian.g.w;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3902a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f3903b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f3904c = false;

    static /* synthetic */ Pair a(Context context, int i, String str, Class[] clsArr, Object[] objArr) {
        return a(context, i, 0, str, (Class<?>[]) clsArr, objArr);
    }

    private static String b(Context context, String str, int i, String str2) {
        if (i != 0) {
            if (TextUtils.isEmpty(str2)) {
                a(1, "ice", (Callback) null, (Class<?>[]) new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
            } else {
                a(1, "ice", (Callback) null, (Class<?>[]) new Class[]{String.class, Integer.TYPE, String.class}, str, Integer.valueOf(i), str2);
            }
        }
        return c(context);
    }

    private static String c(Context context) {
        com.baidu.liantian.g gVar;
        String strA;
        try {
            gVar = new com.baidu.liantian.g(context);
            strA = gVar.a();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        if (!TextUtils.isEmpty(strA)) {
            f3902a = strA;
            return strA;
        }
        String string = gVar.f3942a.getString("xytk_m", "");
        if (!TextUtils.isEmpty(string)) {
            f3902a = string;
            return string;
        }
        String strB = com.baidu.liantian.g.h.b(context);
        if (!TextUtils.isEmpty(strB)) {
            String[] strArrSplit = strB.split("\\|");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                byte[] bArrRe = F.getInstance().re(strArrSplit[1].getBytes(), strArrSplit[0].getBytes());
                if (bArrRe != null) {
                    String str = strArrSplit[0] + com.baidu.liantian.g.e.a(bArrRe);
                    gVar.f3943b.putString("xytk_m", str);
                    gVar.f3943b.commit();
                    f3902a = str;
                    return str;
                }
            }
            f3902a = "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
        f3902a = "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
    }

    public static synchronized void a(final Context context, final int i, final String str, final String str2, final int... iArr) {
        try {
            if (f3904c) {
                return;
            }
            f3904c = true;
            c.f3892b = context;
            new Thread(new Runnable() { // from class: com.baidu.liantian.core.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.baidu.liantian.g.e.j(context);
                    try {
                        if (!com.baidu.liantian.g.e.a(context, true)) {
                            com.baidu.liantian.b.a();
                            return;
                        }
                        int iA = com.baidu.liantian.g.e.a(context);
                        if (iA != 1) {
                            if (iA == 2) {
                                com.baidu.liantian.b.a();
                                Intent intent = new Intent("com.baidu.action.Liantian.VIEW");
                                intent.setClass(context, LiantianService.class);
                                intent.setPackage(context.getPackageName());
                                intent.addCategory("com.baidu.category.liantian");
                                intent.addCategory("android.intent.category.DEFAULT");
                                Bundle bundle = new Bundle();
                                bundle.putStringArray("appkey", new String[]{str, str2});
                                bundle.putIntArray("key", iArr);
                                bundle.putInt("delay", i);
                                intent.putExtra("bundle", bundle);
                                context.startService(intent);
                            }
                            com.baidu.liantian.b.a();
                            return;
                        }
                        d.a(context);
                        c cVarA = c.a(context);
                        com.baidu.liantian.g.h.a(context);
                        com.baidu.liantian.g.h.b(context);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                            String str3 = str;
                            String str4 = str2;
                            try {
                                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && (!com.baidu.liantian.g.e.e.equals(str3) || !com.baidu.liantian.g.e.f.equals(str4))) {
                                    com.baidu.liantian.e eVar = cVarA.f3894a;
                                    eVar.f3936c.putString("svi", str3 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str4);
                                    eVar.f3936c.commit();
                                }
                            } catch (Throwable unused) {
                                com.baidu.liantian.g.e.a();
                            }
                        }
                        d.b(context);
                        try {
                            if (i > 0) {
                                Thread.sleep(r2 * 1000);
                            }
                        } catch (Throwable unused2) {
                            com.baidu.liantian.g.e.a();
                        }
                        new com.baidu.liantian.e(context).a(iArr);
                        c.a(1);
                        cVarA.b();
                    } catch (Throwable unused3) {
                        com.baidu.liantian.g.e.a();
                    }
                }
            }).start();
            return;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    private static Pair<Integer, Object> b(Context context, int i, String str, Class<?>[] clsArr, Object... objArr) {
        return a(context, i, 1, str, clsArr, objArr);
    }

    static /* synthetic */ void b(Context context) {
        try {
            if (TextUtils.isEmpty(u.a(context).c())) {
                u.a(context).a(u.a(context).b());
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    public static Pair<Integer, Object> a(int i, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            Context context = c.f3892b;
            if (context == null) {
                return new Pair<>(4, null);
            }
            if (!com.baidu.liantian.g.e.a(context, false)) {
                com.baidu.liantian.b.a();
                return new Pair<>(11, null);
            }
            String strB = com.baidu.liantian.g.e.b(c.f3892b);
            if (TextUtils.isEmpty(strB)) {
                if (com.baidu.liantian.g.e.b(c.f3892b.getPackageName())) {
                    return new Pair<>(5, null);
                }
                com.baidu.liantian.b.a();
                return c.a(context).a(i, str, clsArr, objArr);
            }
            if (com.baidu.liantian.g.e.b(strB)) {
                com.baidu.liantian.b.a();
                return b(c.f3892b, i, str, clsArr, objArr);
            }
            com.baidu.liantian.b.a();
            return c.a(context).a(i, str, clsArr, objArr);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return new Pair<>(3, null);
        }
    }

    private static Pair<Integer, Object> a(String str, Class<?>[] clsArr, Object... objArr) {
        f fVarA;
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(1, null);
        }
        try {
            fVarA = f.a();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        if (fVarA == null) {
            return new Pair<>(3, null);
        }
        ApkInfo apkInfoD = fVarA.d("com.baidu.liantian.x0");
        if (apkInfoD != null) {
            Class<?> clsA = ((e) apkInfoD.classLoader).a("com.baidu.liantian.engine.EngineImpl");
            return new Pair<>(0, com.baidu.liantian.g.e.a(clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, c.f3892b), str, clsArr, objArr));
        }
        return new Pair<>(3, null);
    }

    public static boolean a(final int i, final String str, final Callback callback, final Class<?>[] clsArr, final Object... objArr) {
        try {
            w.a().a(new Runnable() { // from class: com.baidu.liantian.core.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Context context = c.f3892b;
                        if (context == null) {
                            for (int i2 = 0; i2 < 20; i2++) {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException unused) {
                                    com.baidu.liantian.g.e.a();
                                }
                                context = c.f3892b;
                                if (context != null) {
                                    break;
                                }
                            }
                            if (context == null) {
                                com.baidu.liantian.b.a();
                                Callback callback2 = callback;
                                if (callback2 != null) {
                                    callback2.onError(4);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable unused2) {
                        com.baidu.liantian.g.e.a();
                    }
                    if (!com.baidu.liantian.g.e.a(c.f3892b, false)) {
                        com.baidu.liantian.b.a();
                        Callback callback3 = callback;
                        if (callback3 != null) {
                            callback3.onError(11);
                            return;
                        }
                        return;
                    }
                    String strB = com.baidu.liantian.g.e.b(c.f3892b);
                    if (!TextUtils.isEmpty(strB)) {
                        if (com.baidu.liantian.g.e.b(strB)) {
                            com.baidu.liantian.b.a();
                            d.a(c.f3892b, i, str, callback, clsArr, objArr);
                            return;
                        }
                        com.baidu.liantian.b.a();
                        c cVarA = c.a();
                        if (cVarA == null) {
                            for (int i3 = 0; i3 < 20; i3++) {
                                try {
                                    Thread.sleep(50L);
                                } catch (InterruptedException unused3) {
                                    com.baidu.liantian.g.e.a();
                                }
                                cVarA = c.a();
                                if (cVarA != null) {
                                    break;
                                }
                            }
                            if (cVarA == null) {
                                Callback callback4 = callback;
                                if (callback4 != null) {
                                    callback4.onError(11);
                                    return;
                                }
                                return;
                            }
                        }
                        cVarA.a(i, str, callback, clsArr, objArr);
                        return;
                    }
                    if (com.baidu.liantian.g.e.b(c.f3892b.getPackageName())) {
                        Callback callback5 = callback;
                        if (callback5 != null) {
                            callback5.onError(5);
                            return;
                        }
                        return;
                    }
                    com.baidu.liantian.b.a();
                    c cVarA2 = c.a();
                    if (cVarA2 == null) {
                        for (int i4 = 0; i4 < 20; i4++) {
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException unused4) {
                                com.baidu.liantian.g.e.a();
                            }
                            cVarA2 = c.a();
                            if (cVarA2 != null) {
                                break;
                            }
                        }
                        if (cVarA2 == null) {
                            Callback callback6 = callback;
                            if (callback6 != null) {
                                callback6.onError(11);
                                return;
                            }
                            return;
                        }
                    }
                    cVarA2.a(i, str, callback, clsArr, objArr);
                    return;
                    com.baidu.liantian.g.e.a();
                }
            });
            return true;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return false;
        }
    }

    public static String a(Context context, String str, int i, String str2) {
        try {
            if (!TextUtils.isEmpty(f3902a)) {
                if (i != 0) {
                    if (TextUtils.isEmpty(str2)) {
                        a(1, "ice", (Callback) null, (Class<?>[]) new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
                    } else {
                        a(1, "ice", (Callback) null, (Class<?>[]) new Class[]{String.class, Integer.TYPE, String.class}, str, Integer.valueOf(i), str2);
                    }
                }
                return f3902a;
            }
            if (!com.baidu.liantian.g.e.a(context, false)) {
                com.baidu.liantian.b.a();
                return "";
            }
            String strB = com.baidu.liantian.g.e.b(context);
            if (TextUtils.isEmpty(strB)) {
                if (com.baidu.liantian.g.e.b(context.getPackageName())) {
                    return "";
                }
                com.baidu.liantian.b.a();
                return b(context, str, i, str2);
            }
            if (com.baidu.liantian.g.e.b(strB)) {
                com.baidu.liantian.b.a();
                Pair<Integer, Object> pairB = b(context, 0, "gzfi", null, str, Integer.valueOf(i), str2);
                return (pairB == null || ((Integer) pairB.first).intValue() != 0) ? "" : (String) pairB.second;
            }
            com.baidu.liantian.b.a();
            return b(context, str, i, str2);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        return "";
    }

    public static String a(Context context) {
        try {
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        if (!TextUtils.isEmpty(f3902a)) {
            return f3902a;
        }
        if (!com.baidu.liantian.g.e.a(context, false)) {
            com.baidu.liantian.b.a();
            return "";
        }
        String strB = com.baidu.liantian.g.e.b(context);
        if (TextUtils.isEmpty(strB)) {
            if (com.baidu.liantian.g.e.b(context.getPackageName())) {
                return "";
            }
            com.baidu.liantian.b.a();
            return c(context);
        }
        if (com.baidu.liantian.g.e.b(strB)) {
            com.baidu.liantian.b.a();
            Pair<Integer, Object> pairB = b(context, 0, "gz", null, new Object[0]);
            if (pairB != null) {
                return ((Integer) pairB.first).intValue() == 0 ? (String) pairB.second : "";
            }
            f3902a = "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
        com.baidu.liantian.b.a();
        return c(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle a(Context context, String str, Bundle bundle) {
        Pair<Integer, Object> pairA;
        Integer num;
        String str2;
        final Bundle bundle2 = new Bundle();
        try {
            com.baidu.liantian.b.a();
            Class[] clsArr = null;
            String str3 = null;
            if (!"gzfi".equals(str)) {
                if (!"invokeMethod".equals(str)) {
                    if ("gz".equals(str)) {
                        String strC = c(context);
                        if (TextUtils.isEmpty(strC)) {
                            bundle2.putInt("status", 8);
                        } else {
                            CallArgs callArgs = new CallArgs();
                            callArgs.f = strC;
                            bundle2.putParcelable("result", callArgs);
                            bundle2.putInt("status", 0);
                        }
                        return bundle2;
                    }
                    bundle2.putInt("status", 2);
                    return bundle2;
                }
                if (bundle != null) {
                    final CallArgs callArgs2 = new CallArgs();
                    try {
                        bundle.setClassLoader(LiantianProvider.class.getClassLoader());
                        CallArgs callArgs3 = (CallArgs) bundle.getParcelable("args");
                        int i = callArgs3.f3885a;
                        int i2 = callArgs3.f3886b;
                        final String str4 = callArgs3.f3887c;
                        Object[] objArr = callArgs3.d;
                        if (objArr != null) {
                            clsArr = new Class[objArr.length];
                            for (int i3 = 0; i3 < objArr.length; i3++) {
                                String str5 = (String) objArr[i3];
                                if (!TextUtils.isEmpty(str5) && str5.contains("@@")) {
                                    Class<?> clsA = com.baidu.liantian.g.e.a(str5);
                                    if (clsA != null) {
                                        com.baidu.liantian.b.a();
                                        clsArr[i3] = clsA;
                                    }
                                } else {
                                    clsArr[i3] = Class.forName((String) objArr[i3]);
                                }
                            }
                        }
                        Object[] objArr2 = callArgs3.e;
                        if (i2 == 1) {
                            if (i == 1 && "xgz".equals(str4)) {
                                pairA = a(str4, (Class<?>[]) clsArr, objArr2);
                            } else {
                                pairA = a(i, str4, (Class<?>[]) clsArr, objArr2);
                            }
                            bundle2.putInt("status", ((Integer) pairA.first).intValue());
                            if (((Integer) pairA.first).intValue() == 0) {
                                callArgs2.f = pairA.second;
                            }
                        } else if (i2 == 0) {
                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                            a(i, str4, new Callback() { // from class: com.baidu.liantian.core.d.3
                                @Override // com.baidu.liantian.ac.Callback
                                public final Object onEnd(Object... objArr3) {
                                    try {
                                        try {
                                            bundle2.putInt("status", 0);
                                            callArgs2.f = objArr3[0];
                                        } catch (Throwable th) {
                                            countDownLatch.countDown();
                                            throw th;
                                        }
                                    } catch (Throwable unused) {
                                        com.baidu.liantian.g.e.a();
                                    }
                                    countDownLatch.countDown();
                                    return null;
                                }

                                @Override // com.baidu.liantian.ac.Callback
                                public final Object onError(Object... objArr3) {
                                    try {
                                        try {
                                            bundle2.putInt("status", ((Integer) objArr3[0]).intValue());
                                            String.valueOf(objArr3[0]);
                                            com.baidu.liantian.b.a();
                                        } catch (Throwable th) {
                                            countDownLatch.countDown();
                                            throw th;
                                        }
                                    } catch (Throwable unused) {
                                        com.baidu.liantian.g.e.a();
                                    }
                                    countDownLatch.countDown();
                                    return null;
                                }
                            }, (Class<?>[]) clsArr, objArr2);
                            try {
                                countDownLatch.await(180000L, TimeUnit.MILLISECONDS);
                            } catch (Throwable unused) {
                                bundle2.putInt("status", 3);
                                com.baidu.liantian.g.e.a();
                            }
                        }
                        bundle2.getInt("status");
                        com.baidu.liantian.b.a();
                        bundle2.putParcelable("result", callArgs2);
                        return bundle2;
                    } catch (Throwable unused2) {
                        com.baidu.liantian.g.e.a();
                        bundle2.putParcelable("result", callArgs2);
                        bundle2.putInt("status", 7);
                        return bundle2;
                    }
                }
            } else if (bundle != null) {
                CallArgs callArgs4 = new CallArgs();
                try {
                    bundle.setClassLoader(LiantianProvider.class.getClassLoader());
                    CallArgs callArgs5 = (CallArgs) bundle.getParcelable("args");
                    if (callArgs5 != null) {
                        Object[] objArr3 = callArgs5.e;
                        if (objArr3.length == 2) {
                            String str6 = (String) objArr3[0];
                            num = (Integer) objArr3[1];
                            com.baidu.liantian.b.a();
                            str3 = str6;
                            str2 = null;
                        } else if (objArr3.length == 3) {
                            str3 = (String) objArr3[0];
                            Integer num2 = (Integer) objArr3[1];
                            str2 = (String) objArr3[2];
                            num = num2;
                        } else {
                            num = null;
                            str2 = null;
                        }
                    }
                    String strB = b(context, str3, num == null ? 0 : num.intValue(), str2);
                    if (TextUtils.isEmpty(strB)) {
                        bundle2.putInt("status", 8);
                    } else {
                        callArgs4.f = strB;
                        bundle2.putParcelable("result", callArgs4);
                        bundle2.putInt("status", 0);
                    }
                    return bundle2;
                } catch (Throwable unused3) {
                    com.baidu.liantian.g.e.a();
                    bundle2.putInt("status", 7);
                    return bundle2;
                }
            }
        } catch (Throwable unused4) {
            com.baidu.liantian.g.e.a();
        }
        bundle2.putInt("status", 10);
        return bundle2;
    }

    private static Pair<Integer, Object> a(Context context, int i, int i2, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            if (TextUtils.isEmpty(str)) {
                return Pair.create(1, null);
            }
            String str2 = ("gzfi".equals(str) || "gz".equals(str)) ? str : "invokeMethod";
            CallArgs callArgs = new CallArgs();
            callArgs.f3885a = i;
            callArgs.f3887c = str;
            callArgs.f3886b = i2;
            if (clsArr != null) {
                Object[] objArr2 = new Object[clsArr.length];
                for (int i3 = 0; i3 < clsArr.length; i3++) {
                    if (clsArr[i3].isPrimitive()) {
                        String strA = com.baidu.liantian.g.e.a(clsArr[i3]);
                        if (!TextUtils.isEmpty(strA)) {
                            objArr2[i3] = strA + "@@";
                        }
                    } else {
                        objArr2[i3] = clsArr[i3].getCanonicalName();
                    }
                }
                callArgs.d = objArr2;
            }
            callArgs.e = objArr;
            Bundle bundle = new Bundle();
            bundle.putParcelable("args", callArgs);
            Bundle bundleCall = context.getContentResolver().call(Uri.parse("content://" + context.getPackageName() + ".liantian.ac.provider"), str2, (String) null, bundle);
            if (bundleCall == null) {
                return Pair.create(3, null);
            }
            bundleCall.setClassLoader(CallArgs.class.getClassLoader());
            int i4 = bundleCall.getInt("status");
            CallArgs callArgs2 = i4 == 0 ? (CallArgs) bundleCall.getParcelable("result") : null;
            return Pair.create(Integer.valueOf(i4), callArgs2 == null ? null : callArgs2.f);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return Pair.create(3, null);
        }
    }

    public static void a(Context context, boolean z) {
        try {
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            eVar.d.putBoolean("s_a_pl", z);
            eVar.d.commit();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    static /* synthetic */ void a(final Context context, final int i, final String str, final Callback callback, final Class[] clsArr, final Object[] objArr) {
        try {
            if (!TextUtils.isEmpty(str)) {
                new Thread() { // from class: com.baidu.liantian.core.d.4
                    @Override // java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        super.run();
                        Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onBegin(new Object[0]);
                        }
                        Pair pairA = d.a(context, i, str, clsArr, objArr);
                        if (callback != null) {
                            if (((Integer) pairA.first).intValue() != 0) {
                                callback.onError(pairA.first);
                            } else {
                                callback.onEnd(pairA.second);
                            }
                        }
                    }
                }.start();
            } else if (callback != null) {
                callback.onError(1);
            }
        } catch (Throwable unused) {
            if (callback != null) {
                try {
                    callback.onError(3);
                } catch (Throwable unused2) {
                }
            }
            com.baidu.liantian.g.e.a();
        }
    }
}
