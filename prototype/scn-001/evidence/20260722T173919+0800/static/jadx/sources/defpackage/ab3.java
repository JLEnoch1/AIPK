package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class ab3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1226a;

    private ab3(String str) {
        this.f1226a = str;
    }

    public static db3.b a(String str) {
        return new ab3(str);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.t0(this.f1226a, (SQLiteDatabase) obj);
    }
}
