package com.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes2.dex */
public interface ECLookupTable {
    int getSize();

    ECPoint lookup(int i);
}
