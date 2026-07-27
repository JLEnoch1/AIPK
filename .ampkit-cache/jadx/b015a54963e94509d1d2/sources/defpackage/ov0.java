package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ov0 extends pu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25048b;

    @Override // defpackage.pu3
    public boolean a(String str, Object obj) throws IOException {
        int length = str.length();
        int length2 = this.f25047a.length();
        if (length < length2 + 1) {
            return false;
        }
        int i = length - length2;
        if (str.charAt(i - 1) != '.') {
            return false;
        }
        return str.regionMatches(this.f25048b, i, this.f25047a, 0, length2);
    }
}
