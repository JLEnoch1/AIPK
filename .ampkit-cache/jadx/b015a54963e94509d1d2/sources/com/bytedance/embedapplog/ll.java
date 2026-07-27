package com.bytedance.embedapplog;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embedapplog.nu;
import com.bytedance.embedapplog.oq;
import com.bytedance.embedapplog.tk;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: loaded from: classes2.dex */
final class ll implements tk {
    private static final wf<Boolean> xt = new wf<Boolean>() { // from class: com.bytedance.embedapplog.ll.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bytedance.embedapplog.wf
        /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
        public Boolean j(Object... objArr) {
            return Boolean.valueOf(qo.j((Context) objArr[0]));
        }
    };
    private String j;

    static class j extends tk.j {
        long j = 0;

        j() {
        }
    }

    ll() {
    }

    static boolean cw(Context context) {
        if (context == null) {
            return false;
        }
        return xt.xt(context).booleanValue();
    }

    @Nullable
    private Pair<String, Boolean> m(Context context) {
        if (TextUtils.isEmpty(this.j)) {
            return null;
        }
        return (Pair) new oq(context, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(this.j), new oq.xt<nu, Pair<String, Boolean>>() { // from class: com.bytedance.embedapplog.ll.2
            @Override // com.bytedance.embedapplog.oq.xt
            /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
            public nu j(IBinder iBinder) {
                return nu.j.j(iBinder);
            }

            @Override // com.bytedance.embedapplog.oq.xt
            public Pair<String, Boolean> j(nu nuVar) {
                if (nuVar == null) {
                    return null;
                }
                return new Pair<>(nuVar.j(), Boolean.valueOf(nuVar.xt()));
            }
        }).j();
    }

    private boolean up(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.j = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.j = "com.huawei.hwid.tv";
            } else {
                this.j = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.embedapplog.tk
    public boolean j(Context context) {
        return up(context);
    }

    @Override // com.bytedance.embedapplog.tk
    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public j xt(Context context) {
        j jVar = new j();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
                String string2 = Settings.Global.getString(context.getContentResolver(), "pps_track_limit");
                if (!TextUtils.isEmpty(string)) {
                    jVar.xt = string;
                    jVar.cw = Boolean.parseBoolean(string2);
                    jVar.j = 202003021704L;
                    return jVar;
                }
            } catch (Throwable th) {
                uc.j(th);
            }
        }
        Pair<String, Boolean> pairM = m(context);
        if (pairM != null) {
            jVar.xt = (String) pairM.first;
            jVar.cw = ((Boolean) pairM.second).booleanValue();
            jVar.j = j(context, this.j);
        }
        return jVar;
    }

    private static int j(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            uc.j(e);
            return 0;
        }
    }
}
