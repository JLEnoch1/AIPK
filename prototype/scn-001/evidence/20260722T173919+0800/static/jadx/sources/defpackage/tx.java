package defpackage;

import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
public class tx {
    public static void a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }
}
