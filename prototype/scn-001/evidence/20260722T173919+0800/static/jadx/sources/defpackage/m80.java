package defpackage;

import android.database.Cursor;
import android.database.SQLException;

/* JADX INFO: loaded from: classes4.dex */
public interface m80 {
    void a();

    Object b();

    void c();

    boolean d();

    void e();

    void execSQL(String str) throws SQLException;

    p80 f(String str);

    Cursor g(String str, String[] strArr);
}
