package defpackage;

import android.content.ContentUris;
import android.net.Uri;
import android.provider.MediaStore;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class o62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o62 f24744a = new o62();

    private o62() {
    }

    public final int a(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 3;
    }

    public final Uri b(int i) {
        if (i == 1) {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            pn1.e(uri, "EXTERNAL_CONTENT_URI");
            return uri;
        }
        if (i == 2) {
            Uri uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            pn1.e(uri2, "EXTERNAL_CONTENT_URI");
            return uri2;
        }
        if (i != 3) {
            return IDBUtils.f9182a.a();
        }
        Uri uri3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        pn1.e(uri3, "EXTERNAL_CONTENT_URI");
        return uri3;
    }

    public final Uri c(long j, int i) {
        Uri uriWithAppendedId = ContentUris.withAppendedId(b(i), j);
        pn1.e(uriWithAppendedId, "withAppendedId(getInsertUri(mediaType), id)");
        return uriWithAppendedId;
    }
}
