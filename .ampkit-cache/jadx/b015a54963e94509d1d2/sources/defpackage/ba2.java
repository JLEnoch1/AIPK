package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
class ba2 implements pj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q50 f2052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, j04> f2053c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f2054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, String> f2055b = null;

        a(Context context) {
            this.f2054a = context;
        }

        private Map<String, String> a(Context context) {
            Bundle bundleD = d(context);
            if (bundleD == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.emptyMap();
            }
            HashMap map = new HashMap();
            for (String str : bundleD.keySet()) {
                Object obj = bundleD.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        private Map<String, String> c() {
            if (this.f2055b == null) {
                this.f2055b = a(this.f2054a);
            }
            return this.f2055b;
        }

        private static Bundle d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        @Nullable
        oj b(String str) {
            String str2 = c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (oj) Class.forName(str2).asSubclass(oj.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e);
                return null;
            } catch (IllegalAccessException e2) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e2);
                return null;
            } catch (InstantiationException e3) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e5);
                return null;
            }
        }
    }

    @Inject
    ba2(Context context, q50 q50Var) {
        this(new a(context), q50Var);
    }

    @Override // defpackage.pj
    @Nullable
    public synchronized j04 get(String str) {
        if (this.f2053c.containsKey(str)) {
            return this.f2053c.get(str);
        }
        oj ojVarB = this.f2051a.b(str);
        if (ojVarB == null) {
            return null;
        }
        j04 j04VarCreate = ojVarB.create(this.f2052b.a(str));
        this.f2053c.put(str, j04VarCreate);
        return j04VarCreate;
    }

    ba2(a aVar, q50 q50Var) {
        this.f2053c = new HashMap();
        this.f2051a = aVar;
        this.f2052b = q50Var;
    }
}
