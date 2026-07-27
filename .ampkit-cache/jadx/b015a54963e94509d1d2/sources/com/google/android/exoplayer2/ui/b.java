package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.v0;
import defpackage.az3;
import defpackage.eb2;
import defpackage.mf;
import defpackage.p54;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class b implements az3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f10106a;

    public b(Resources resources) {
        this.f10106a = (Resources) mf.e(resources);
    }

    private String b(v0 v0Var) {
        int i = v0Var.y;
        return (i == -1 || i < 1) ? "" : i != 1 ? i != 2 ? (i == 6 || i == 7) ? this.f10106a.getString(R.string.exo_track_surround_5_point_1) : i != 8 ? this.f10106a.getString(R.string.exo_track_surround) : this.f10106a.getString(R.string.exo_track_surround_7_point_1) : this.f10106a.getString(R.string.exo_track_stereo) : this.f10106a.getString(R.string.exo_track_mono);
    }

    private String c(v0 v0Var) {
        int i = v0Var.h;
        return i == -1 ? "" : this.f10106a.getString(R.string.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    private String d(v0 v0Var) {
        return TextUtils.isEmpty(v0Var.f10200b) ? "" : v0Var.f10200b;
    }

    private String e(v0 v0Var) {
        String strJ = j(f(v0Var), h(v0Var));
        return TextUtils.isEmpty(strJ) ? d(v0Var) : strJ;
    }

    private String f(v0 v0Var) {
        String str = v0Var.f10201c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = p54.f25124a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeR = p54.R();
        String displayName = localeForLanguageTag.getDisplayName(localeR);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            String strValueOf = String.valueOf(displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeR));
            String strValueOf2 = String.valueOf(displayName.substring(iOffsetByCodePoints));
            displayName = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        } catch (IndexOutOfBoundsException unused) {
        }
        return displayName;
    }

    private String g(v0 v0Var) {
        int i = v0Var.q;
        int i2 = v0Var.r;
        return (i == -1 || i2 == -1) ? "" : this.f10106a.getString(R.string.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    private String h(v0 v0Var) {
        String string = (v0Var.e & 2) != 0 ? this.f10106a.getString(R.string.exo_track_role_alternate) : "";
        if ((v0Var.e & 4) != 0) {
            string = j(string, this.f10106a.getString(R.string.exo_track_role_supplementary));
        }
        if ((v0Var.e & 8) != 0) {
            string = j(string, this.f10106a.getString(R.string.exo_track_role_commentary));
        }
        return (v0Var.e & 1088) != 0 ? j(string, this.f10106a.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    private static int i(v0 v0Var) {
        int iK = eb2.k(v0Var.l);
        if (iK != -1) {
            return iK;
        }
        if (eb2.n(v0Var.i) != null) {
            return 2;
        }
        if (eb2.c(v0Var.i) != null) {
            return 1;
        }
        if (v0Var.q == -1 && v0Var.r == -1) {
            return (v0Var.y == -1 && v0Var.z == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f10106a.getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // defpackage.az3
    public String a(v0 v0Var) {
        int i = i(v0Var);
        String strJ = i == 2 ? j(h(v0Var), g(v0Var), c(v0Var)) : i == 1 ? j(e(v0Var), b(v0Var), c(v0Var)) : e(v0Var);
        return strJ.length() == 0 ? this.f10106a.getString(R.string.exo_track_unknown) : strJ;
    }
}
