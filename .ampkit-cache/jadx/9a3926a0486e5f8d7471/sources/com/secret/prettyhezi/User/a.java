package com.secret.prettyhezi.User;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable {
    public transient long delay;
    public long expired_at;
    public long id;
    public String name;
    public long price;
    public String url;

    public String GetExpire() {
        return g4.h.v(this.expired_at + ((long) g4.h.o()));
    }

    public boolean isExpired() {
        return (System.currentTimeMillis() / 1000) - ((this.expired_at + ((long) g4.h.o())) + 100) > 0;
    }
}
