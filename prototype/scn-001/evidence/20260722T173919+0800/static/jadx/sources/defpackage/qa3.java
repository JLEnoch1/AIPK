package defpackage;

import android.database.Cursor;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class qa3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final qa3 f25500a = new qa3();

    private qa3() {
    }

    public static db3.b a() {
        return f25500a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.p0((Cursor) obj);
    }
}
