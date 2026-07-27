package com.alibaba.mtl.log.c;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.mtl.log.d.i;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class d extends SQLiteOpenHelper {
    private static boolean G = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DatabaseErrorHandler f3266a = new DatabaseErrorHandler() { // from class: com.alibaba.mtl.log.c.d.1
        @Override // android.database.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            i.a("SqliteHelper", "DatabaseErrorHandler onCorruption");
            boolean unused = d.G = true;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SQLiteDatabase f59a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f60a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Future<?> f61a;
    String ag;
    private AtomicInteger e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                try {
                    if (d.this.e.get() == 0 && d.this.f59a != null) {
                        d.this.f59a.close();
                        d.this.f59a = null;
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    d(Context context) {
        super(context, "ut.db", null, 2, f3266a);
        this.ag = "SELECT * FROM %s ORDER BY %s ASC LIMIT %s";
        this.e = new AtomicInteger();
        this.f60a = new a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        try {
            if (this.f59a == null) {
                if (G) {
                    return null;
                }
                this.f59a = super.getWritableDatabase();
            }
            this.e.incrementAndGet();
        } catch (Throwable unused) {
        }
        return this.f59a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS log (_id INTEGER PRIMARY KEY AUTOINCREMENT, eventId TEXT,priority TEXT, streamId TEXT, time TEXT, content TEXT, _index TEXT )");
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
        } catch (Throwable unused) {
        }
        a(cursorRawQuery);
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == 1 && i2 == 2) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE log ADD COLUMN _index TEXT ");
            } catch (Throwable th) {
                i.a("SqliteHelper", "DB Upgrade Error", th);
            }
        }
    }

    public synchronized void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            if (this.e.decrementAndGet() == 0) {
                Future<?> future = this.f61a;
                if (future != null) {
                    future.cancel(false);
                }
                this.f61a = e.a().a(null, this.f60a, 30000L);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }
}
