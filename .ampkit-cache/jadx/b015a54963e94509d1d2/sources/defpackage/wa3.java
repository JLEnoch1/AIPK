package defpackage;

import android.database.Cursor;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class wa3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final wa3 f27340a = new wa3();

    private wa3() {
    }

    public static db3.b a() {
        return f27340a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }
}
