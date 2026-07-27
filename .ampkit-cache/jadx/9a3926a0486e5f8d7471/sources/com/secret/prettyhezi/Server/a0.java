package com.secret.prettyhezi.Server;

import com.secret.prettyhezi.Upload.r;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends n {
    public int amount;
    public int bindstatus;
    public int cards;
    public a count;
    public long created_at;
    public boolean digital;
    public boolean download;
    public b expire;
    public c fc;
    public d fp;
    public com.secret.prettyhezi.Upload.l[] gns;
    public int grade;
    public r.j[] hosts;
    public e integral;
    public boolean is_digital;
    public boolean is_up;
    public boolean isa;
    public boolean isb;
    public f level;
    public long logined_at;
    public boolean mas;
    public com.secret.prettyhezi.Upload.l[] mns;
    public String nickname;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f7293p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public boolean f7294p2;
    public boolean payment_password;
    public g permission;
    public String photomask;
    public int pp;
    public int py1;
    public int py2;
    public boolean rer;
    public com.secret.prettyhezi.Upload.l[] rns;
    public String sharehash;
    public String shareurl;
    public h token;
    public boolean upload;
    public int userid;
    public String username;
    public String videomask;

    public static class a implements Serializable {
        public int box;
        public int box_follow;
        public int fans;
        public int follow;
    }

    public static class b implements Serializable {

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        public long f7295p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        public long f7296p2;

        /* JADX INFO: renamed from: p3, reason: collision with root package name */
        public long f7297p3;
    }

    public static class c implements Serializable {
        public int cert_id;
        public long created_at;
    }

    public static class d implements Serializable {
        public long created_at;
        public boolean verify;
    }

    public static class e implements Serializable {
        public double all;
        public double contribution;
        public double freeze;
        public double invite;
        public double last;
        public int sign_count;
    }

    public static class f implements Serializable {
        public long exp;
        public String level;
    }

    public static class g implements Serializable {

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        public boolean f7298p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        public boolean f7299p2;

        /* JADX INFO: renamed from: p3, reason: collision with root package name */
        public boolean f7300p3;
    }

    public static class h implements Serializable {
        public int cert;
        public long expires;
        public long id;
        public long timestamp;
        public String token;
    }

    public boolean HasForgetBindDevice() {
        c cVar = this.fc;
        return cVar != null && cVar.created_at > 0;
    }

    public boolean HasForgetExchangePassword() {
        d dVar = this.fp;
        return dVar != null && dVar.created_at > 0;
    }

    public boolean IsTimeToResetExchangePassword() {
        if (this.fp.verify) {
            return true;
        }
        if ((this.fp.created_at + ((long) g4.h.o())) * 1000 < System.currentTimeMillis()) {
            this.fp.verify = true;
        }
        return this.fp.verify;
    }

    public long UserId() {
        long j6 = this.id;
        return j6 > 0 ? j6 : this.userid;
    }
}
