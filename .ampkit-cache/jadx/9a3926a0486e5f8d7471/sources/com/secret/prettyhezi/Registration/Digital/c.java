package com.secret.prettyhezi.Registration.Digital;

import com.secret.prettyhezi.Server.n;

/* JADX INFO: loaded from: classes.dex */
public class c extends n {
    public static final int CREATED = 0;
    public static final int EXPIRED = 3;
    public static final int FAILED = 2;
    public static final int SUCCEED = 1;
    public long cancel_at;
    public long created_at;
    public long expired_at;
    public String from_addr;
    public String order_no;
    public int status;
    public String to_addr;
    public String txid;
    public long updated_at;
    public long usdt;
    public long user_id;

    public String Status() {
        int i6 = this.status;
        if (i6 == 0) {
            return "未付款";
        }
        if (i6 == 1) {
            return "已成交";
        }
        if (i6 == 2) {
            return "失败";
        }
        if (i6 == 3) {
            return "已过期";
        }
        return "未知" + this.status;
    }

    public long TotalExpireMinutes() {
        long j6 = this.expired_at;
        if (j6 <= 0) {
            return 30L;
        }
        return (j6 - this.created_at) / 60;
    }
}
