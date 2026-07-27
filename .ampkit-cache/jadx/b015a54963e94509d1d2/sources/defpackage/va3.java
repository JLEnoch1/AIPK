package defpackage;

import android.database.Cursor;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class va3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final va3 f27026a = new va3();

    private va3() {
    }

    public static db3.b a() {
        return f27026a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.U((Cursor) obj);
    }
}
