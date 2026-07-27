package defpackage;

import java.io.File;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class uw0 extends tw0 {
    public static String e(File file) {
        pn1.f(file, "<this>");
        String name = file.getName();
        pn1.e(name, "name");
        return StringsKt__StringsKt.u0(name, '.', "");
    }

    public static String f(File file) {
        pn1.f(file, "<this>");
        String name = file.getName();
        pn1.e(name, "name");
        return StringsKt__StringsKt.B0(name, ".", null, 2, null);
    }
}
