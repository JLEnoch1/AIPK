package freemarker.core;

import defpackage.iq3;

/* JADX INFO: loaded from: classes5.dex */
public class _ObjectBuilderSettingEvaluationException extends Exception {
    public _ObjectBuilderSettingEvaluationException(String str, Throwable th) {
        super(str, th);
    }

    public _ObjectBuilderSettingEvaluationException(String str) {
        super(str);
    }

    public _ObjectBuilderSettingEvaluationException(String str, String str2, int i) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("Expression syntax error: Expected a(n) ");
        sb.append(str);
        sb.append(", but ");
        if (i < str2.length()) {
            str3 = "found character " + iq3.G("" + str2.charAt(i)) + " at position " + (i + 1) + ".";
        } else {
            str3 = "the end of the parsed string was reached.";
        }
        sb.append(str3);
        super(sb.toString());
    }
}
