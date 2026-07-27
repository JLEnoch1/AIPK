package freemarker.template;

import defpackage.nu3;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class SimpleScalar implements nu3, Serializable {
    private final String value;

    public SimpleScalar(String str) {
        this.value = str;
    }

    public static SimpleScalar newInstanceOrNull(String str) {
        if (str != null) {
            return new SimpleScalar(str);
        }
        return null;
    }

    @Override // defpackage.nu3
    public String getAsString() {
        String str = this.value;
        return str == null ? "" : str;
    }

    public String toString() {
        return this.value;
    }
}
