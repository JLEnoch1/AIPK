package defpackage;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class si1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final si1 f26209c = new si1(GrsBaseInfo.CountryCodeSource.UNKNOWN, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26211b;

    public interface a {
        @Nullable
        si1 a(byte[] bArr, int i);

        int b();
    }

    public si1(String str, @Nullable String str2) {
        this.f26211b = str;
        this.f26210a = str2;
    }

    public String a() {
        return this.f26211b;
    }

    public String toString() {
        return a();
    }
}
