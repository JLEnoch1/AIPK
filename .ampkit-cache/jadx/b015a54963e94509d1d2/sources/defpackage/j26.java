package defpackage;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class j26 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f22931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f22932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fl2 f22933c;

    j26(Map map, Map map2, fl2 fl2Var) {
        this.f22931a = map;
        this.f22932b = map2;
        this.f22933c = fl2Var;
    }

    @NonNull
    public final byte[] a(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new d26(byteArrayOutputStream, this.f22931a, this.f22932b, this.f22933c).h(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
