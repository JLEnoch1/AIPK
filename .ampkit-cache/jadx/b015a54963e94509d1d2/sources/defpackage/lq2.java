package defpackage;

import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class lq2 extends pu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f23987a;

    @Override // defpackage.pu3
    public boolean a(String str, Object obj) throws IOException {
        return this.f23987a.matcher(str).matches();
    }
}
