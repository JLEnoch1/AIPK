package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class wu3 {
    private static final Pattern d = Pattern.compile("\\s+");
    private static final ImmutableSet<String> e = ImmutableSet.of("auto", "none");
    private static final ImmutableSet<String> f = ImmutableSet.of("dot", "sesame", "circle");
    private static final ImmutableSet<String> g = ImmutableSet.of("filled", "open");
    private static final ImmutableSet<String> h = ImmutableSet.of("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27561c;

    private wu3(int i, int i2, int i3) {
        this.f27559a = i;
        this.f27560b = i2;
        this.f27561c = i3;
    }

    @Nullable
    public static wu3 a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String strE = lf.e(str.trim());
        if (strE.isEmpty()) {
            return null;
        }
        return b(ImmutableSet.copyOf(TextUtils.split(strE, d)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static defpackage.wu3 b(com.google.common.collect.ImmutableSet<java.lang.String> r9) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu3.b(com.google.common.collect.ImmutableSet):wu3");
    }
}
