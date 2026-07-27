package defpackage;

import com.facebook.common.internal.ImmutableMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class r62 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, String> f25816a = ImmutableMap.of("mkv", "video/x-matroska", "glb", "model/gltf-binary");

    @Nullable
    private static String a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0 || iLastIndexOf == str.length() - 1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    @Nullable
    public static String b(String str) {
        String strA = a(str);
        if (strA == null) {
            return null;
        }
        String lowerCase = strA.toLowerCase(Locale.US);
        String strA2 = db2.a(lowerCase);
        return strA2 == null ? f25816a.get(lowerCase) : strA2;
    }

    public static boolean c(@Nullable String str) {
        return str != null && str.startsWith("video/");
    }
}
