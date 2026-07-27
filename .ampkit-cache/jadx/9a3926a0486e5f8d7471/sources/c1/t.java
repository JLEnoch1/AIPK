package c1;

import com.google.android.exoplayer2.util.s0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f3367c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3368a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3369b = -1;

    private boolean b(String str) {
        Matcher matcher = f3367c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i6 = Integer.parseInt((String) s0.j(matcher.group(1)), 16);
            int i7 = Integer.parseInt((String) s0.j(matcher.group(2)), 16);
            if (i6 <= 0 && i7 <= 0) {
                return false;
            }
            this.f3368a = i6;
            this.f3369b = i7;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f3368a == -1 || this.f3369b == -1) ? false : true;
    }

    public boolean c(n1.a aVar) {
        for (int i6 = 0; i6 < aVar.h(); i6++) {
            a.b bVarG = aVar.g(i6);
            if (bVarG instanceof s1.e) {
                s1.e eVar = (s1.e) bVarG;
                if ("iTunSMPB".equals(eVar.f13408c) && b(eVar.f13409d)) {
                    return true;
                }
            } else if (bVarG instanceof s1.j) {
                s1.j jVar = (s1.j) bVarG;
                if ("com.apple.iTunes".equals(jVar.f13420b) && "iTunSMPB".equals(jVar.f13421c) && b(jVar.f13422d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean d(int i6) {
        int i7 = i6 >> 12;
        int i8 = i6 & 4095;
        if (i7 <= 0 && i8 <= 0) {
            return false;
        }
        this.f3368a = i7;
        this.f3369b = i8;
        return true;
    }
}
