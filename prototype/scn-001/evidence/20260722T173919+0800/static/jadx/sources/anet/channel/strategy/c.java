package anet.channel.strategy;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, String> f1688a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1689b = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static c f1690a = new c();

        private a() {
        }
    }

    public void a(boolean z) {
        this.f1689b = z;
    }

    public void b(String str) {
        this.f1688a.put(str, "http");
    }

    public String a(String str) {
        if (!this.f1689b) {
            return null;
        }
        String str2 = this.f1688a.get(str);
        if (str2 != null) {
            return str2;
        }
        this.f1688a.put(str, "https");
        return "https";
    }
}
