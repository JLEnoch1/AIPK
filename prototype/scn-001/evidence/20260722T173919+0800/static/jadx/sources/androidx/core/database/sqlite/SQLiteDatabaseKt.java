package androidx.core.database.sqlite;

import android.database.sqlite.SQLiteDatabase;
import defpackage.cl1;
import defpackage.e31;
import defpackage.pn1;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public final class SQLiteDatabaseKt {
    public static final <T> T transaction(SQLiteDatabase sQLiteDatabase, boolean z, e31<? super SQLiteDatabase, ? extends T> e31Var) {
        pn1.f(sQLiteDatabase, "<this>");
        pn1.f(e31Var, AgooConstants.MESSAGE_BODY);
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            T tInvoke = e31Var.invoke(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return tInvoke;
        } finally {
            cl1.b(1);
            sQLiteDatabase.endTransaction();
            cl1.a(1);
        }
    }

    public static /* synthetic */ Object transaction$default(SQLiteDatabase sQLiteDatabase, boolean z, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        pn1.f(sQLiteDatabase, "<this>");
        pn1.f(e31Var, AgooConstants.MESSAGE_BODY);
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            Object objInvoke = e31Var.invoke(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return objInvoke;
        } finally {
            cl1.b(1);
            sQLiteDatabase.endTransaction();
            cl1.a(1);
        }
    }
}
