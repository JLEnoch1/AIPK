package ms.bz.bd.c.Pgl;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24396a;

    public z0(Context context) {
        this.f24396a = context;
    }

    public final String a() {
        Uri uri = Uri.parse((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "67b91f", new byte[]{36, 58, 31, 89, 11, 127, Framer.ENTER_FRAME_PREFIX, 76, 124, 38, 36, 59, Framer.STDIN_REQUEST_FRAME_PREFIX, 67, 27, 115, 60, 23, 125, 96, 35, 48, 31, 89, 7, 101, 44, 89, 58, 109, 34, 59, 5, 68, 26, 104}));
        try {
            int i = Build.VERSION.SDK_INT;
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f24396a.getContentResolver().acquireContentProviderClient(uri);
                Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "917490", new byte[]{47, 54, 80, 111, 39, ei.l, 30}), null, null);
                if (i >= 24) {
                    contentProviderClientAcquireContentProviderClient.close();
                } else {
                    contentProviderClientAcquireContentProviderClient.release();
                }
                if (bundleCall.getInt((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "639cf5", new byte[]{36, 62, 78, 18}), -1) == 0) {
                    return bundleCall.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3a5c36", new byte[]{43, 103}));
                }
                bundleCall.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "61451e", new byte[]{42, 54, 84, 82, ei.m, 117, 48}));
                return null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }
}
