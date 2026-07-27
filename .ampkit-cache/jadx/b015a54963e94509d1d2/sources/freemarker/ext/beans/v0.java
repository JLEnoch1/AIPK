package freemarker.ext.beans;

import com.uc.crashsdk.export.LogType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class v0 {
    static int a(Class cls) {
        if (cls == Object.class) {
            return 522240;
        }
        if (cls == String.class) {
            return 8192;
        }
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return 2064;
            }
            if (cls == Long.TYPE) {
                return 2080;
            }
            if (cls == Double.TYPE) {
                return 2176;
            }
            if (cls == Float.TYPE) {
                return 2112;
            }
            if (cls == Byte.TYPE) {
                return 2052;
            }
            if (cls == Short.TYPE) {
                return 2056;
            }
            if (cls == Character.TYPE) {
                return 524288;
            }
            return cls == Boolean.TYPE ? 16384 : 0;
        }
        if (!Number.class.isAssignableFrom(cls)) {
            if (cls.isArray()) {
                return 262144;
            }
            int i = cls.isAssignableFrom(String.class) ? 8192 : 0;
            if (cls.isAssignableFrom(Date.class)) {
                i |= 4096;
            }
            if (cls.isAssignableFrom(Boolean.class)) {
                i |= 16384;
            }
            if (cls.isAssignableFrom(Map.class)) {
                i |= 32768;
            }
            if (cls.isAssignableFrom(List.class)) {
                i |= 65536;
            }
            if (cls.isAssignableFrom(Set.class)) {
                i |= 131072;
            }
            return cls == Character.class ? i | 524288 : i;
        }
        if (cls == Integer.class) {
            return 2064;
        }
        if (cls == Long.class) {
            return 2080;
        }
        if (cls == Double.class) {
            return 2176;
        }
        if (cls == Float.class) {
            return 2112;
        }
        if (cls == Byte.class) {
            return 2052;
        }
        if (cls == Short.class) {
            return 2056;
        }
        if (BigDecimal.class.isAssignableFrom(cls)) {
            return 2560;
        }
        if (BigInteger.class.isAssignableFrom(cls)) {
            return LogType.UNEXP_LOW_MEMORY;
        }
        return 3072;
    }
}
