package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class na3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final na3 f24530a = new na3();

    private na3() {
    }

    public static db3.b a() {
        return f24530a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.V((SQLiteDatabase) obj);
    }
}
