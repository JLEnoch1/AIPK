package defpackage;

import android.webkit.MimeTypeMap;
import com.facebook.common.internal.ImmutableMap;
import com.luck.picture.lib.compress.Checker;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class db2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MimeTypeMap f20079a = MimeTypeMap.getSingleton();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f20080b = ImmutableMap.of("image/heif", "heif", Checker.MIME_TYPE_HEIC, "heic");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, String> f20081c = ImmutableMap.of("heif", "image/heif", "heic", Checker.MIME_TYPE_HEIC);

    public static String a(String str) {
        String str2 = f20081c.get(str);
        return str2 != null ? str2 : f20079a.getMimeTypeFromExtension(str);
    }
}
