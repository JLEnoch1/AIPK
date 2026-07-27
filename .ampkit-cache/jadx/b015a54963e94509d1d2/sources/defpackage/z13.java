package defpackage;

import java.util.ArrayList;
import java.util.Properties;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class z13 {
    public static y13 a() {
        Properties propertiesA;
        Properties propertiesA2;
        zr3 zr3Var = new zr3();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new as3());
        arrayList.add(new fp0());
        String property = System.getProperty("sentry.properties.file");
        if (property != null && (propertiesA2 = new vw0(property, zr3Var).a()) != null) {
            arrayList.add(new zl3(propertiesA2));
        }
        String str = System.getenv("SENTRY_PROPERTIES_FILE");
        if (str != null && (propertiesA = new vw0(str, zr3Var).a()) != null) {
            arrayList.add(new zl3(propertiesA));
        }
        Properties propertiesA3 = new gx(zr3Var).a();
        if (propertiesA3 != null) {
            arrayList.add(new zl3(propertiesA3));
        }
        Properties propertiesA4 = new vw0("sentry.properties", zr3Var).a();
        if (propertiesA4 != null) {
            arrayList.add(new zl3(propertiesA4));
        }
        return new l10(arrayList);
    }
}
