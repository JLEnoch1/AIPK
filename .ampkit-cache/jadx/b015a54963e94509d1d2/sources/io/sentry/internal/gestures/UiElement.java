package io.sentry.internal.gestures;

import defpackage.tl2;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class UiElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference<Object> f22672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f22673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f22674c;
    final String d;
    final String e;

    public enum Type {
        CLICKABLE,
        SCROLLABLE
    }

    public UiElement(Object obj, String str, String str2, String str3, String str4) {
        this.f22672a = new WeakReference<>(obj);
        this.f22673b = str;
        this.f22674c = str2;
        this.d = str3;
        this.e = str4;
    }

    public String a() {
        return this.f22673b;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.f22674c;
    }

    public String d() {
        return this.d;
    }

    public Object e() {
        return this.f22672a.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UiElement.class != obj.getClass()) {
            return false;
        }
        UiElement uiElement = (UiElement) obj;
        return tl2.a(this.f22673b, uiElement.f22673b) && tl2.a(this.f22674c, uiElement.f22674c) && tl2.a(this.d, uiElement.d);
    }

    public String getIdentifier() {
        String str = this.f22674c;
        return str != null ? str : (String) tl2.c(this.d, "UiElement.tag can't be null");
    }

    public int hashCode() {
        return tl2.b(this.f22672a, this.f22674c, this.d);
    }
}
