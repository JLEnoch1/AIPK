package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import defpackage.ct1;
import defpackage.q70;

/* JADX INFO: loaded from: classes2.dex */
interface e {

    public interface a {
        void a(ct1 ct1Var, @Nullable Object obj, q70<?> q70Var, DataSource dataSource, ct1 ct1Var2);

        void c(ct1 ct1Var, Exception exc, q70<?> q70Var, DataSource dataSource);

        void e();
    }

    boolean b();

    void cancel();
}
