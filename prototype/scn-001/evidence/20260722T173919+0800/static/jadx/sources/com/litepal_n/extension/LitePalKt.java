package com.litepal_n.extension;

import android.content.ContentValues;
import androidx.exifinterface.media.ExifInterface;
import com.litepal_n.LitePal;
import com.litepal_n.crud.LitePalSupport;
import com.litepal_n.crud.async.AverageExecutor;
import com.litepal_n.crud.async.CountExecutor;
import com.litepal_n.crud.async.FindExecutor;
import com.litepal_n.crud.async.FindMultiExecutor;
import com.litepal_n.crud.async.UpdateOrDeleteExecutor;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import defpackage.c31;
import defpackage.pn1;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LitePalKt {
    public static final /* synthetic */ <T> double average(LitePal litePal, String str) {
        pn1.g(litePal, "$this$average");
        pn1.g(str, "column");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.average((Class<?>) Object.class, str);
    }

    public static final /* synthetic */ <T> AverageExecutor averageAsync(LitePal litePal, String str) {
        pn1.g(litePal, "$this$averageAsync");
        pn1.g(str, "column");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.averageAsync((Class<?>) Object.class, str);
    }

    public static final /* synthetic */ <T> int count(LitePal litePal) {
        pn1.g(litePal, "$this$count");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.count((Class<?>) Object.class);
    }

    public static final /* synthetic */ <T> CountExecutor countAsync(LitePal litePal) {
        pn1.g(litePal, "$this$countAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.countAsync((Class<?>) Object.class);
    }

    public static final /* synthetic */ <T> int delete(LitePal litePal, long j) {
        pn1.g(litePal, "$this$delete");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.delete(Object.class, j);
    }

    public static final /* synthetic */ <T> int deleteAll(LitePal litePal, String... strArr) {
        pn1.g(litePal, "$this$deleteAll");
        pn1.g(strArr, "conditions");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.deleteAll((Class<?>) Object.class, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final /* synthetic */ <T> UpdateOrDeleteExecutor deleteAllAsync(LitePal litePal, String... strArr) {
        pn1.g(litePal, "$this$deleteAllAsync");
        pn1.g(strArr, "conditions");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.deleteAllAsync((Class<?>) Object.class, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final /* synthetic */ <T> UpdateOrDeleteExecutor deleteAsync(LitePal litePal, long j) {
        pn1.g(litePal, "$this$deleteAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.deleteAsync(Object.class, j);
    }

    public static final /* synthetic */ <T> T find(LitePal litePal, long j) {
        pn1.g(litePal, "$this$find");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.find(Object.class, j);
    }

    public static final /* synthetic */ <T> List<T> findAll(LitePal litePal, long... jArr) {
        pn1.g(litePal, "$this$findAll");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findAll(Object.class, Arrays.copyOf(jArr, jArr.length));
    }

    public static final /* synthetic */ <T> FindMultiExecutor<T> findAllAsync(LitePal litePal, long... jArr) {
        pn1.g(litePal, "$this$findAllAsync");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findAllAsync(Object.class, Arrays.copyOf(jArr, jArr.length));
    }

    public static final /* synthetic */ <T> FindExecutor<T> findAsync(LitePal litePal, long j) {
        pn1.g(litePal, "$this$findAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findAsync(Object.class, j);
    }

    public static final /* synthetic */ <T> T findFirst(LitePal litePal) {
        pn1.g(litePal, "$this$findFirst");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.findFirst(Object.class);
    }

    public static final /* synthetic */ <T> FindExecutor<T> findFirstAsync(LitePal litePal) {
        pn1.g(litePal, "$this$findFirstAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findFirstAsync(Object.class);
    }

    public static final /* synthetic */ <T> T findLast(LitePal litePal) {
        pn1.g(litePal, "$this$findLast");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.findLast(Object.class);
    }

    public static final /* synthetic */ <T> FindExecutor<T> findLastAsync(LitePal litePal) {
        pn1.g(litePal, "$this$findLastAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findLastAsync(Object.class);
    }

    public static final /* synthetic */ <T> boolean isExist(LitePal litePal, String... strArr) {
        pn1.g(litePal, "$this$isExist");
        pn1.g(strArr, "conditions");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.isExist(Object.class, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final /* synthetic */ <T, R> R max(LitePal litePal, String str) {
        pn1.g(litePal, "$this$max");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) LitePal.max((Class<?>) Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> FindExecutor<R> maxAsync(LitePal litePal, String str) {
        pn1.g(litePal, "$this$maxAsync");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return LitePal.maxAsync((Class<?>) Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> R min(LitePal litePal, String str) {
        pn1.g(litePal, "$this$min");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) LitePal.min((Class<?>) Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> FindExecutor<R> minAsync(LitePal litePal, String str) {
        pn1.g(litePal, "$this$minAsync");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return LitePal.minAsync((Class<?>) Object.class, str, Object.class);
    }

    public static final void runInTransaction(LitePal litePal, c31<Boolean> c31Var) {
        boolean zBooleanValue;
        pn1.g(litePal, "$this$runInTransaction");
        pn1.g(c31Var, "block");
        LitePal.beginTransaction();
        try {
            zBooleanValue = c31Var.invoke().booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            LitePal.setTransactionSuccessful();
        }
        LitePal.endTransaction();
    }

    public static final <T extends LitePalSupport> boolean saveAll(Collection<? extends T> collection) {
        pn1.g(collection, "$this$saveAll");
        return LitePal.saveAll(collection);
    }

    public static final /* synthetic */ <T, R> R sum(LitePal litePal, String str) {
        pn1.g(litePal, "$this$sum");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) LitePal.sum((Class<?>) Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> FindExecutor<R> sumAsync(LitePal litePal, String str) {
        pn1.g(litePal, "$this$sumAsync");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return LitePal.sumAsync((Class<?>) Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T> int update(LitePal litePal, ContentValues contentValues, long j) {
        pn1.g(litePal, "$this$update");
        pn1.g(contentValues, "values");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.update(Object.class, contentValues, j);
    }

    public static final /* synthetic */ <T> int updateAll(LitePal litePal, ContentValues contentValues, String... strArr) {
        pn1.g(litePal, "$this$updateAll");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.updateAll((Class<?>) Object.class, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final /* synthetic */ <T> UpdateOrDeleteExecutor updateAllAsync(LitePal litePal, ContentValues contentValues, String... strArr) {
        pn1.g(litePal, "$this$updateAllAsync");
        pn1.g(contentValues, "values");
        pn1.g(strArr, "conditions");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.updateAllAsync((Class<?>) Object.class, contentValues, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final /* synthetic */ <T> UpdateOrDeleteExecutor updateAsync(LitePal litePal, ContentValues contentValues, long j) {
        pn1.g(litePal, "$this$updateAsync");
        pn1.g(contentValues, "values");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.updateAsync(Object.class, contentValues, j);
    }

    public static final /* synthetic */ <T> T find(LitePal litePal, long j, boolean z) {
        pn1.g(litePal, "$this$find");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.find(Object.class, j, z);
    }

    public static final /* synthetic */ <T> List<T> findAll(LitePal litePal, boolean z, long... jArr) {
        pn1.g(litePal, "$this$findAll");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findAll(Object.class, z, Arrays.copyOf(jArr, jArr.length));
    }

    public static final /* synthetic */ <T> FindMultiExecutor<T> findAllAsync(LitePal litePal, boolean z, long... jArr) {
        pn1.g(litePal, "$this$findAllAsync");
        pn1.g(jArr, MemberChangeAttachment.TAG_ACCOUNTS);
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findAllAsync(Object.class, z, Arrays.copyOf(jArr, jArr.length));
    }

    public static final /* synthetic */ <T> T findAsync(LitePal litePal, long j, boolean z) {
        pn1.g(litePal, "$this$findAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.find(Object.class, j, z);
    }

    public static final /* synthetic */ <T> T findFirst(LitePal litePal, boolean z) {
        pn1.g(litePal, "$this$findFirst");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.findFirst(Object.class, z);
    }

    public static final /* synthetic */ <T> FindExecutor<T> findFirstAsync(LitePal litePal, boolean z) {
        pn1.g(litePal, "$this$findFirstAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findFirstAsync(Object.class, z);
    }

    public static final /* synthetic */ <T> T findLast(LitePal litePal, boolean z) {
        pn1.g(litePal, "$this$findLast");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) LitePal.findLast(Object.class, z);
    }

    public static final /* synthetic */ <T> FindExecutor<T> findLastAsync(LitePal litePal, boolean z) {
        pn1.g(litePal, "$this$findLastAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return LitePal.findLastAsync(Object.class, z);
    }

    public static final /* synthetic */ <R> R max(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$max");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) LitePal.max(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> FindExecutor<R> maxAsync(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$maxAsync");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return LitePal.maxAsync(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> R min(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$min");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) LitePal.min(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> FindExecutor<R> minAsync(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$minAsync");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return LitePal.minAsync(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> R sum(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$sum");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) LitePal.sum(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> FindExecutor<R> sumAsync(LitePal litePal, String str, String str2) {
        pn1.g(litePal, "$this$sumAsync");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return LitePal.sumAsync(str, str2, Object.class);
    }
}
