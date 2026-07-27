package com.huawei.hms.availableupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.provider.UpdateProvider;
import com.huawei.hms.utils.FileUtil;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.updatesdk.UpdateSdkAPI;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.sina.weibo.sdk.common.Version;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class h0 extends p implements g {
    public f j;
    public h k;
    public int l = 0;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f12184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f12185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h f12186c;

        public a(g gVar, int i, h hVar) {
            this.f12184a = gVar;
            this.f12185b = i;
            this.f12186c = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12184a.a(this.f12185b, this.f12186c);
        }
    }

    public class b implements CheckUpdateCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f12187a;

        public b(g gVar) {
            this.f12187a = gVar;
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketInstallInfo(Intent intent) {
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onMarketStoreError(int i) {
            HMSLog.e("UpdateWizard", "onMarketStoreError responseCode: " + i);
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateInfo(Intent intent) {
            if (intent != null) {
                h0.this.a(intent, this.f12187a);
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack
        public void onUpdateStoreError(int i) {
            HMSLog.e("UpdateWizard", "onUpdateStoreError responseCode: " + i);
        }
    }

    @Override // com.huawei.hms.availableupdate.p
    public void b(q qVar) {
        HMSLog.i("UpdateWizard", "Enter onDoWork.");
        if (qVar instanceof a0) {
            qVar.b();
            a(s.class);
            a(this);
            return;
        }
        if (qVar instanceof x) {
            qVar.b();
            g();
            return;
        }
        if (qVar instanceof w) {
            a(y.class);
            f();
            return;
        }
        if (qVar instanceof v) {
            a(y.class);
            f();
        } else if (qVar instanceof d0) {
            e();
        } else if (qVar instanceof e0) {
            e();
        } else if (qVar instanceof f0) {
            e();
        }
    }

    public final void c() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.a();
            this.j = null;
        }
    }

    public final void d() {
        Activity activityB = b();
        String netType = activityB != null ? SystemUtils.getNetType(activityB.getBaseContext()) : "";
        HMSLog.i("UpdateWizard", "current network is " + netType);
        if (!"WIFI".equals(netType)) {
            a(v.class);
            HMSLog.i("UpdateWizard", "current network is not wifi");
        } else {
            a(y.class);
            f();
            HMSLog.i("UpdateWizard", "current network is wifi");
        }
    }

    public final void e() {
        if (a(false)) {
            a(8, this.f);
        } else {
            c(8, this.f);
        }
    }

    public final void f() {
        Activity activityB = b();
        if (activityB == null || activityB.isFinishing()) {
            a(e0.class);
        } else if (a(activityB)) {
            c();
            d dVar = new d(new e(activityB));
            this.j = dVar;
            dVar.a(this, this.k);
        }
    }

    public void g() {
        c(13, this.f);
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 2006;
    }

    @Override // com.huawei.hms.availableupdate.p, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        super.onBridgeActivityCreate(activity);
        if (this.f12199c == null) {
            return;
        }
        this.f = 6;
        if (a(activity)) {
            if (this.f12199c.isNeedConfirm() && !TextUtils.isEmpty(this.h)) {
                a(a0.class);
            } else {
                a(s.class);
                a(this);
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.p, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        c();
        super.onBridgeActivityDestroy();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i, int i2, Intent intent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.e && (iBridgeActivityDelegate = this.f12198b) != null) {
            return iBridgeActivityDelegate.onBridgeActivityResult(i, i2, intent);
        }
        if (this.f != 6 || i != getRequestCode()) {
            return false;
        }
        if (a(this.g, this.i)) {
            c(0, this.f);
            return true;
        }
        e();
        return true;
    }

    @Override // com.huawei.hms.availableupdate.p, com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate iBridgeActivityDelegate;
        if (this.e && (iBridgeActivityDelegate = this.f12198b) != null) {
            iBridgeActivityDelegate.onKeyUp(i, keyEvent);
            return;
        }
        if (4 == i) {
            HMSLog.i("UpdateWizard", "In onKeyUp, Call finish.");
            Activity activityB = b();
            if (activityB == null || activityB.isFinishing()) {
                return;
            }
            activityB.setResult(0, null);
            activityB.finish();
        }
    }

    public static Uri a(Context context, File file) {
        PackageManagerHelper packageManagerHelper = new PackageManagerHelper(context);
        String packageName = context.getPackageName();
        String str = packageName + UpdateProvider.AUTHORITIES_SUFFIX;
        return Build.VERSION.SDK_INT > 23 && (context.getApplicationInfo().targetSdkVersion > 23 || packageManagerHelper.hasProvider(packageName, str)) ? UpdateProvider.getUriForFile(context, str, file) : Uri.fromFile(file);
    }

    public static void a(g gVar, int i, h hVar) {
        if (gVar != null) {
            new Handler(Looper.getMainLooper()).post(new a(gVar, i, hVar));
        }
    }

    public final boolean a(Activity activity) {
        if (HMSPackageManager.getInstance(activity).isApkUpdateNecessary(this.f12199c.c())) {
            return true;
        }
        a();
        SystemManager.getInstance().notifyUpdateResult(0);
        return false;
    }

    @Override // com.huawei.hms.availableupdate.g
    public void a(int i, h hVar) {
        HMSLog.i("UpdateWizard", "Enter onCheckUpdate, status: " + i.a(i));
        if (i != 1000) {
            switch (i) {
                case 1201:
                case 1202:
                case 1203:
                    a(d0.class);
                    break;
                default:
                    a(d0.class);
                    break;
            }
        }
        this.k = hVar;
        d();
    }

    @Override // com.huawei.hms.availableupdate.g
    public void a(int i, int i2, int i3, File file) {
        HMSLog.i("UpdateWizard", "Enter onDownloadPackage, status: " + i.a(i) + ", reveived: " + i2 + ", total: " + i3);
        if (i == 2000) {
            a();
            if (file == null) {
                e();
                return;
            } else if (FileUtil.verifyHash(this.k.e, file)) {
                a(file);
                return;
            } else {
                HMSLog.i("UpdateWizard", "Hash value mismatch for download file");
            }
        }
        if (i == 2100) {
            q qVar = this.d;
            if (qVar == null || !(qVar instanceof y)) {
                return;
            }
            int i4 = (i2 < 0 || i3 <= 0) ? 0 : (int) ((((long) i2) * 100) / ((long) i3));
            this.l = i4;
            ((y) qVar).b(i4);
            return;
        }
        if (i != 2101) {
            switch (i) {
                case 2201:
                    a(e0.class);
                    break;
                case Version.WBSDK_VERSION /* 2202 */:
                    a(w.class);
                    break;
                case 2203:
                case 2204:
                    a(f0.class);
                    break;
            }
        }
    }

    public final void a(File file) {
        Activity activityB = b();
        if (activityB == null || activityB.isFinishing()) {
            return;
        }
        Uri uriA = a(activityB, file);
        if (uriA == null) {
            HMSLog.e("UpdateWizard", "In startInstaller, Failed to creates a Uri from a file.");
            e();
            return;
        }
        if (a(activityB)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriA, "application/vnd.android.package-archive");
            intent.setFlags(3);
            intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
            try {
                activityB.startActivityForResult(intent, getRequestCode());
            } catch (ActivityNotFoundException e) {
                HMSLog.e("UpdateWizard", "In startInstaller, Failed to start package installer." + e.getMessage());
                e();
            }
        }
    }

    @Override // com.huawei.hms.availableupdate.p
    public void a(q qVar) {
        HMSLog.i("UpdateWizard", "Enter onCancel.");
        if (qVar instanceof a0) {
            g();
            return;
        }
        if (qVar instanceof s) {
            c();
            g();
            return;
        }
        if (qVar instanceof y) {
            c();
            a(x.class);
            return;
        }
        if (qVar instanceof x) {
            a(y.class);
            f();
        } else if (qVar instanceof w) {
            g();
        } else if (qVar instanceof v) {
            g();
        } else {
            e();
        }
    }

    @Override // com.huawei.hms.availableupdate.p
    public void a(Class<? extends q> cls) {
        if (a(b())) {
            a();
            try {
                q qVarNewInstance = cls.newInstance();
                if (!TextUtils.isEmpty(this.h) && (qVarNewInstance instanceof a0)) {
                    String string = ResourceLoaderUtil.getString("hms_update_title");
                    this.h = string;
                    ((a0) qVarNewInstance).a(string);
                }
                int i = this.l;
                if (i > 0 && (qVarNewInstance instanceof y)) {
                    ((y) qVarNewInstance).a(i);
                }
                qVarNewInstance.a(this);
                this.d = qVarNewInstance;
            } catch (IllegalAccessException | IllegalStateException | InstantiationException e) {
                HMSLog.e("UpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
            }
        }
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        Activity activityB = b();
        if (activityB != null && !activityB.isFinishing()) {
            if (a(activityB)) {
                UpdateSdkAPI.checkTargetAppUpdate(activityB, this.f12199c.b(), new b(gVar));
                return;
            }
            return;
        }
        a(gVar, 1201, (h) null);
    }

    public final void a(Intent intent, g gVar) {
        try {
            int intExtra = intent.getIntExtra("status", -99);
            HMSLog.i("UpdateWizard", "CheckUpdateCallBack status is " + intExtra);
            String stringExtra = intent.getStringExtra(UpdateKey.FAIL_REASON);
            if (!TextUtils.isEmpty(stringExtra)) {
                HMSLog.e("UpdateWizard", "checkTargetAppUpdate reason is " + stringExtra);
            }
            if (intExtra != 7) {
                if (intExtra == 3) {
                    a(gVar, 1202, (h) null);
                    return;
                } else {
                    a(gVar, 1201, (h) null);
                    return;
                }
            }
            Serializable serializableExtra = intent.getSerializableExtra(UpdateKey.INFO);
            if (serializableExtra instanceof ApkUpgradeInfo) {
                ApkUpgradeInfo apkUpgradeInfo = (ApkUpgradeInfo) serializableExtra;
                String package_ = apkUpgradeInfo.getPackage_();
                int versionCode_ = apkUpgradeInfo.getVersionCode_();
                String downurl_ = apkUpgradeInfo.getDownurl_();
                int size_ = apkUpgradeInfo.getSize_();
                String sha256_ = apkUpgradeInfo.getSha256_();
                if (!TextUtils.isEmpty(package_) && package_.equals(this.f12199c.b())) {
                    if (versionCode_ < this.f12199c.c()) {
                        HMSLog.e("UpdateWizard", "CheckUpdateCallBack versionCode is " + versionCode_ + "bean.getClientVersionCode() is " + this.f12199c.c());
                        a(gVar, 1203, (h) null);
                        return;
                    }
                    if (!TextUtils.isEmpty(downurl_) && !TextUtils.isEmpty(sha256_)) {
                        a(gVar, 1000, new h(package_, versionCode_, downurl_, size_, sha256_));
                        return;
                    } else {
                        a(gVar, 1201, (h) null);
                        return;
                    }
                }
                a(gVar, 1201, (h) null);
            }
        } catch (Exception e) {
            HMSLog.e("UpdateWizard", "intent has some error" + e.getMessage());
            a(gVar, 1201, (h) null);
        }
    }
}
