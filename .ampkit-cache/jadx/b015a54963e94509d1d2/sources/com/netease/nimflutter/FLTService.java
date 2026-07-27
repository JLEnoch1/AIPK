package com.netease.nimflutter;

import android.content.Context;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.k34;
import defpackage.lq;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FLTService {
    private final Context applicationContext;
    private final HashMap<String, s31<Map<String, ?>, o40<? super NimResult<?>>, Object>> flutterMethodCallRegistry;
    private final NimCore nimCore;

    public FLTService(Context context, NimCore nimCore) {
        pn1.f(context, "applicationContext");
        pn1.f(nimCore, "nimCore");
        this.applicationContext = context;
        this.nimCore = nimCore;
        this.flutterMethodCallRegistry = new HashMap<>();
    }

    public static /* synthetic */ void notifyEvent$default(FLTService fLTService, String str, Map map, MethodChannel.Result result, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyEvent");
        }
        if ((i & 4) != 0) {
            result = null;
        }
        fLTService.notifyEvent(str, map, result);
    }

    public final void dispatchFlutterMethodCall(String str, Map<String, ?> map, SafeResult safeResult) {
        Object objM788constructorimpl;
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        s31<Map<String, ?>, o40<? super NimResult<?>>, Object> s31Var = this.flutterMethodCallRegistry.get(str);
        if (s31Var == null || lq.b(this.nimCore.getLifeCycleScope(), null, null, new FLTService$dispatchFlutterMethodCall$1$1(s31Var, map, safeResult, this, str, null), 3, null) == null) {
            try {
                Result.a aVar = Result.Companion;
                onMethodCalled(str, map, safeResult);
                objM788constructorimpl = Result.m788constructorimpl(k34.f23233a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
            }
            Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
            if (thM791exceptionOrNullimpl != null) {
                ALog.e(getServiceName() + "_K", str + " onException", thM791exceptionOrNullimpl);
                safeResult.success(new NimResult(-1, null, thM791exceptionOrNullimpl.getMessage(), null, 10, null).toMap());
            }
            Result.m787boximpl(objM788constructorimpl);
        }
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final NimCore getNimCore() {
        return this.nimCore;
    }

    public abstract String getServiceName();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void notifyEvent(String str, Map<String, ? extends Object> map, MethodChannel.Result result) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        ALog.i(getServiceName() + "_K", "notifyEvent method = " + str + " arguments = " + map);
        Map mapV = b0.v(map);
        mapV.put("serviceName", getServiceName());
        Iterator<T> it = this.nimCore.getMethodChannel().iterator();
        while (it.hasNext()) {
            ((SafeMethodChannel) it.next()).invokeMethod(str, mapV, result);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <T> void onException(String str, Throwable th, ResultCallback<T> resultCallback) {
        pn1.f(str, "funcName");
        pn1.f(resultCallback, "resultCallback");
        StringBuilder sb = new StringBuilder();
        sb.append(getServiceName());
        sb.append(' ');
        sb.append(str);
        sb.append(" onFailed exception = ");
        sb.append(th != null ? th.getMessage() : null);
        System.out.println((Object) sb.toString());
        String serviceName = getServiceName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" onFailed exception = ");
        sb2.append(th != null ? th.getMessage() : null);
        ALog.d(serviceName, sb2.toString());
        int i = -1;
        Object obj = null;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(" but onException exception = ");
        sb3.append(th != null ? th.getMessage() : null);
        sb3.append('!');
        resultCallback.result(new NimResult<>(i, obj, sb3.toString(), null, 10, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <T> void onFailed(String str, int i, ResultCallback<T> resultCallback) {
        pn1.f(str, "funcName");
        pn1.f(resultCallback, "resultCallback");
        System.out.println((Object) (getServiceName() + ' ' + str + " onFailed code = " + i));
        String serviceName = getServiceName();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" onFailed code = ");
        sb.append(i);
        ALog.d(serviceName, sb.toString());
        resultCallback.result(new NimResult<>(-1, null, str + " but onFailed code = " + i + '!', null, 10, null));
    }

    public void onMethodCalled(String str, Map<String, ?> map, SafeResult safeResult) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        pn1.f(safeResult, "safeResult");
        safeResult.notImplemented();
    }

    public final void registerFlutterMethodCalls(Pair<String, ? extends s31<? super Map<String, ?>, ? super o40<? super NimResult<?>>, ? extends Object>>... pairArr) {
        pn1.f(pairArr, "methods");
        b0.q(this.flutterMethodCallRegistry, pairArr);
    }
}
