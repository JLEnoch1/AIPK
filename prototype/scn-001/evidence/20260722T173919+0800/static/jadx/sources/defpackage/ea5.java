package defpackage;

import android.content.Context;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.jy.j;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ea5 implements ni5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f20428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final j f20429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final String f20430c;

    public ea5(Context context, j jVar, String str) {
        this.f20428a = context;
        this.f20429b = jVar;
        this.f20430c = str;
    }

    public boolean a() {
        if (this.f20428a == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                vl.cw("AbsDevicePlan", "check is valid failed!", th);
            }
        }
        return xt().resolveActivity(this.f20428a.getPackageManager()) != null;
    }
}
