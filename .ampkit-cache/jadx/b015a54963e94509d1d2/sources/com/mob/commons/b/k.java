package com.mob.commons.b;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.mob.commons.b.h;
import com.mob.commons.s;
import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class k extends h {
    public k(Context context) {
        super(context);
    }

    private String a(String str, String str2) {
        Bundle bundleB = b(str, str2);
        if (a(bundleB)) {
            return bundleB.getString(s.a("002*didc"));
        }
        if (bundleB != null) {
            return bundleB.getString(s.a("0075df>f;fifiYdJej0f"));
        }
        return null;
    }

    @Override // com.mob.commons.b.h
    protected h.b b() {
        h.b bVar = new h.b();
        bVar.f13348a = a(s.a("007Tej]fiQghfdeefl"), (String) null);
        return bVar;
    }

    private Bundle b(String str, String str2) {
        Bundle bundleCall = null;
        try {
            Uri uri = Uri.parse(s.a("036cWdk8eifeikllcePdl0eUdgffdi>d8dldidcSfei9di1i7ec+l9didc%feiZdi>iMec"));
            int i = Build.VERSION.SDK_INT;
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f13342a.getContentResolver().acquireUnstableContentProviderClient(uri);
            bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, str2, null);
            if (i >= 24) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            } else {
                contentProviderClientAcquireUnstableContentProviderClient.release();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return bundleCall;
    }

    private boolean a(Bundle bundle) {
        return bundle != null && bundle.getInt(s.a("004c;dkdcFf"), -1) == 0;
    }
}
