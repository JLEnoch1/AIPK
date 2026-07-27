package defpackage;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class gs5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f21644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fl2 f21645c;

    gs5(Map map, Map map2, fl2 fl2Var) {
        this.f21643a = map;
        this.f21644b = map2;
        this.f21645c = fl2Var;
    }

    @NonNull
    public final byte[] a(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new vr5(byteArrayOutputStream, this.f21643a, this.f21644b, this.f21645c).h(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
