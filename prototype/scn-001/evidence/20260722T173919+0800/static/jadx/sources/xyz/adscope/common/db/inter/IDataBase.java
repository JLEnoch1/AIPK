package xyz.adscope.common.db.inter;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IDataBase<T> {
    int delete(T t);

    Long insert(T t);

    List<T> query(T t);

    List<T> query(T t, String str, String str2);

    int update(T t, T t2);
}
