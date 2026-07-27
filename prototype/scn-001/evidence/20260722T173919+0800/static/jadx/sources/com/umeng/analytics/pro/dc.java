package com.umeng.analytics.pro;

import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.dj;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public interface dc<T extends dc<?, ?>, F extends dj> extends Serializable {
    void clear();

    dc<T, F> deepCopy();

    F fieldForId(int i);

    void read(eb ebVar) throws di;

    void write(eb ebVar) throws di;
}
