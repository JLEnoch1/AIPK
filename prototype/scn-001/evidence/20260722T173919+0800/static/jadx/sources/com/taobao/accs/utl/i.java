package com.taobao.accs.utl;

import com.taobao.accs.utl.k;

/* JADX INFO: loaded from: classes5.dex */
public class i implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c[] f18064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f18066c;
    private final long[] d;
    private int e;

    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18067a;

        public a(String str) {
            this.f18067a = str;
        }

        @Override // com.taobao.accs.utl.i.c
        public boolean a(String str) {
            return (str == null || !str.contains(this.f18067a) || str.contains(" #$%")) ? false : true;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f18068a = new i();

        private b() {
        }
    }

    interface c {
        boolean a(String str);
    }

    public static i a() {
        return b.f18068a;
    }

    private void b(String str) {
        int i = this.e % 5;
        this.f18066c[i] = str + " #$%";
        this.d[i] = System.currentTimeMillis() / 1000;
        this.e = i + 1;
    }

    private i() {
        this.f18065b = 5;
        this.f18066c = new String[5];
        this.d = new long[5];
        this.e = 0;
        for (int i = 0; i < 5; i++) {
            this.f18066c[i] = null;
            this.d[i] = 0;
        }
        this.f18064a = new c[]{new a("send msg time out"), new a("errorCode::"), new a("errorId::"), new a("TNET_JNI_ERR_LOAD_SO_FAIL")};
    }

    @Override // com.taobao.accs.utl.k.a
    public void a(String str) {
        try {
            if (a(str, this.f18064a)) {
                b(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean a(String str, c[] cVarArr) {
        for (c cVar : cVarArr) {
            if (cVar.a(str)) {
                return true;
            }
        }
        return false;
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis() / 1000);
        sb.append(" ");
        try {
            int i = ((this.e - 1) % 5) + 5;
            for (int i2 = 0; i2 < 5; i2++) {
                int i3 = (i - i2) % 5;
                if (this.f18066c[i3] == null) {
                    break;
                }
                sb.append(this.d[i3]);
                sb.append(" ");
                sb.append(this.f18066c[i3]);
                sb.append(" ");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }
}
