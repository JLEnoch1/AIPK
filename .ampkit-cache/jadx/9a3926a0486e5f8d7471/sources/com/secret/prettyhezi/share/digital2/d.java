package com.secret.prettyhezi.share.digital2;

import com.secret.prettyhezi.Server.n;

/* JADX INFO: loaded from: classes.dex */
public class d extends n {
    public static final int CREATED = 0;
    public static final int EXPIRED = 3;
    public static final int FAILED = 2;
    public static final int REJECTED = 4;
    public static final int SUCCEED = 1;
    public long cancel_at;
    public double cny0;
    public double cny1;
    public long created_at;
    public long expired_at;
    public long fee;
    public String from_addr;
    public String order_no;
    public String order_type;
    public long ordered_at;
    public double score0;
    public double score1;
    public int status;
    public String to_addr;
    public long today;
    public String txid;
    public long updated_at;
    public long usdt0;
    public long usdt1;
    public long user_id;

    public boolean IsBuyScore() {
        return this.order_type.equals("IN");
    }

    public String Status() {
        StringBuilder sb;
        if (IsBuyScore()) {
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
            sb = new StringBuilder();
        } else {
            int i7 = this.status;
            if (i7 == 0) {
                return "等待审核";
            }
            if (i7 == 1) {
                return "已结算";
            }
            if (i7 == 2) {
                return "失败";
            }
            if (i7 == 3) {
                return "已过期";
            }
            if (i7 == 4) {
                return "审核失败";
            }
            sb = new StringBuilder();
        }
        sb.append("未知");
        sb.append(this.status);
        return sb.toString();
    }

    public long TotalExpireMinutes() {
        long j6 = this.expired_at;
        if (j6 <= 0) {
            return 30L;
        }
        return (j6 - this.created_at) / 60;
    }
}
