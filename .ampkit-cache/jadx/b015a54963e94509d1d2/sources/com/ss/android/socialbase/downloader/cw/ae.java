package com.ss.android.socialbase.downloader.cw;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.ss.android.socialbase.downloader.az.g;

/* JADX INFO: loaded from: classes5.dex */
public class ae {
    private SQLiteStatement ae;
    private final String[] cw;
    private final SQLiteDatabase j;
    private SQLiteStatement m;
    private final String[] r;
    private SQLiteStatement tl;
    private SQLiteStatement up;
    private final String xt;

    public ae(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        this.j = sQLiteDatabase;
        this.xt = str;
        this.cw = strArr;
        this.r = strArr2;
    }

    public SQLiteStatement cw() {
        if (this.m == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.j.compileStatement(g.j(this.xt, this.cw, this.r));
            synchronized (this) {
                if (this.m == null) {
                    this.m = sQLiteStatementCompileStatement;
                }
            }
            if (this.m != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.m;
    }

    public SQLiteStatement j() {
        if (this.up == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.j.compileStatement(g.j("INSERT INTO ", this.xt, this.cw));
            synchronized (this) {
                if (this.up == null) {
                    this.up = sQLiteStatementCompileStatement;
                }
            }
            if (this.up != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.up;
    }

    public SQLiteStatement r() {
        if (this.tl == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.j.compileStatement(g.xt(this.xt, this.cw, this.r));
            synchronized (this) {
                if (this.tl == null) {
                    this.tl = sQLiteStatementCompileStatement;
                }
            }
            if (this.tl != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.tl;
    }

    public SQLiteStatement xt() {
        if (this.ae == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.j.compileStatement(g.j(this.xt, this.r));
            synchronized (this) {
                if (this.ae == null) {
                    this.ae = sQLiteStatementCompileStatement;
                }
            }
            if (this.ae != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.ae;
    }
}
