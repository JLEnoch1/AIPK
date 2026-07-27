package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends y {
    public static String w0(String str, int i6) {
        kotlin.jvm.internal.l.d(str, "<this>");
        if (i6 >= 0) {
            String strSubstring = str.substring(0, r4.f.c(i6, str.length()));
            kotlin.jvm.internal.l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }
}
