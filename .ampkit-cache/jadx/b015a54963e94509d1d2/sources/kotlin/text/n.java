package kotlin.text;

import defpackage.pn1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class n extends m {
    public static Double h(String str) {
        pn1.f(str, "<this>");
        try {
            if (g.f23506b.matches(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
