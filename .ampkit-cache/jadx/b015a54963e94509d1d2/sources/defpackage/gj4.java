package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class gj4 extends aj4 {
    public gj4(Object obj) {
        super(obj);
    }

    @Override // defpackage.aj4
    protected String a(Object obj) {
        if (!(obj instanceof Number)) {
            return "" + obj;
        }
        long jLongValue = ((Number) obj).longValue();
        long j = jLongValue % 10;
        if (j == 1 && jLongValue % 100 != 11) {
            return jLongValue + "st";
        }
        if (j == 2 && jLongValue % 100 != 12) {
            return jLongValue + "nd";
        }
        if (j != 3 || jLongValue % 100 == 13) {
            return jLongValue + "th";
        }
        return jLongValue + "rd";
    }
}
