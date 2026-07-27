package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.vc3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class tc3 implements vc3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final tc3 f26458a = new tc3();

    private tc3() {
    }

    public static vc3.a b() {
        return f26458a;
    }

    @Override // vc3.a
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
    }
}
