package io.sentry;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.kl2;
import defpackage.kq3;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class r1 implements pr1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r1 f22766b = new r1(new UUID(0, 0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22767a;

    public static final class a implements xq1<r1> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            return new r1(kl2Var.nextString());
        }
    }

    public r1(String str) {
        this.f22767a = (String) tl2.c(str, "value is required");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r1.class != obj.getClass()) {
            return false;
        }
        return this.f22767a.equals(((r1) obj).f22767a);
    }

    public int hashCode() {
        return this.f22767a.hashCode();
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.h(this.f22767a);
    }

    public String toString() {
        return this.f22767a;
    }

    public r1() {
        this(UUID.randomUUID());
    }

    private r1(UUID uuid) {
        this(kq3.e(uuid.toString()).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").substring(0, 16));
    }
}
