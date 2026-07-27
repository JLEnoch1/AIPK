package defpackage;

import android.content.Context;
import com.google.android.exoplayer2.upstream.cache.h;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class ol3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ol3 f24867c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    fu1 f24868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    h f24869b;

    private ol3(Context context, long j) {
        this.f24868a = new fu1(j);
        this.f24869b = new h(new File(context.getCacheDir(), "media"), this.f24868a, new wo3(context));
    }

    public static synchronized ol3 a(Context context, long j) {
        if (f24867c == null) {
            synchronized (ol3.class) {
                if (f24867c == null) {
                    f24867c = new ol3(context, j);
                }
            }
        }
        return f24867c;
    }
}
