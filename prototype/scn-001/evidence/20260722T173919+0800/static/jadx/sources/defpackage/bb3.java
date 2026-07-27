package defpackage;

import android.database.Cursor;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class bb3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bb3 f2062a = new bb3();

    private bb3() {
    }

    public static db3.b a() {
        return f2062a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.P((Cursor) obj);
    }
}
