package freemarker.core;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.bt;
import defpackage.dj4;
import defpackage.iq3;
import defpackage.oc2;
import defpackage.rz1;
import freemarker.template.TemplateModelException;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes5.dex */
final class n7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final rz1 f21135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f21136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f21137c;
    private static int d;
    private static final oc2 e;
    static final long f;
    static final long g;
    static final long h;
    static final long i;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21140c;

        public a(String str, int i) {
            this.f21138a = str;
            this.f21139b = i;
            this.f21140c = str.hashCode() + (i * 31);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f21139b == this.f21139b && aVar.f21138a.equals(this.f21138a);
        }

        public int hashCode() {
            return this.f21140c;
        }
    }

    static {
        rz1 rz1VarJ = rz1.j("freemarker.runtime");
        f21135a = rz1VarJ;
        f21136b = rz1VarJ.s();
        f21137c = new Object();
        e = new oc2(50, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS);
        f = d(2);
        g = d(8);
        h = d(4);
        i = d(32);
    }

    static void a(String str, long j) throws _TemplateModelException {
        b(str, j, false);
    }

    static void b(String str, long j, boolean z) throws _TemplateModelException {
        String str2;
        if (z || f21136b) {
            if ((g & j) != 0) {
                str2 = "m";
            } else if ((i & j) != 0) {
                str2 = "s";
            } else if ((j & h) == 0) {
                return;
            } else {
                str2 = bt.aD;
            }
            Object[] objArr = {"?", str, " doesn't support the \"", str2, "\" flag without the \"r\" flag."};
            if (z) {
                throw new _TemplateModelException(objArr);
            }
            e(new j8(objArr).toString());
        }
    }

    static Pattern c(String str, int i2) throws TemplateModelException {
        Pattern pattern;
        a aVar = new a(str, i2);
        oc2 oc2Var = e;
        synchronized (oc2Var) {
            pattern = (Pattern) oc2Var.get(aVar);
        }
        if (pattern != null) {
            return pattern;
        }
        try {
            Pattern patternCompile = Pattern.compile(str, i2);
            synchronized (oc2Var) {
                oc2Var.put(aVar, patternCompile);
            }
            return patternCompile;
        } catch (PatternSyntaxException e2) {
            throw new _TemplateModelException(e2, "Malformed regular expression: ", new dj4(e2));
        }
    }

    private static long d(int i2) {
        return ((long) i2) & 65535;
    }

    static void e(String str) {
        if (f21136b) {
            synchronized (f21137c) {
                int i2 = d;
                if (i2 >= 25) {
                    f21136b = false;
                    return;
                }
                d = i2 + 1;
                String str2 = str + " This will be an error in some later FreeMarker version!";
                if (i2 + 1 == 25) {
                    str2 = str2 + " [Will not log more regular expression flag problems until restart!]";
                }
                f21135a.y(str2);
            }
        }
    }

    static long f(String str) {
        long j;
        long j2 = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == 'c') {
                j = h;
            } else if (cCharAt == 'f') {
                j = 8589934592L;
            } else if (cCharAt == 'i') {
                j = f;
            } else if (cCharAt == 'm') {
                j = g;
            } else if (cCharAt == 'r') {
                j = 4294967296L;
            } else if (cCharAt != 's') {
                if (f21136b) {
                    e("Unrecognized regular expression flag: " + iq3.G(String.valueOf(cCharAt)) + ".");
                }
            } else {
                j = i;
            }
            j2 |= j;
        }
        return j2;
    }
}
