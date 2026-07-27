package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.pb2;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class o73<Data> implements pb2<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pb2<Uri, Data> f24751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f24752b;

    public static final class a implements qb2<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f24753a;

        public a(Resources resources) {
            this.f24753a = resources;
        }

        @Override // defpackage.qb2
        public pb2<Integer, AssetFileDescriptor> c(wc2 wc2Var) {
            return new o73(this.f24753a, wc2Var.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements qb2<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f24754a;

        public b(Resources resources) {
            this.f24754a = resources;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Integer, InputStream> c(wc2 wc2Var) {
            return new o73(this.f24754a, wc2Var.d(Uri.class, InputStream.class));
        }
    }

    public static class c implements qb2<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f24755a;

        public c(Resources resources) {
            this.f24755a = resources;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Integer, Uri> c(wc2 wc2Var) {
            return new o73(this.f24755a, n34.c());
        }
    }

    public o73(Resources resources, pb2<Uri, Data> pb2Var) {
        this.f24752b = resources;
        this.f24751a = pb2Var;
    }

    @Nullable
    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f24752b.getResourcePackageName(num.intValue()) + '/' + this.f24752b.getResourceTypeName(num.intValue()) + '/' + this.f24752b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull Integer num, int i, int i2, @NonNull po2 po2Var) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f24751a.b(uriD, i, i2, po2Var);
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
