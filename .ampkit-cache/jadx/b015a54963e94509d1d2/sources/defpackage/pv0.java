package defpackage;

import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class pv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f25345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f25346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f25347c;
    final byte[] d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f25348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25350c;
        private byte[] d;

        public pv0 a() {
            return new pv0(this.f25348a, this.f25349b, this.f25350c, this.d);
        }

        public a b(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        public a c(String str) {
            this.f25349b = str;
            return this;
        }

        public a d(String str) {
            this.f25348a = str;
            return this;
        }

        public a e(int i) {
            this.f25350c = i;
            return this;
        }
    }

    public pv0(String str, String str2, int i, byte[] bArr) {
        this.f25345a = str;
        this.f25346b = str2;
        this.f25347c = i;
        this.d = bArr;
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(FileAttachment.KEY_PATH, this.f25345a);
        map.put("name", this.f25346b);
        map.put("size", Integer.valueOf(this.f25347c));
        map.put("bytes", this.d);
        return map;
    }
}
