package defpackage;

import android.content.Context;
import defpackage.wi0;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class hn1 extends wi0 {

    class a implements wi0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f21950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21951b;

        a(Context context, String str) {
            this.f21950a = context;
            this.f21951b = str;
        }

        @Override // wi0.a
        public File a() {
            File cacheDir = this.f21950a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f21951b != null ? new File(cacheDir, this.f21951b) : cacheDir;
        }
    }

    public hn1(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public hn1(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
