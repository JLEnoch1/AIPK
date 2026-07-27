package com.secret.prettyhezi.message;

import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.n;

/* JADX INFO: loaded from: classes.dex */
public class e extends n {
    public long chat_id;
    public String content;
    public long created_at;
    public String image;
    public e notify;
    public long sender;
    public String sender_share;
    public long target;
    public String target_share;
    public long updated_at;

    public String GetFakeUrl() {
        String str = this.image;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return "session/" + this.chat_id + "_" + this.image + ".jpg";
    }

    public String GetText() {
        String str = this.content;
        if (str != null && str.length() > 0) {
            return this.content;
        }
        String str2 = this.image;
        if (str2 != null && str2.length() > 0) {
            return "[" + g4.h.j().t0(R.string.Photo) + "]";
        }
        e eVar = this.notify;
        if (eVar == null) {
            return "空";
        }
        String str3 = eVar.content;
        if (str3 != null && str3.length() > 0) {
            return this.notify.content;
        }
        String str4 = this.notify.image;
        if (str4 == null || str4.length() <= 0) {
            return "空";
        }
        return "[" + g4.h.j().t0(R.string.Photo) + "]";
    }

    public boolean IsImage() {
        String str = this.image;
        return str != null && str.length() > 0;
    }
}
