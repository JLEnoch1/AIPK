package freemarker.core;

import freemarker.template.SimpleSequence;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
class t3 extends z {
    t3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        SimpleSequence simpleSequence = new SimpleSequence();
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        while (stringTokenizer.hasMoreTokens()) {
            simpleSequence.add(stringTokenizer.nextToken());
        }
        return simpleSequence;
    }
}
