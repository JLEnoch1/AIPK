package com.efs.sdk.base.core.cache;

import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Byte, d> f8229a = new ConcurrentHashMap<>();

    @Nullable
    final d a(byte b2) {
        if (!this.f8229a.containsKey(Byte.valueOf(b2))) {
            if (b2 == 1) {
                this.f8229a.putIfAbsent(Byte.valueOf(b2), new e());
            } else if (b2 != 2) {
                Log.w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b2)));
            } else {
                this.f8229a.putIfAbsent(Byte.valueOf(b2), new c());
            }
        }
        return this.f8229a.get(Byte.valueOf(b2));
    }
}
