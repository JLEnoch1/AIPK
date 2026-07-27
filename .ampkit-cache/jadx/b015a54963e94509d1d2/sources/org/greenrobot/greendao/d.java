package org.greenrobot.greendao;

import android.database.Cursor;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<T, ?> f25031a;

    public d(a<T, ?> aVar) {
        this.f25031a = aVar;
    }

    public List<T> a(Cursor cursor) {
        return this.f25031a.loadAllAndCloseCursor(cursor);
    }

    public T b(Cursor cursor) {
        return this.f25031a.loadUniqueAndCloseCursor(cursor);
    }
}
