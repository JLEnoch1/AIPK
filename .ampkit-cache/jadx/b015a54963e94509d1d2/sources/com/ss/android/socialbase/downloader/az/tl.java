package com.ss.android.socialbase.downloader.az;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class tl<K, T> extends LinkedHashMap<K, T> {
    private int j;

    public tl() {
        this(4, 4);
    }

    public void j(int i) {
        this.j = i;
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, T> entry) {
        return size() > this.j;
    }

    public tl(int i, int i2) {
        this(i, i2, true);
    }

    public tl(int i, int i2, boolean z) {
        super(i, 0.75f, z);
        j(i2);
    }
}
