package org.greenrobot.greendao;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.a23;
import defpackage.a70;
import defpackage.b70;
import defpackage.c33;
import defpackage.d33;
import defpackage.ga3;
import defpackage.gs3;
import defpackage.m80;
import defpackage.p80;
import defpackage.ph1;
import defpackage.qh1;
import defpackage.zu0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, K> {
    protected final a70 config;
    protected final m80 db;
    protected final ph1<K, T> identityScope;
    protected final qh1<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile ga3<T, K> rxDao;
    private volatile ga3<T, K> rxDaoPlain;
    protected final c session;
    protected final gs3 statements;

    public a(a70 a70Var) {
        this(a70Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteByKeyInsideSynchronized(K k, p80 p80Var) {
        if (k instanceof Long) {
            p80Var.f(1, ((Long) k).longValue());
        } else {
            if (k == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            p80Var.e(1, k.toString());
        }
        p80Var.execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:10:0x001f, B:11:0x0023, B:13:0x0029, B:15:0x0036, B:19:0x003e, B:20:0x0042, B:22:0x0048, B:24:0x0051), top: B:48:0x001f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[Catch: all -> 0x0079, Merged into TryCatch #2 {all -> 0x007c, blocks: (B:3:0x000e, B:34:0x0065, B:36:0x006c, B:38:0x0070, B:43:0x007b, B:4:0x000f, B:6:0x0013, B:30:0x005d, B:32:0x0061, B:33:0x0064, B:26:0x0055, B:28:0x0059, B:29:0x005c, B:10:0x001f, B:11:0x0023, B:13:0x0029, B:15:0x0036, B:19:0x003e, B:20:0x0042, B:22:0x0048, B:24:0x0051), top: B:50:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void deleteInTxInternal(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        ph1<K, T> ph1Var;
        ph1<K, T> ph1Var2;
        assertSinglePk();
        p80 p80VarB = this.statements.b();
        this.db.a();
        try {
            synchronized (p80VarB) {
                ph1<K, T> ph1Var3 = this.identityScope;
                if (ph1Var3 != null) {
                    ph1Var3.lock();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            K keyVerified = getKeyVerified(it.next());
                            deleteByKeyInsideSynchronized(keyVerified, p80VarB);
                            if (arrayList != null) {
                                arrayList.add(keyVerified);
                            }
                        }
                        if (iterable2 != null) {
                            for (K k : iterable2) {
                                deleteByKeyInsideSynchronized(k, p80VarB);
                                if (arrayList != null) {
                                    arrayList.add(k);
                                }
                            }
                        }
                        ph1Var = this.identityScope;
                        if (ph1Var != null) {
                            ph1Var.unlock();
                        }
                    } catch (Throwable th) {
                        ph1<K, T> ph1Var4 = this.identityScope;
                        if (ph1Var4 != null) {
                            ph1Var4.unlock();
                        }
                        throw th;
                    }
                } else {
                    if (iterable2 != null) {
                    }
                    ph1Var = this.identityScope;
                    if (ph1Var != null) {
                    }
                }
            }
            this.db.c();
            if (arrayList != null && (ph1Var2 = this.identityScope) != null) {
                ph1Var2.a(arrayList);
            }
        } finally {
            this.db.e();
        }
    }

    private long executeInsert(T t, p80 p80Var, boolean z) {
        long jInsertInsideTx;
        if (this.db.d()) {
            jInsertInsideTx = insertInsideTx(t, p80Var);
        } else {
            this.db.a();
            try {
                jInsertInsideTx = insertInsideTx(t, p80Var);
                this.db.c();
            } finally {
                this.db.e();
            }
        }
        if (z) {
            updateKeyAfterInsertAndAttach(t, jInsertInsideTx, true);
        }
        return jInsertInsideTx;
    }

    private void executeInsertInTx(p80 p80Var, Iterable<T> iterable, boolean z) {
        this.db.a();
        try {
            synchronized (p80Var) {
                ph1<K, T> ph1Var = this.identityScope;
                if (ph1Var != null) {
                    ph1Var.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) p80Var.b();
                        for (T t : iterable) {
                            bindValues(sQLiteStatement, t);
                            if (z) {
                                updateKeyAfterInsertAndAttach(t, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (T t2 : iterable) {
                            bindValues(p80Var, t2);
                            if (z) {
                                updateKeyAfterInsertAndAttach(t2, p80Var.c(), false);
                            } else {
                                p80Var.execute();
                            }
                        }
                    }
                } finally {
                    ph1<K, T> ph1Var2 = this.identityScope;
                    if (ph1Var2 != null) {
                        ph1Var2.unlock();
                    }
                }
            }
            this.db.c();
        } finally {
            this.db.e();
        }
    }

    private long insertInsideTx(T t, p80 p80Var) {
        synchronized (p80Var) {
            if (!this.isStandardSQLite) {
                bindValues(p80Var, t);
                return p80Var.c();
            }
            SQLiteStatement sQLiteStatement = (SQLiteStatement) p80Var.b();
            bindValues(sQLiteStatement, t);
            return sQLiteStatement.executeInsert();
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow cursorWindowMoveToNextUnlocked = moveToNextUnlocked(cursor);
                if (cursorWindowMoveToNextUnlocked == null) {
                    return;
                } else {
                    startPosition = cursorWindowMoveToNextUnlocked.getStartPosition() + cursorWindowMoveToNextUnlocked.getNumRows();
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((CrossProcessCursor) cursor).getWindow();
            }
            this.identityScope.lock();
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    protected void assertSinglePk() {
        if (this.config.e.length == 1) {
            return;
        }
        throw new DaoException(this + " (" + this.config.f1192b + ") does not have a single-column primary key");
    }

    protected void attachEntity(T t) {
    }

    protected final void attachEntity(K k, T t, boolean z) {
        attachEntity(t);
        ph1<K, T> ph1Var = this.identityScope;
        if (ph1Var == null || k == null) {
            return;
        }
        if (z) {
            ph1Var.put(k, t);
        } else {
            ph1Var.b(k, t);
        }
    }

    protected abstract void bindValues(SQLiteStatement sQLiteStatement, T t);

    protected abstract void bindValues(p80 p80Var, T t);

    public long count() {
        return this.statements.a().d();
    }

    public void delete(T t) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t));
    }

    public void deleteAll() {
        this.db.execSQL("DELETE FROM '" + this.config.f1192b + "'");
        ph1<K, T> ph1Var = this.identityScope;
        if (ph1Var != null) {
            ph1Var.clear();
        }
    }

    public void deleteByKey(K k) {
        assertSinglePk();
        p80 p80VarB = this.statements.b();
        if (this.db.d()) {
            synchronized (p80VarB) {
                deleteByKeyInsideSynchronized(k, p80VarB);
            }
        } else {
            this.db.a();
            try {
                synchronized (p80VarB) {
                    deleteByKeyInsideSynchronized(k, p80VarB);
                }
                this.db.c();
            } finally {
                this.db.e();
            }
        }
        ph1<K, T> ph1Var = this.identityScope;
        if (ph1Var != null) {
            ph1Var.remove(k);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.e(getKeyVerified(t), t);
    }

    public void detachAll() {
        ph1<K, T> ph1Var = this.identityScope;
        if (ph1Var != null) {
            ph1Var.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.d;
    }

    public m80 getDatabase() {
        return this.db;
    }

    protected abstract K getKey(T t);

    protected K getKeyVerified(T t) {
        K key = getKey(t);
        if (key != null) {
            return key;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.f;
    }

    public String[] getPkColumns() {
        return this.config.e;
    }

    public a23 getPkProperty() {
        return this.config.g;
    }

    public a23[] getProperties() {
        return this.config.f1193c;
    }

    public c getSession() {
        return this.session;
    }

    gs3 getStatements() {
        return this.config.i;
    }

    public String getTablename() {
        return this.config.f1192b;
    }

    protected abstract boolean hasKey(T t);

    public long insert(T t) {
        return executeInsert(t, this.statements.d(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t) {
        return executeInsert(t, this.statements.c(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.c(), iterable, z);
    }

    public long insertWithoutSettingPk(T t) {
        return executeInsert(t, this.statements.c(), false);
    }

    protected abstract boolean isEntityUpdateable();

    public T load(K k) {
        T t;
        assertSinglePk();
        if (k == null) {
            return null;
        }
        ph1<K, T> ph1Var = this.identityScope;
        return (ph1Var == null || (t = ph1Var.get(k)) == null) ? loadUniqueAndCloseCursor(this.db.g(this.statements.f(), new String[]{k.toString()})) : t;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.db.g(this.statements.e(), null));
    }

    protected List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected List<T> loadAllFromCursor(Cursor cursor) {
        CursorWindow window;
        boolean z;
        ph1<K, T> ph1Var;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        if (cursor instanceof CrossProcessCursor) {
            window = ((CrossProcessCursor) cursor).getWindow();
            if (window != null) {
                if (window.getNumRows() == count) {
                    cursor = new zu0(window);
                    z = true;
                } else {
                    b70.a("Window vs. result size: " + window.getNumRows() + HXBridgeUtil.SPLIT_MARK + count);
                }
            }
            if (cursor.moveToFirst()) {
                ph1<K, T> ph1Var2 = this.identityScope;
                if (ph1Var2 != null) {
                    ph1Var2.lock();
                    this.identityScope.d(count);
                }
                if (z || window == null) {
                    do {
                        arrayList.add(loadCurrent(cursor, 0, false));
                    } while (cursor.moveToNext());
                    if (ph1Var != null) {
                        ph1Var.unlock();
                    }
                } else {
                    try {
                        if (this.identityScope != null) {
                            loadAllUnlockOnWindowBounds(cursor, window, arrayList);
                        }
                        if (ph1Var != null) {
                        }
                    } finally {
                        ph1Var = this.identityScope;
                        if (ph1Var != null) {
                            ph1Var.unlock();
                        }
                    }
                }
            }
            return arrayList;
        }
        window = null;
        z = false;
        if (cursor.moveToFirst()) {
        }
        return arrayList;
    }

    public T loadByRowId(long j) {
        return loadUniqueAndCloseCursor(this.db.g(this.statements.g(), new String[]{Long.toString(j)}));
    }

    protected final T loadCurrent(Cursor cursor, int i, boolean z) {
        if (this.identityScopeLong != null) {
            if (i != 0 && cursor.isNull(this.pkOrdinal + i)) {
                return null;
            }
            long j = cursor.getLong(this.pkOrdinal + i);
            qh1<T> qh1Var = this.identityScopeLong;
            T tH = z ? qh1Var.h(j) : qh1Var.i(j);
            if (tH != null) {
                return tH;
            }
            T entity = readEntity(cursor, i);
            attachEntity(entity);
            if (z) {
                this.identityScopeLong.l(j, entity);
            } else {
                this.identityScopeLong.m(j, entity);
            }
            return entity;
        }
        if (this.identityScope == null) {
            if (i != 0 && readKey(cursor, i) == null) {
                return null;
            }
            T entity2 = readEntity(cursor, i);
            attachEntity(entity2);
            return entity2;
        }
        K key = readKey(cursor, i);
        if (i != 0 && key == null) {
            return null;
        }
        ph1<K, T> ph1Var = this.identityScope;
        T tC = z ? ph1Var.get(key) : ph1Var.c(key);
        if (tC != null) {
            return tC;
        }
        T entity3 = readEntity(cursor, i);
        attachEntity(key, entity3, z);
        return entity3;
    }

    protected final <O> O loadCurrentOther(a<O, ?> aVar, Cursor cursor, int i) {
        return aVar.loadCurrent(cursor, i, true);
    }

    protected T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    protected T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public d33<T> queryBuilder() {
        return d33.j(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        return loadAllAndCloseCursor(this.db.g(this.statements.e() + str, strArr));
    }

    public c33<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public c33<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        return c33.e(this, this.statements.e() + str, collection.toArray());
    }

    protected abstract T readEntity(Cursor cursor, int i);

    protected abstract void readEntity(Cursor cursor, T t, int i);

    protected abstract K readKey(Cursor cursor, int i);

    public void refresh(T t) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t);
        Cursor cursorG = this.db.g(this.statements.f(), new String[]{keyVerified.toString()});
        try {
            if (!cursorG.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t.getClass() + " with key " + keyVerified);
            }
            if (cursorG.isLast()) {
                readEntity(cursorG, t, 0);
                attachEntity(keyVerified, t, true);
            } else {
                throw new DaoException("Expected unique result, but count was " + cursorG.getCount());
            }
        } finally {
            cursorG.close();
        }
    }

    public ga3<T, K> rx() {
        if (this.rxDao == null) {
            this.rxDao = new ga3<>(this, Schedulers.io());
        }
        return this.rxDao;
    }

    public ga3<T, K> rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new ga3<>(this);
        }
        return this.rxDaoPlain;
    }

    public void save(T t) {
        if (hasKey(t)) {
            update(t);
        } else {
            insert(t);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t) {
        assertSinglePk();
        p80 p80VarH = this.statements.h();
        if (this.db.d()) {
            synchronized (p80VarH) {
                if (this.isStandardSQLite) {
                    updateInsideSynchronized((Object) t, (SQLiteStatement) p80VarH.b(), true);
                } else {
                    updateInsideSynchronized((Object) t, p80VarH, true);
                }
            }
            return;
        }
        this.db.a();
        try {
            synchronized (p80VarH) {
                updateInsideSynchronized((Object) t, p80VarH, true);
            }
            this.db.c();
        } finally {
            this.db.e();
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        p80 p80VarH = this.statements.h();
        this.db.a();
        try {
            synchronized (p80VarH) {
                ph1<K, T> ph1Var = this.identityScope;
                if (ph1Var != null) {
                    ph1Var.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) p80VarH.b();
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            updateInsideSynchronized((Object) it.next(), sQLiteStatement, false);
                        }
                    } else {
                        Iterator<T> it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            updateInsideSynchronized((Object) it2.next(), p80VarH, false);
                        }
                    }
                } finally {
                    ph1<K, T> ph1Var2 = this.identityScope;
                    if (ph1Var2 != null) {
                        ph1Var2.unlock();
                    }
                }
            }
            this.db.c();
            try {
                this.db.e();
                e = null;
            } catch (RuntimeException e) {
                throw e;
            }
        } catch (RuntimeException e2) {
            e = e2;
            try {
                this.db.e();
            } catch (RuntimeException e3) {
                b70.f("Could not end transaction (rethrowing initial exception)", e3);
                throw e;
            }
        } catch (Throwable th) {
            try {
                this.db.e();
                throw th;
            } catch (RuntimeException e4) {
                throw e4;
            }
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateInsideSynchronized(T t, p80 p80Var, boolean z) {
        bindValues(p80Var, t);
        int length = this.config.d.length + 1;
        Object key = getKey(t);
        if (key instanceof Long) {
            p80Var.f(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            p80Var.e(length, key.toString());
        }
        p80Var.execute();
        attachEntity(key, t, z);
    }

    protected abstract K updateKeyAfterInsert(T t, long j);

    protected void updateKeyAfterInsertAndAttach(T t, long j, boolean z) {
        if (j != -1) {
            attachEntity(updateKeyAfterInsert(t, j), t, z);
        } else {
            b70.e("Could not insert row (executeInsert returned -1)");
        }
    }

    public a(a70 a70Var, c cVar) {
        this.config = a70Var;
        this.session = cVar;
        m80 m80Var = a70Var.f1191a;
        this.db = m80Var;
        this.isStandardSQLite = m80Var.b() instanceof SQLiteDatabase;
        qh1<T> qh1Var = (ph1<K, T>) a70Var.c();
        this.identityScope = qh1Var;
        if (qh1Var instanceof qh1) {
            this.identityScopeLong = qh1Var;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = a70Var.i;
        a23 a23Var = a70Var.g;
        this.pkOrdinal = a23Var != null ? a23Var.f1156a : -1;
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, Arrays.asList(kArr));
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), null);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public void saveInTx(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i++;
            } else {
                i2++;
            }
        }
        if (i <= 0 || i2 <= 0) {
            if (i2 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i);
        ArrayList arrayList2 = new ArrayList(i2);
        for (T t : iterable) {
            if (hasKey(t)) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        this.db.a();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.db.c();
        } finally {
            this.db.e();
        }
    }

    public void insertInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.d(), iterable, z);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateInsideSynchronized(T t, SQLiteStatement sQLiteStatement, boolean z) {
        bindValues(sQLiteStatement, t);
        int length = this.config.d.length + 1;
        Object key = getKey(t);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t, z);
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }
}
