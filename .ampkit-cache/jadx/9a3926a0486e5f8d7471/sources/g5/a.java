package g5;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f10723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f10727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f10728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EnumC0170a f10729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Exception f10730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10732j;

    /* JADX INFO: renamed from: g5.a$a, reason: collision with other inner class name */
    public enum EnumC0170a {
        SUCCESS,
        WORK_IN_PROGRESS,
        ERROR,
        CANCELLED
    }

    public enum b {
        READY,
        BUSY
    }

    public enum c {
        NONE,
        ADD_ENTRY,
        REMOVE_ENTRY,
        CALCULATE_CRC,
        EXTRACT_ENTRY,
        MERGE_ZIP_FILES,
        SET_COMMENT,
        RENAME_FILE
    }

    public a() {
        f();
    }

    private void f() {
        this.f10727e = c.NONE;
        this.f10723a = b.READY;
    }

    public void a() {
        this.f10729g = EnumC0170a.SUCCESS;
        this.f10726d = 100;
        f();
    }

    public void b(Exception exc) {
        this.f10729g = EnumC0170a.ERROR;
        this.f10730h = exc;
        f();
    }

    public void c() {
        f();
        this.f10728f = null;
        this.f10724b = 0L;
        this.f10725c = 0L;
        this.f10726d = 0;
    }

    public b d() {
        return this.f10723a;
    }

    public boolean e() {
        return this.f10731i;
    }

    public void g(c cVar) {
        this.f10727e = cVar;
    }

    public void h(String str) {
        this.f10728f = str;
    }

    public void i(EnumC0170a enumC0170a) {
        this.f10729g = enumC0170a;
    }

    public void j(b bVar) {
        this.f10723a = bVar;
    }

    public void k(long j6) {
        this.f10724b = j6;
    }

    public void l(long j6) {
        long j7 = this.f10725c + j6;
        this.f10725c = j7;
        long j8 = this.f10724b;
        if (j8 > 0) {
            int i6 = (int) ((j7 * 100) / j8);
            this.f10726d = i6;
            if (i6 > 100) {
                this.f10726d = 100;
            }
        }
        while (this.f10732j) {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
