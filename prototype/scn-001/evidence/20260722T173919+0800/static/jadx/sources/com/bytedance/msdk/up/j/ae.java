package com.bytedance.msdk.up.j;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static final Object cw = new Object();
    private j j;
    private Context xt;

    public class j {
        private SQLiteDatabase xt = null;

        public j() {
        }

        private boolean cw() {
            SQLiteDatabase sQLiteDatabase = this.xt;
            return sQLiteDatabase != null && sQLiteDatabase.isOpen() && sQLiteDatabase.inTransaction();
        }

        private void xt() {
            try {
                synchronized (ae.cw) {
                    SQLiteDatabase sQLiteDatabase = this.xt;
                    if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                        SQLiteDatabase writableDatabase = new tl(ae.this.getContext(), "tt_mediation_open_sdk.db", 4).getWritableDatabase();
                        this.xt = writableDatabase;
                        writableDatabase.setLockingEnabled(false);
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
                cw();
            }
        }

        public SQLiteDatabase j() {
            xt();
            return this.xt;
        }
    }

    ae(Context context) {
        try {
            this.xt = context == null ? com.bytedance.msdk.core.xt.getContext() : context.getApplicationContext();
            if (this.j == null) {
                this.j = new j();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        Context context = this.xt;
        return context == null ? com.bytedance.msdk.core.xt.getContext() : context;
    }

    public j j() {
        return this.j;
    }
}
