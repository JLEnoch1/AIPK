package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends i {

    private final class b extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f9139a;

        private final class a extends i.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f9141a;

            private a() {
            }

            @Override // com.facebook.soloader.i.e
            public boolean h() {
                return this.f9141a < b.this.f9139a.length;
            }

            @Override // com.facebook.soloader.i.e
            public i.d q() throws IOException {
                c[] cVarArr = b.this.f9139a;
                int i = this.f9141a;
                this.f9141a = i + 1;
                c cVar = cVarArr[i];
                FileInputStream fileInputStream = new FileInputStream(cVar.f9143c);
                try {
                    return new i.d(cVar, fileInputStream);
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
        
            throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + "]");
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        b(com.facebook.soloader.i r19) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.d.b.<init>(com.facebook.soloader.d, com.facebook.soloader.i):void");
        }

        @Override // com.facebook.soloader.i.f
        protected i.c h() throws IOException {
            return new i.c(this.f9139a);
        }

        @Override // com.facebook.soloader.i.f
        protected i.e q() throws IOException {
            return new a();
        }
    }

    private static final class c extends i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final File f9143c;

        c(String str, String str2, File file) {
            super(str, str2);
            this.f9143c = file;
        }
    }

    public d(Context context, String str) {
        super(context, str);
    }

    @Override // com.facebook.soloader.i
    protected i.f l() throws IOException {
        return new b(this);
    }
}
