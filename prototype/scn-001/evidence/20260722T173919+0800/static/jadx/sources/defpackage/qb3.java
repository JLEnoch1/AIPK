package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class qb3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25505c;

    public qb3(boolean z, String str, String str2) {
        this.f25503a = z;
        this.f25504b = str;
        this.f25505c = str2;
    }

    public final HashMap<String, Object> a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("isSuccess", Boolean.valueOf(this.f25503a));
        map.put("filePath", this.f25504b);
        map.put("errorMessage", this.f25505c);
        return map;
    }
}
