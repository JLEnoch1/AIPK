package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.pb2;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r73<DataT> implements pb2<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pb2<Integer, DataT> f25825b;

    private static final class a implements qb2<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25826a;

        a(Context context) {
            this.f25826a = context;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, AssetFileDescriptor> c(@NonNull wc2 wc2Var) {
            return new r73(this.f25826a, wc2Var.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    private static final class b implements qb2<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f25827a;

        b(Context context) {
            this.f25827a = context;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Uri, InputStream> c(@NonNull wc2 wc2Var) {
            return new r73(this.f25827a, wc2Var.d(Integer.class, InputStream.class));
        }
    }

    r73(Context context, pb2<Integer, DataT> pb2Var) {
        this.f25824a = context.getApplicationContext();
        this.f25825b = pb2Var;
    }

    public static qb2<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static qb2<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    @Nullable
    private pb2.a<DataT> g(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.f25825b.b(Integer.valueOf(i3), i, i2, po2Var);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    @Nullable
    private pb2.a<DataT> h(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f25824a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f25824a.getPackageName());
        if (identifier != 0) {
            return this.f25825b.b(Integer.valueOf(identifier), i, i2, po2Var);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // defpackage.pb2
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<DataT> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i, i2, po2Var);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i, i2, po2Var);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f25824a.getPackageName().equals(uri.getAuthority());
    }
}
