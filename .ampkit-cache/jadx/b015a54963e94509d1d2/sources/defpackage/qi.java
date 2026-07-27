package defpackage;

import io.flutter.plugin.common.MethodCall;
import java.util.Locale;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class qi {
    /* JADX INFO: Access modifiers changed from: private */
    public static final eh b(MethodCall methodCall) {
        Boolean bool = (Boolean) methodCall.argument("isSpeakerphoneOn");
        if (bool == null) {
            throw new IllegalStateException("isSpeakerphoneOn is required".toString());
        }
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = (Boolean) methodCall.argument("stayAwake");
        if (bool2 == null) {
            throw new IllegalStateException("stayAwake is required".toString());
        }
        boolean zBooleanValue2 = bool2.booleanValue();
        Integer num = (Integer) methodCall.argument("contentType");
        if (num == null) {
            throw new IllegalStateException("contentType is required".toString());
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) methodCall.argument("usageType");
        if (num2 == null) {
            throw new IllegalStateException("usageType is required".toString());
        }
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) methodCall.argument("audioFocus");
        Integer num4 = (Integer) methodCall.argument("audioMode");
        if (num4 != null) {
            return new eh(zBooleanValue, zBooleanValue2, iIntValue, iIntValue2, num3, num4.intValue());
        }
        throw new IllegalStateException("audioMode is required".toString());
    }

    public static final String c(String str) {
        pn1.f(str, "<this>");
        String upperCase = new Regex("(.) (.)").replace(new Regex("(.)(\\p{Upper})").replace(str, "$1_$2"), "$1_$2").toUpperCase(Locale.ROOT);
        pn1.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase;
    }
}
