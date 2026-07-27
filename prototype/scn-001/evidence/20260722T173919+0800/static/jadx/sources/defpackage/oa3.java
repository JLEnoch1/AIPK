package defpackage;

import android.database.sqlite.SQLiteDatabase;
import com.umeng.analytics.pro.f;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class oa3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24778a;

    private oa3(long j) {
        this.f24778a = j;
    }

    public static db3.b a(long j) {
        return new oa3(j);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return Integer.valueOf(((SQLiteDatabase) obj).delete(f.ax, "timestamp_ms < ?", new String[]{String.valueOf(this.f24778a)}));
    }
}
