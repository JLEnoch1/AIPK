package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class ha implements XMPushService.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f19557a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f609a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19558b;

    public ha(Context context) {
        this.f610a = context;
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f610a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    private void a(Context context) {
        this.f19558b = com.xiaomi.push.service.aq.a(context).a(hk.TinyDataUploadSwitch.a(), true);
        int iA = com.xiaomi.push.service.aq.a(context).a(hk.TinyDataUploadFrequency.a(), 7200);
        this.f609a = iA;
        this.f609a = Math.max(60, iA);
    }

    public static void a(boolean z) {
        f19557a = z;
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f610a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f609a);
    }

    private boolean a(he heVar) {
        if (!bg.b(this.f610a) || heVar == null || TextUtils.isEmpty(a(this.f610a.getPackageName())) || !new File(this.f610a.getFilesDir(), "tiny_data.data").exists() || f19557a) {
            return false;
        }
        return !com.xiaomi.push.service.aq.a(this.f610a).a(hk.ScreenOnOrChargingTinyDataUploadSwitch.a(), false) || i.m575a(this.f610a) || i.m578b(this.f610a);
    }

    @Override // com.xiaomi.push.service.XMPushService.l
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo508a() {
        a(this.f610a);
        if (this.f19558b && a()) {
            com.xiaomi.channel.commonutils.logger.b.m148a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            he heVarA = hd.a(this.f610a).a();
            if (a(heVarA)) {
                f19557a = true;
                hb.a(this.f610a, heVarA);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m148a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }
}
