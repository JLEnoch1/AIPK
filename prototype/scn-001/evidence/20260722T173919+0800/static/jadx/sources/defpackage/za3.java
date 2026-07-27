package defpackage;

import android.database.Cursor;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class za3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final za3 f28656a = new za3();

    private za3() {
    }

    public static db3.b a() {
        return f28656a;
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.S((Cursor) obj);
    }
}
