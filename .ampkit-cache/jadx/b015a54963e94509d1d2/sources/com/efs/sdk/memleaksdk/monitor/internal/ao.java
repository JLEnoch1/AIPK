package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class ao implements an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8459a;

    public static final class a implements bu {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FileChannel f8460a;

        a(FileChannel fileChannel) {
            this.f8460a = fileChannel;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.bu
        public long a(l lVar, long j, long j2) {
            pn1.f(lVar, "sink");
            return this.f8460a.transferTo(j, j2, lVar);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f8460a.close();
        }
    }

    public ao(File file) {
        pn1.f(file, "file");
        this.f8459a = file;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ca
    public n a() {
        n nVarA = p.a(p.a(new FileInputStream(this.f8459a)));
        pn1.e(nVarA, "Okio.buffer(\n    Okio.source(file.inputStream()))");
        return nVarA;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.bv
    public bu b() {
        return new a(new FileInputStream(this.f8459a).getChannel());
    }
}
