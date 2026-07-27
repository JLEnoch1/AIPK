package com.facebook.cache.disk;

import defpackage.ug4;
import defpackage.xl;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public interface b {

    public interface a {
        String getId();

        long getSize();

        long getTimestamp();
    }

    /* JADX INFO: renamed from: com.facebook.cache.disk.b$b, reason: collision with other inner class name */
    public interface InterfaceC0406b {
        xl a(Object obj) throws IOException;

        void b(ug4 ug4Var, Object obj) throws IOException;

        boolean cleanUp();
    }

    void a();

    long b(a aVar) throws IOException;

    xl c(String str, Object obj) throws IOException;

    Collection<a> d() throws IOException;

    InterfaceC0406b insert(String str, Object obj) throws IOException;

    boolean isExternal();

    long remove(String str) throws IOException;
}
