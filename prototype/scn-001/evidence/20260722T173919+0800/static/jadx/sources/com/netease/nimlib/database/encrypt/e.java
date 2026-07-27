package com.netease.nimlib.database.encrypt;

import net.sqlcipher.Cursor;
import net.sqlcipher.CursorWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class e extends CursorWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Cursor f15051a;

    private e(Cursor cursor) {
        super(cursor);
        this.f15051a = cursor;
    }

    public static e a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        return new e(cursor);
    }
}
