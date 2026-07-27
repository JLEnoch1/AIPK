package defpackage;

import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class sv0 extends pu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Pattern f26318a;

    @Override // defpackage.pu3
    public boolean a(String str, Object obj) throws IOException {
        return this.f26318a.matcher(str).matches();
    }
}
