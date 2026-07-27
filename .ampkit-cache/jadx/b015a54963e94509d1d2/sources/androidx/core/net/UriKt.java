package androidx.core.net;

import android.net.Uri;
import defpackage.pn1;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class UriKt {
    public static final File toFile(Uri uri) {
        pn1.f(uri, "<this>");
        if (!pn1.a(uri.getScheme(), "file")) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static final Uri toUri(String str) {
        pn1.f(str, "<this>");
        Uri uri = Uri.parse(str);
        pn1.e(uri, "parse(this)");
        return uri;
    }

    public static final Uri toUri(File file) {
        pn1.f(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        pn1.e(uriFromFile, "fromFile(this)");
        return uriFromFile;
    }
}
