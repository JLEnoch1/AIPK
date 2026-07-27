package defpackage;

import com.icinfo.jcajce.provider.drbg.DRBG;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes4.dex */
public final class bo4 implements PrivilegedAction<n25> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2200a;

    public bo4(String str) {
        this.f2200a = str;
    }

    @Override // java.security.PrivilegedAction
    public n25 run() {
        try {
            return (n25) DRBG.class.getClassLoader().loadClass(this.f2200a).newInstance();
        } catch (Exception e) {
            StringBuilder sbA = ko4.a("entropy source ");
            sbA.append(this.f2200a);
            sbA.append(" not created: ");
            throw new IllegalStateException(ro4.a(e, sbA), e);
        }
    }
}
