package defpackage;

import android.database.Cursor;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: classes4.dex */
public class h50<T> extends e0<T> {
    private final b<T> f;

    private static final class b<T2> extends f0<T2, h50<T2>> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.f0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public h50<T2> a() {
            return new h50<>(this, this.f20655b, this.f20654a, (String[]) this.f20656c.clone());
        }

        private b(org.greenrobot.greendao.a<T2, ?> aVar, String str, String[] strArr) {
            super(aVar, str, strArr);
        }
    }

    static <T2> h50<T2> d(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return new b(aVar, str, e0.b(objArr)).b();
    }

    public long c() {
        a();
        Cursor cursorG = this.f20321a.getDatabase().g(this.f20323c, this.d);
        try {
            if (!cursorG.moveToNext()) {
                throw new DaoException("No result for count");
            }
            if (!cursorG.isLast()) {
                throw new DaoException("Unexpected row count: " + cursorG.getCount());
            }
            if (cursorG.getColumnCount() == 1) {
                return cursorG.getLong(0);
            }
            throw new DaoException("Unexpected column count: " + cursorG.getColumnCount());
        } finally {
            cursorG.close();
        }
    }

    private h50(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        super(aVar, str, strArr);
        this.f = bVar;
    }
}
