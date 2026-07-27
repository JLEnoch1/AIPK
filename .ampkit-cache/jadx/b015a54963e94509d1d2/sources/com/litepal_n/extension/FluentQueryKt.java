package com.litepal_n.extension;

import androidx.exifinterface.media.ExifInterface;
import com.litepal_n.FluentQuery;
import com.litepal_n.crud.async.FindExecutor;
import com.litepal_n.crud.async.FindMultiExecutor;
import defpackage.pn1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class FluentQueryKt {
    public static final /* synthetic */ <T> double average(FluentQuery fluentQuery, String str) {
        pn1.g(fluentQuery, "$this$average");
        pn1.g(str, "column");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return fluentQuery.average(Object.class, str);
    }

    public static final /* synthetic */ <T> int count(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$count");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return fluentQuery.count(Object.class);
    }

    public static final /* synthetic */ <T> List<T> find(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$find");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        List<T> listFind = fluentQuery.find(Object.class);
        pn1.b(listFind, "find(T::class.java)");
        return listFind;
    }

    public static final /* synthetic */ <T> FindMultiExecutor<T> findAsync(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$findAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return fluentQuery.findAsync(Object.class);
    }

    public static final /* synthetic */ <T> T findFirst(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$findFirst");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) fluentQuery.findFirst(Object.class);
    }

    public static final /* synthetic */ <T> FindExecutor<T> findFirstAsync(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$findFirstAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        FindExecutor<T> findExecutorFindFirstAsync = fluentQuery.findFirstAsync(Object.class);
        pn1.b(findExecutorFindFirstAsync, "findFirstAsync(T::class.java)");
        return findExecutorFindFirstAsync;
    }

    public static final /* synthetic */ <T> T findLast(FluentQuery fluentQuery) {
        pn1.g(fluentQuery, "$this$findLast");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) fluentQuery.findLast(Object.class);
    }

    public static final /* synthetic */ <T, R> R max(FluentQuery fluentQuery, String str) {
        pn1.g(fluentQuery, "$this$max");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) fluentQuery.max(Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> R min(FluentQuery fluentQuery, String str) {
        pn1.g(fluentQuery, "$this$min");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) fluentQuery.min(Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T, R> R sum(FluentQuery fluentQuery, String str) {
        pn1.g(fluentQuery, "$this$sum");
        pn1.g(str, "columnName");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        pn1.l(4, "R");
        return (R) fluentQuery.sum(Object.class, str, Object.class);
    }

    public static final /* synthetic */ <T> List<T> find(FluentQuery fluentQuery, boolean z) {
        pn1.g(fluentQuery, "$this$find");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        List<T> listFind = fluentQuery.find(Object.class, z);
        pn1.b(listFind, "find(T::class.java, isEager)");
        return listFind;
    }

    public static final /* synthetic */ <T> FindMultiExecutor<T> findAsync(FluentQuery fluentQuery, boolean z) {
        pn1.g(fluentQuery, "$this$findAsync");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return fluentQuery.findAsync(Object.class, z);
    }

    public static final /* synthetic */ <T> T findFirst(FluentQuery fluentQuery, boolean z) {
        pn1.g(fluentQuery, "$this$findFirst");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) fluentQuery.findFirst(Object.class, z);
    }

    public static final /* synthetic */ <T> T findLast(FluentQuery fluentQuery, boolean z) {
        pn1.g(fluentQuery, "$this$findLast");
        pn1.l(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) fluentQuery.findLast(Object.class, z);
    }

    public static final /* synthetic */ <R> R max(FluentQuery fluentQuery, String str, String str2) {
        pn1.g(fluentQuery, "$this$max");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) fluentQuery.max(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> R min(FluentQuery fluentQuery, String str, String str2) {
        pn1.g(fluentQuery, "$this$min");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) fluentQuery.min(str, str2, Object.class);
    }

    public static final /* synthetic */ <R> R sum(FluentQuery fluentQuery, String str, String str2) {
        pn1.g(fluentQuery, "$this$sum");
        pn1.g(str, "tableName");
        pn1.g(str2, "columnName");
        pn1.l(4, "R");
        return (R) fluentQuery.sum(str, str2, Object.class);
    }
}
