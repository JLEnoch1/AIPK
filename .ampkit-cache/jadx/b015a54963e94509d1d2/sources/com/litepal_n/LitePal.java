package com.litepal_n;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.litepal_n.crud.LitePalSupport;
import com.litepal_n.crud.async.AverageExecutor;
import com.litepal_n.crud.async.CountExecutor;
import com.litepal_n.crud.async.FindExecutor;
import com.litepal_n.crud.async.FindMultiExecutor;
import com.litepal_n.crud.async.SaveExecutor;
import com.litepal_n.crud.async.UpdateOrDeleteExecutor;
import com.litepal_n.tablemanager.callback.DatabaseListener;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.umeng.analytics.pro.f;
import defpackage.pn1;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LitePal {
    public static final LitePal INSTANCE = new LitePal();

    private LitePal() {
    }

    public static final void aesKey(String str) {
        pn1.g(str, "key");
        Operator.aesKey(str);
    }

    public static final double average(Class<?> cls, String str) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "column");
        return Operator.average(cls, str);
    }

    public static final AverageExecutor averageAsync(Class<?> cls, String str) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "column");
        return Operator.averageAsync(cls, str);
    }

    public static final void beginTransaction() {
        Operator.beginTransaction();
    }

    public static final int count(Class<?> cls) {
        pn1.g(cls, "modelClass");
        return Operator.count(cls);
    }

    public static final CountExecutor countAsync(Class<?> cls) {
        pn1.g(cls, "modelClass");
        return Operator.countAsync(cls);
    }

    public static final int delete(Class<?> cls, long j) {
        pn1.g(cls, "modelClass");
        return Operator.delete(cls, j);
    }

    public static final int deleteAll(Class<?> cls, String... strArr) {
        pn1.g(cls, "modelClass");
        pn1.g(strArr, "conditions");
        return Operator.deleteAll(cls, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor deleteAllAsync(Class<?> cls, String... strArr) {
        pn1.g(cls, "modelClass");
        pn1.g(strArr, "conditions");
        return Operator.deleteAllAsync(cls, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor deleteAsync(Class<?> cls, long j) {
        pn1.g(cls, "modelClass");
        return Operator.deleteAsync(cls, j);
    }

    public static final boolean deleteDatabase(String str) {
        pn1.g(str, "dbName");
        return Operator.deleteDatabase(str);
    }

    public static final void endTransaction() {
        Operator.endTransaction();
    }

    public static final <T> T find(Class<T> cls, long j) {
        pn1.g(cls, "modelClass");
        return (T) Operator.find(cls, j);
    }

    public static final <T> List<T> findAll(Class<T> cls, long... jArr) {
        pn1.g(cls, "modelClass");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        return Operator.findAll(cls, Arrays.copyOf(jArr, jArr.length));
    }

    public static final <T> FindMultiExecutor<T> findAllAsync(Class<T> cls, long... jArr) {
        pn1.g(cls, "modelClass");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        return Operator.findAllAsync(cls, Arrays.copyOf(jArr, jArr.length));
    }

    public static final <T> FindExecutor<T> findAsync(Class<T> cls, long j) {
        pn1.g(cls, "modelClass");
        return Operator.findAsync(cls, j);
    }

    public static final Cursor findBySQL(String... strArr) {
        pn1.g(strArr, "sql");
        return Operator.findBySQL((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final <T> T findFirst(Class<T> cls) {
        pn1.g(cls, "modelClass");
        return (T) Operator.findFirst(cls);
    }

    public static final <T> FindExecutor<T> findFirstAsync(Class<T> cls) {
        pn1.g(cls, "modelClass");
        return Operator.findFirstAsync(cls);
    }

    public static final <T> T findLast(Class<T> cls) {
        pn1.g(cls, "modelClass");
        return (T) Operator.findLast(cls);
    }

    public static final <T> FindExecutor<T> findLastAsync(Class<T> cls) {
        pn1.g(cls, "modelClass");
        return Operator.findLastAsync(cls);
    }

    public static final SQLiteDatabase getDatabase() {
        SQLiteDatabase database = Operator.getDatabase();
        pn1.b(database, "Operator.getDatabase()");
        return database;
    }

    public static final void initialize(Context context) {
        pn1.g(context, f.X);
        Operator.initialize(context);
    }

    public static final <T> boolean isExist(Class<T> cls, String... strArr) {
        pn1.g(cls, "modelClass");
        pn1.g(strArr, "conditions");
        return Operator.isExist(cls, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final FluentQuery limit(int i) {
        return Operator.limit(i);
    }

    public static final <T extends LitePalSupport> void markAsDeleted(Collection<? extends T> collection) {
        pn1.g(collection, "collection");
        Operator.markAsDeleted(collection);
    }

    public static final <T> T max(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return (T) Operator.max(cls, str, cls2);
    }

    public static final <T> FindExecutor<T> maxAsync(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return Operator.maxAsync(cls, str, cls2);
    }

    public static final <T> T min(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return (T) Operator.min(cls, str, cls2);
    }

    public static final <T> FindExecutor<T> minAsync(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return Operator.minAsync(cls, str, cls2);
    }

    public static final FluentQuery offset(int i) {
        return Operator.offset(i);
    }

    public static final FluentQuery order(String str) {
        return Operator.order(str);
    }

    public static final void registerDatabaseListener(DatabaseListener databaseListener) {
        pn1.g(databaseListener, "listener");
        Operator.registerDatabaseListener(databaseListener);
    }

    public static final <T extends LitePalSupport> boolean saveAll(Collection<? extends T> collection) {
        pn1.g(collection, "collection");
        return Operator.saveAll(collection);
    }

    public static final <T extends LitePalSupport> SaveExecutor saveAllAsync(Collection<? extends T> collection) {
        pn1.g(collection, "collection");
        return Operator.saveAllAsync(collection);
    }

    public static final FluentQuery select(String... strArr) {
        pn1.g(strArr, "columns");
        return Operator.select((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final void setTransactionSuccessful() {
        Operator.setTransactionSuccessful();
    }

    public static final <T> T sum(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return (T) Operator.sum(cls, str, cls2);
    }

    public static final <T> FindExecutor<T> sumAsync(Class<?> cls, String str, Class<T> cls2) {
        pn1.g(cls, "modelClass");
        pn1.g(str, "columnName");
        pn1.g(cls2, "columnType");
        return Operator.sumAsync(cls, str, cls2);
    }

    public static final int update(Class<?> cls, ContentValues contentValues, long j) {
        pn1.g(cls, "modelClass");
        pn1.g(contentValues, "values");
        return Operator.update(cls, contentValues, j);
    }

    public static final int updateAll(Class<?> cls, ContentValues contentValues, String... strArr) {
        pn1.g(cls, "modelClass");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        return Operator.updateAll(cls, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor updateAllAsync(Class<?> cls, ContentValues contentValues, String... strArr) {
        pn1.g(cls, "modelClass");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        return Operator.updateAllAsync(cls, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor updateAsync(Class<?> cls, ContentValues contentValues, long j) {
        pn1.g(cls, "modelClass");
        pn1.g(contentValues, "values");
        return Operator.updateAsync(cls, contentValues, j);
    }

    public static final void use(LitePalDB litePalDB) {
        pn1.g(litePalDB, "litePalDB");
        Operator.use(litePalDB);
    }

    public static final void useDefault() {
        Operator.useDefault();
    }

    public static final FluentQuery where(String... strArr) {
        pn1.g(strArr, "conditions");
        return Operator.where((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final double average(String str, String str2) {
        pn1.g(str, "tableName");
        pn1.g(str2, "column");
        return Operator.average(str, str2);
    }

    public static final AverageExecutor averageAsync(String str, String str2) {
        pn1.g(str, "tableName");
        pn1.g(str2, "column");
        return Operator.averageAsync(str, str2);
    }

    public static final int count(String str) {
        pn1.g(str, "tableName");
        return Operator.count(str);
    }

    public static final CountExecutor countAsync(String str) {
        pn1.g(str, "tableName");
        return Operator.countAsync(str);
    }

    public static final int deleteAll(String str, String... strArr) {
        pn1.g(str, "tableName");
        pn1.g(strArr, "conditions");
        return Operator.deleteAll(str, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor deleteAllAsync(String str, String... strArr) {
        pn1.g(str, "tableName");
        pn1.g(strArr, "conditions");
        return Operator.deleteAllAsync(str, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final <T> T find(Class<T> cls, long j, boolean z) {
        pn1.g(cls, "modelClass");
        return (T) Operator.find(cls, j, z);
    }

    public static final <T> List<T> findAll(Class<T> cls, boolean z, long... jArr) {
        pn1.g(cls, "modelClass");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        return Operator.findAll(cls, z, Arrays.copyOf(jArr, jArr.length));
    }

    public static final <T> FindMultiExecutor<T> findAllAsync(Class<T> cls, boolean z, long... jArr) {
        pn1.g(cls, "modelClass");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        return Operator.findAllAsync(cls, z, Arrays.copyOf(jArr, jArr.length));
    }

    public static final <T> FindExecutor<T> findAsync(Class<T> cls, long j, boolean z) {
        pn1.g(cls, "modelClass");
        return Operator.findAsync(cls, j, z);
    }

    public static final <T> T findFirst(Class<T> cls, boolean z) {
        pn1.g(cls, "modelClass");
        return (T) Operator.findFirst(cls, z);
    }

    public static final <T> FindExecutor<T> findFirstAsync(Class<T> cls, boolean z) {
        pn1.g(cls, "modelClass");
        return Operator.findFirstAsync(cls, z);
    }

    public static final <T> T findLast(Class<T> cls, boolean z) {
        pn1.g(cls, "modelClass");
        return (T) Operator.findLast(cls, z);
    }

    public static final <T> FindExecutor<T> findLastAsync(Class<T> cls, boolean z) {
        pn1.g(cls, "modelClass");
        return Operator.findLastAsync(cls, z);
    }

    public static final <T> T max(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return (T) Operator.max(str, str2, cls);
    }

    public static final <T> FindExecutor<T> maxAsync(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return Operator.maxAsync(str, str2, cls);
    }

    public static final <T> T min(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return (T) Operator.min(str, str2, cls);
    }

    public static final <T> FindExecutor<T> minAsync(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return Operator.minAsync(str, str2, cls);
    }

    public static final <T> T sum(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return (T) Operator.sum(str, str2, cls);
    }

    public static final <T> FindExecutor<T> sumAsync(String str, String str2, Class<T> cls) {
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.g(cls, "columnType");
        return Operator.sumAsync(str, str2, cls);
    }

    public static final int updateAll(String str, ContentValues contentValues, String... strArr) {
        pn1.g(str, "tableName");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        return Operator.updateAll(str, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final UpdateOrDeleteExecutor updateAllAsync(String str, ContentValues contentValues, String... strArr) {
        pn1.g(str, "tableName");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        return Operator.updateAllAsync(str, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
