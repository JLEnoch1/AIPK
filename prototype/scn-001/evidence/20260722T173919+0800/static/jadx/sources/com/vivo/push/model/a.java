package com.vivo.push.model;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19111b;

    public a(String str, String str2) {
        this.f19110a = str;
        this.f19111b = str2;
    }

    public final String a() {
        return this.f19110a;
    }

    public final String b() {
        return this.f19111b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f19110a;
        if (str == null) {
            if (aVar.f19110a != null) {
                return false;
            }
        } else if (!str.equals(aVar.f19110a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f19110a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final String toString() {
        return "ConfigItem{mKey='" + this.f19110a + "', mValue='" + this.f19111b + "'}";
    }
}
