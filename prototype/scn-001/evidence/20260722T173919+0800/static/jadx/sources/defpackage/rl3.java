package defpackage;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class rl3 implements pt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f25947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25948b;

    public rl3(java.sql.Date date) {
        this(date, 2);
    }

    @Override // defpackage.pt3
    public int i() {
        return this.f25948b;
    }

    @Override // defpackage.pt3
    public Date k() {
        return this.f25947a;
    }

    public String toString() {
        return this.f25947a.toString();
    }

    public rl3(Time time) {
        this(time, 1);
    }

    public rl3(Timestamp timestamp) {
        this(timestamp, 3);
    }

    public rl3(Date date, int i) {
        if (date != null) {
            this.f25947a = date;
            this.f25948b = i;
            return;
        }
        throw new IllegalArgumentException("date == null");
    }
}
