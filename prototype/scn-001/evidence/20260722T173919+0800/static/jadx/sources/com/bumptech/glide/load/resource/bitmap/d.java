package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.a;
import defpackage.ef;
import defpackage.g73;
import defpackage.hq0;
import defpackage.i12;
import defpackage.j73;
import defpackage.po2;
import defpackage.zn;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class d implements j73<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.bitmap.a f7889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ef f7890b;

    static class a implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclableBufferedInputStream f7891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final hq0 f7892b;

        a(RecyclableBufferedInputStream recyclableBufferedInputStream, hq0 hq0Var) {
            this.f7891a = recyclableBufferedInputStream;
            this.f7892b = hq0Var;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void a() {
            this.f7891a.h();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public void b(zn znVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionH = this.f7892b.h();
            if (iOExceptionH != null) {
                if (bitmap == null) {
                    throw iOExceptionH;
                }
                znVar.c(bitmap);
                throw iOExceptionH;
            }
        }
    }

    public d(com.bumptech.glide.load.resource.bitmap.a aVar, ef efVar) {
        this.f7889a = aVar;
        this.f7890b = efVar;
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull po2 po2Var) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f7890b);
            z = true;
        }
        hq0 hq0VarM = hq0.m(recyclableBufferedInputStream);
        try {
            return this.f7889a.f(new i12(hq0VarM), i, i2, po2Var, new a(recyclableBufferedInputStream, hq0VarM));
        } finally {
            hq0VarM.q();
            if (z) {
                recyclableBufferedInputStream.q();
            }
        }
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull po2 po2Var) {
        return this.f7889a.p(inputStream);
    }
}
