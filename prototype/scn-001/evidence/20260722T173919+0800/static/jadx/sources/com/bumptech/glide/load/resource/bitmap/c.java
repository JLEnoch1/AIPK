package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import defpackage.ef;
import defpackage.er;
import defpackage.pz2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface c {

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f7880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f7881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ef f7882c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, ef efVar) {
            this.f7880a = byteBuffer;
            this.f7881b = list;
            this.f7882c = efVar;
        }

        private InputStream e() {
            return er.g(er.d(this.f7880a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        @Nullable
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() throws IOException {
            return com.bumptech.glide.load.a.c(this.f7881b, er.d(this.f7880a), this.f7882c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.getType(this.f7881b, er.d(this.f7880a));
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.c f7883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ef f7884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f7885c;

        b(InputStream inputStream, List<ImageHeaderParser> list, ef efVar) {
            this.f7884b = (ef) pz2.d(efVar);
            this.f7885c = (List) pz2.d(list);
            this.f7883a = new com.bumptech.glide.load.data.c(inputStream, efVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f7883a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
            this.f7883a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() throws IOException {
            return com.bumptech.glide.load.a.b(this.f7885c, this.f7883a.a(), this.f7884b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.getType(this.f7885c, this.f7883a.a(), this.f7884b);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.c$c, reason: collision with other inner class name */
    @RequiresApi(21)
    public static final class C0175c implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ef f7886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f7887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f7888c;

        C0175c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ef efVar) {
            this.f7886a = (ef) pz2.d(efVar);
            this.f7887b = (List) pz2.d(list);
            this.f7888c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f7888c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public int c() throws IOException {
            return com.bumptech.glide.load.a.a(this.f7887b, this.f7888c, this.f7886a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.c
        public ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.getType(this.f7887b, this.f7888c, this.f7886a);
        }
    }

    @Nullable
    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;
}
