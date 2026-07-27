package p2;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.q;
import java.util.Locale;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f12831a;

    public a(Resources resources) {
        this.f12831a = (Resources) com.google.android.exoplayer2.util.a.e(resources);
    }

    private String b(s0 s0Var) {
        Resources resources;
        int i6;
        int i7 = s0Var.A;
        if (i7 == -1 || i7 < 1) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (i7 == 1) {
            resources = this.f12831a;
            i6 = c.f12835c;
        } else if (i7 == 2) {
            resources = this.f12831a;
            i6 = c.f12843k;
        } else if (i7 == 6 || i7 == 7) {
            resources = this.f12831a;
            i6 = c.f12845m;
        } else if (i7 != 8) {
            resources = this.f12831a;
            i6 = c.f12844l;
        } else {
            resources = this.f12831a;
            i6 = c.f12846n;
        }
        return resources.getString(i6);
    }

    private String c(s0 s0Var) {
        int i6 = s0Var.f4180h;
        return i6 == -1 ? HttpUrl.FRAGMENT_ENCODE_SET : this.f12831a.getString(c.f12834b, Float.valueOf(i6 / 1000000.0f));
    }

    private String d(s0 s0Var) {
        return TextUtils.isEmpty(s0Var.f4174b) ? HttpUrl.FRAGMENT_ENCODE_SET : s0Var.f4174b;
    }

    private String e(s0 s0Var) {
        String strJ = j(f(s0Var), h(s0Var));
        return TextUtils.isEmpty(strJ) ? d(s0Var) : strJ;
    }

    private String f(s0 s0Var) {
        String str = s0Var.f4175c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return (com.google.android.exoplayer2.util.s0.f4801a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    private String g(s0 s0Var) {
        int i6 = s0Var.f4189s;
        int i7 = s0Var.f4190t;
        return (i6 == -1 || i7 == -1) ? HttpUrl.FRAGMENT_ENCODE_SET : this.f12831a.getString(c.f12836d, Integer.valueOf(i6), Integer.valueOf(i7));
    }

    private String h(s0 s0Var) {
        String string = (s0Var.f4177e & 2) != 0 ? this.f12831a.getString(c.f12837e) : HttpUrl.FRAGMENT_ENCODE_SET;
        if ((s0Var.f4177e & 4) != 0) {
            string = j(string, this.f12831a.getString(c.f12840h));
        }
        if ((s0Var.f4177e & 8) != 0) {
            string = j(string, this.f12831a.getString(c.f12839g));
        }
        return (s0Var.f4177e & 1088) != 0 ? j(string, this.f12831a.getString(c.f12838f)) : string;
    }

    private static int i(s0 s0Var) {
        int iJ = q.j(s0Var.f4184n);
        if (iJ != -1) {
            return iJ;
        }
        if (q.m(s0Var.f4181k) != null) {
            return 2;
        }
        if (q.b(s0Var.f4181k) != null) {
            return 1;
        }
        if (s0Var.f4189s == -1 && s0Var.f4190t == -1) {
            return (s0Var.A == -1 && s0Var.B == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = HttpUrl.FRAGMENT_ENCODE_SET;
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f12831a.getString(c.f12833a, string, str);
            }
        }
        return string;
    }

    @Override // p2.e
    public String a(s0 s0Var) {
        int i6 = i(s0Var);
        String strJ = i6 == 2 ? j(h(s0Var), g(s0Var), c(s0Var)) : i6 == 1 ? j(e(s0Var), b(s0Var), c(s0Var)) : e(s0Var);
        return strJ.length() == 0 ? this.f12831a.getString(c.f12847o) : strJ;
    }
}
