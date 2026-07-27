package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.tracing.Trace;
import com.bumptech.glide.b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import defpackage.ar;
import defpackage.br;
import defpackage.cr;
import defpackage.d80;
import defpackage.da1;
import defpackage.dl0;
import defpackage.dr;
import defpackage.ea1;
import defpackage.ef;
import defpackage.fa1;
import defpackage.ge1;
import defpackage.h73;
import defpackage.hq3;
import defpackage.ii0;
import defpackage.ir0;
import defpackage.j73;
import defpackage.ja1;
import defpackage.kn;
import defpackage.kv0;
import defpackage.l34;
import defpackage.l44;
import defpackage.l62;
import defpackage.l73;
import defpackage.ln;
import defpackage.m34;
import defpackage.m62;
import defpackage.mn;
import defpackage.n34;
import defpackage.nl1;
import defpackage.nn;
import defpackage.o73;
import defpackage.p62;
import defpackage.qa1;
import defpackage.qb2;
import defpackage.qv0;
import defpackage.r73;
import defpackage.ra1;
import defpackage.rp3;
import defpackage.s44;
import defpackage.sf;
import defpackage.ta1;
import defpackage.tm;
import defpackage.tp3;
import defpackage.v44;
import defpackage.vq;
import defpackage.w8;
import defpackage.x23;
import defpackage.xq;
import defpackage.yd;
import defpackage.zn;
import defpackage.zp2;
import defpackage.zq;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class e {

    class a implements ra1.b<Registry> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bumptech.glide.a f7737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f7738c;
        final /* synthetic */ yd d;

        a(com.bumptech.glide.a aVar, List list, yd ydVar) {
            this.f7737b = aVar;
            this.f7738c = list;
            this.d = ydVar;
        }

        @Override // ra1.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f7736a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.f7736a = true;
            try {
                return e.a(this.f7737b, this.f7738c, this.d);
            } finally {
                this.f7736a = false;
                Trace.endSection();
            }
        }
    }

    static Registry a(com.bumptech.glide.a aVar, List<qa1> list, @Nullable yd ydVar) {
        zn znVarG = aVar.g();
        ef efVarF = aVar.f();
        Context applicationContext = aVar.i().getApplicationContext();
        d dVarG = aVar.i().g();
        Registry registry = new Registry();
        b(applicationContext, registry, znVarG, efVarF, dVarG);
        c(applicationContext, aVar, registry, list, ydVar);
        return registry;
    }

    private static void b(Context context, Registry registry, zn znVar, ef efVar, d dVar) {
        j73 xqVar;
        j73 dVar2;
        Registry registry2;
        Object obj;
        registry.o(new DefaultImageHeaderParser());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            registry.o(new ir0());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listG = registry.g();
        cr crVar = new cr(context, listG, znVar, efVar);
        j73<ParcelFileDescriptor, Bitmap> j73VarM = VideoDecoder.m(znVar);
        com.bumptech.glide.load.resource.bitmap.a aVar = new com.bumptech.glide.load.resource.bitmap.a(registry.g(), resources.getDisplayMetrics(), znVar, efVar);
        if (i < 28 || !dVar.a(b.C0167b.class)) {
            xqVar = new xq(aVar);
            dVar2 = new com.bumptech.glide.load.resource.bitmap.d(aVar, efVar);
        } else {
            dVar2 = new nl1();
            xqVar = new zq();
        }
        if (i >= 28) {
            registry.e("Animation", InputStream.class, Drawable.class, w8.f(listG, efVar));
            registry.e("Animation", ByteBuffer.class, Drawable.class, w8.a(listG, efVar));
        }
        l73 l73Var = new l73(context);
        nn nnVar = new nn(efVar);
        tm tmVar = new tm();
        ea1 ea1Var = new ea1();
        ContentResolver contentResolver = context.getContentResolver();
        registry.a(ByteBuffer.class, new ar()).a(InputStream.class, new rp3(efVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, xqVar).e("Bitmap", InputStream.class, Bitmap.class, dVar2);
        if (ParcelFileDescriptorRewinder.c()) {
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new zp2(aVar));
        }
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, j73VarM).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(znVar)).c(Bitmap.class, Bitmap.class, n34.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new l34()).b(Bitmap.class, nnVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new kn(resources, xqVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new kn(resources, dVar2)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new kn(resources, j73VarM)).b(BitmapDrawable.class, new ln(znVar, nnVar)).e("Animation", InputStream.class, GifDrawable.class, new tp3(listG, crVar, efVar)).e("Animation", ByteBuffer.class, GifDrawable.class, crVar).b(GifDrawable.class, new fa1()).c(da1.class, da1.class, n34.a.a()).e("Bitmap", da1.class, Bitmap.class, new ja1(znVar)).d(Uri.class, Drawable.class, l73Var).d(Uri.class, Bitmap.class, new h73(l73Var, znVar)).p(new dr.a()).c(File.class, ByteBuffer.class, new br.b()).c(File.class, InputStream.class, new qv0.e()).d(File.class, File.class, new kv0()).c(File.class, ParcelFileDescriptor.class, new qv0.b()).c(File.class, File.class, n34.a.a()).p(new c.a(efVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry2 = registry;
            obj = AssetFileDescriptor.class;
            registry2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
            obj = AssetFileDescriptor.class;
        }
        qb2<Integer, InputStream> qb2VarG = ii0.g(context);
        qb2<Integer, AssetFileDescriptor> qb2VarC = ii0.c(context);
        qb2<Integer, Drawable> qb2VarE = ii0.e(context);
        Class cls = Integer.TYPE;
        registry2.c(cls, InputStream.class, qb2VarG).c(Integer.class, InputStream.class, qb2VarG).c(cls, obj, qb2VarC).c(Integer.class, obj, qb2VarC).c(cls, Drawable.class, qb2VarE).c(Integer.class, Drawable.class, qb2VarE).c(Uri.class, InputStream.class, r73.f(context)).c(Uri.class, obj, r73.e(context));
        o73.c cVar = new o73.c(resources);
        o73.a aVar2 = new o73.a(resources);
        o73.b bVar = new o73.b(resources);
        registry2.c(Integer.class, Uri.class, cVar).c(cls, Uri.class, cVar).c(Integer.class, obj, aVar2).c(cls, obj, aVar2).c(Integer.class, InputStream.class, bVar).c(cls, InputStream.class, bVar);
        registry2.c(String.class, InputStream.class, new d80.c()).c(Uri.class, InputStream.class, new d80.c()).c(String.class, InputStream.class, new hq3.c()).c(String.class, ParcelFileDescriptor.class, new hq3.b()).c(String.class, obj, new hq3.a()).c(Uri.class, InputStream.class, new sf.c(context.getAssets())).c(Uri.class, obj, new sf.b(context.getAssets())).c(Uri.class, InputStream.class, new m62.a(context)).c(Uri.class, InputStream.class, new p62.a(context));
        if (i >= 29) {
            registry2.c(Uri.class, InputStream.class, new x23.c(context));
            registry2.c(Uri.class, ParcelFileDescriptor.class, new x23.b(context));
        }
        registry2.c(Uri.class, InputStream.class, new l44.d(contentResolver)).c(Uri.class, ParcelFileDescriptor.class, new l44.b(contentResolver)).c(Uri.class, obj, new l44.a(contentResolver)).c(Uri.class, InputStream.class, new v44.a()).c(URL.class, InputStream.class, new s44.a()).c(Uri.class, File.class, new l62.a(context)).c(ta1.class, InputStream.class, new ge1.a()).c(byte[].class, ByteBuffer.class, new vq.a()).c(byte[].class, InputStream.class, new vq.d()).c(Uri.class, Uri.class, n34.a.a()).c(Drawable.class, Drawable.class, n34.a.a()).d(Drawable.class, Drawable.class, new m34()).q(Bitmap.class, BitmapDrawable.class, new mn(resources)).q(Bitmap.class, byte[].class, tmVar).q(Drawable.class, byte[].class, new dl0(znVar, tmVar, ea1Var)).q(GifDrawable.class, byte[].class, ea1Var);
        if (i >= 23) {
            j73<ByteBuffer, Bitmap> j73VarD = VideoDecoder.d(znVar);
            registry2.d(ByteBuffer.class, Bitmap.class, j73VarD);
            registry2.d(ByteBuffer.class, BitmapDrawable.class, new kn(resources, j73VarD));
        }
    }

    private static void c(Context context, com.bumptech.glide.a aVar, Registry registry, List<qa1> list, @Nullable yd ydVar) {
        for (qa1 qa1Var : list) {
            try {
                qa1Var.b(context, aVar, registry);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + qa1Var.getClass().getName(), e);
            }
        }
        if (ydVar != null) {
            ydVar.a(context, aVar, registry);
        }
    }

    static ra1.b<Registry> d(com.bumptech.glide.a aVar, List<qa1> list, @Nullable yd ydVar) {
        return new a(aVar, list, ydVar);
    }
}
