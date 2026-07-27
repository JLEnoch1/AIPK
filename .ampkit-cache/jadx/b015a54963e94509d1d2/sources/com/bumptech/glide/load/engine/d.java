package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.mi0;
import defpackage.no0;
import defpackage.po2;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class d<DataType> implements mi0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final no0<DataType> f7796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f7797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final po2 f7798c;

    d(no0<DataType> no0Var, DataType datatype, po2 po2Var) {
        this.f7796a = no0Var;
        this.f7797b = datatype;
        this.f7798c = po2Var;
    }

    @Override // mi0.b
    public boolean a(@NonNull File file) {
        return this.f7796a.a(this.f7797b, file, this.f7798c);
    }
}
