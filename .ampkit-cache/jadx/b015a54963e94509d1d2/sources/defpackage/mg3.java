package defpackage;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class mg3 implements pr1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mg3 f24224b = new mg3(new UUID(0, 0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f24225a;

    public static final class a implements xq1<mg3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mg3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            return new mg3(kl2Var.nextString());
        }
    }

    public mg3() {
        this((UUID) null);
    }

    private UUID a(String str) {
        if (str.length() == 32) {
            str = new StringBuilder(str).insert(8, Constants.ACCEPT_TIME_SEPARATOR_SERVER).insert(13, Constants.ACCEPT_TIME_SEPARATOR_SERVER).insert(18, Constants.ACCEPT_TIME_SEPARATOR_SERVER).insert(23, Constants.ACCEPT_TIME_SEPARATOR_SERVER).toString();
        }
        if (str.length() == 36) {
            return UUID.fromString(str);
        }
        throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: " + str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && mg3.class == obj.getClass() && this.f24225a.compareTo(((mg3) obj).f24225a) == 0;
    }

    public int hashCode() {
        return this.f24225a.hashCode();
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.h(toString());
    }

    public String toString() {
        return kq3.e(this.f24225a.toString()).replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public mg3(UUID uuid) {
        this.f24225a = uuid == null ? UUID.randomUUID() : uuid;
    }

    public mg3(String str) {
        this.f24225a = a(kq3.e(str));
    }
}
