package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.b0;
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
    */
    private static wu3 b(ImmutableSet<String> immutableSet) {
        byte b2;
        byte b3;
        String str = (String) b0.f(Sets.e(h, immutableSet), "outside");
        int iHashCode = str.hashCode();
        byte b4 = 0;
        byte b5 = 1;
        if (iHashCode != -1392885889) {
            if (iHashCode != -1106037339) {
                b2 = (iHashCode == 92734940 && str.equals("after")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("outside")) {
                b2 = 1;
            }
        } else if (str.equals("before")) {
            b2 = 2;
        }
        int i = b2 != 0 ? b2 != 1 ? 1 : -2 : 2;
        Sets.e eVarE = Sets.e(e, immutableSet);
        if (!eVarE.isEmpty()) {
            String str2 = (String) eVarE.iterator().next();
            int iHashCode2 = str2.hashCode();
            if (iHashCode2 != 3005871) {
                b5 = (iHashCode2 == 3387192 && str2.equals("none")) ? (byte) 0 : (byte) -1;
            } else if (!str2.equals("auto")) {
            }
            return new wu3(b5 == 0 ? 0 : -1, 0, i);
        }
        Sets.e eVarE2 = Sets.e(g, immutableSet);
        Sets.e eVarE3 = Sets.e(f, immutableSet);
        if (eVarE2.isEmpty() && eVarE3.isEmpty()) {
            return new wu3(-1, 0, i);
        }
        String str3 = (String) b0.f(eVarE2, "filled");
        int iHashCode3 = str3.hashCode();
        if (iHashCode3 != -1274499742) {
            b3 = (iHashCode3 == 3417674 && str3.equals("open")) ? (byte) 0 : (byte) -1;
        } else if (str3.equals("filled")) {
            b3 = 1;
        }
        int i2 = b3 != 0 ? 1 : 2;
        String str4 = (String) b0.f(eVarE3, "circle");
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1360216880) {
            if (iHashCode4 != -905816648) {
                if (iHashCode4 != 99657 || !str4.equals("dot")) {
                    b4 = -1;
                }
            } else if (str4.equals("sesame")) {
                b4 = 1;
            }
        } else if (str4.equals("circle")) {
            b4 = 2;
        }
        return new wu3(b4 != 0 ? b4 != 1 ? 1 : 3 : 2, i2, i);
    }
}
