package com.google.common.cache;

import com.google.common.cache.LocalCache;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
interface d<K, V> {
    long getAccessTime();

    int getHash();

    @CheckForNull
    K getKey();

    @CheckForNull
    d<K, V> getNext();

    d<K, V> getNextInAccessQueue();

    d<K, V> getNextInWriteQueue();

    d<K, V> getPreviousInAccessQueue();

    d<K, V> getPreviousInWriteQueue();

    @CheckForNull
    LocalCache.s<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(d<K, V> dVar);

    void setNextInWriteQueue(d<K, V> dVar);

    void setPreviousInAccessQueue(d<K, V> dVar);

    void setPreviousInWriteQueue(d<K, V> dVar);

    void setValueReference(LocalCache.s<K, V> sVar);

    void setWriteTime(long j);
}
