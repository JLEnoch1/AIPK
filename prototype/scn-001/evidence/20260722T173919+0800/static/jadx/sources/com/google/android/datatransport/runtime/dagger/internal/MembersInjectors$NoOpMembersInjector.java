package com.google.android.datatransport.runtime.dagger.internal;

import defpackage.lz2;

/* JADX INFO: loaded from: classes3.dex */
enum MembersInjectors$NoOpMembersInjector {
    INSTANCE;

    public void injectMembers(Object obj) {
        lz2.c(obj, "Cannot inject members into a null reference");
    }
}
