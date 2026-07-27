package com.baidu.mshield.b.a;

/* JADX INFO: loaded from: classes.dex */
public class f {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5529c;

        public a(int i, String str, String str2) {
            this.f5527a = i;
            this.f5528b = str;
            this.f5529c = str2;
        }

        public String toString() {
            return "CommandResult{result=" + this.f5527a + ", successMsg='" + this.f5528b + "', errorMsg='" + this.f5529c + "'}";
        }
    }

    public static a a(String str, boolean z) {
        return a(new String[]{str}, z, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(7:138|7|(1:9)(1:10)|11|136|12|(5:142|13|(3:15|(2:17|148)(2:18|147)|19)|146|20))|(13:22|140|23|(9:134|24|25|(1:27)(1:149)|48|91|(2:127|93)|(1:97)|(1:99))|28|144|29|(1:31)|151|(5:32|(1:34)(1:150)|104|105|106)|35|(1:37)|38)(1:53)|123|54|(1:56)|(1:58)|104|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x014e, code lost:
    
        if (r10 == 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0150, code lost:
    
        r9 = r11;
        r11 = r1;
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f2, code lost:
    
        com.baidu.mshield.b.c.a.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012b, code lost:
    
        if (r10 != 0) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011f A[Catch: IOException -> 0x011b, TryCatch #14 {IOException -> 0x011b, blocks: (B:77:0x0117, B:81:0x011f, B:83:0x0124), top: B:129:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0124 A[Catch: IOException -> 0x011b, TRY_LEAVE, TryCatch #14 {IOException -> 0x011b, blocks: (B:77:0x0117, B:81:0x011f, B:83:0x0124), top: B:129:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0142 A[Catch: IOException -> 0x013e, TryCatch #13 {IOException -> 0x013e, blocks: (B:93:0x013a, B:97:0x0142, B:99:0x0147), top: B:127:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0147 A[Catch: IOException -> 0x013e, TRY_LEAVE, TryCatch #13 {IOException -> 0x013e, blocks: (B:93:0x013a, B:97:0x0142, B:99:0x0147), top: B:127:0x013a }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.baidu.mshield.b.a.f.a a(java.lang.String[] r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.b.a.f.a(java.lang.String[], boolean, boolean):com.baidu.mshield.b.a.f$a");
    }
}
