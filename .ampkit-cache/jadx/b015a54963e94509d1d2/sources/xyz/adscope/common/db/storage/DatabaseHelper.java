package xyz.adscope.common.db.storage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class DatabaseHelper extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DatabaseHelper f27955a;

    private DatabaseHelper(@Nullable Context context) {
        super(context, "common_base.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public static DatabaseHelper getInstance(Context context) {
        if (f27955a == null) {
            synchronized (DatabaseHelper.class) {
                if (f27955a == null) {
                    f27955a = new DatabaseHelper(context.getApplicationContext());
                }
            }
        }
        return f27955a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
