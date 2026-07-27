package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class h03 {
    static String a(String str) {
        String[] strArrSplit;
        return (str == null || (strArrSplit = str.split("\\.")) == null || strArrSplit.length == 0) ? "" : strArrSplit[strArrSplit.length - 1];
    }
}
