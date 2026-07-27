package defpackage;

import android.database.Cursor;
import defpackage.db3;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class ra3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f25855a;

    private ra3(Map map) {
        this.f25855a = map;
    }

    public static db3.b a(Map map) {
        return new ra3(map);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.l0(this.f25855a, (Cursor) obj);
    }
}
