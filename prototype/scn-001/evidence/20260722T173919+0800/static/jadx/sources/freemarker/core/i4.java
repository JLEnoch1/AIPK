package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import defpackage.nu3;
import defpackage.ou3;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
class i4 implements freemarker.template.j, jt3, ou3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Pattern f21072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f21073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Matcher f21074c;
    private Boolean d;
    private ou3 e;
    private ArrayList f;

    class a implements ou3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Matcher f21075a;

        a(Matcher matcher) {
            this.f21075a = matcher;
        }

        @Override // defpackage.ou3
        public freemarker.template.l get(int i) throws TemplateModelException {
            try {
                return new SimpleScalar(this.f21075a.group(i));
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Failed to read regular expression match group");
            }
        }

        @Override // defpackage.ou3
        public int size() throws TemplateModelException {
            try {
                return this.f21075a.groupCount() + 1;
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Failed to get regular expression match group count");
            }
        }
    }

    class b implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21077a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f21078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matcher f21079c;

        b(Matcher matcher) {
            this.f21079c = matcher;
            this.f21078b = matcher.find();
        }

        @Override // defpackage.du3
        public boolean hasNext() {
            ArrayList arrayList = i4.this.f;
            return arrayList == null ? this.f21078b : this.f21077a < arrayList.size();
        }

        @Override // defpackage.du3
        public freemarker.template.l next() throws TemplateModelException {
            ArrayList arrayList = i4.this.f;
            if (arrayList != null) {
                try {
                    int i = this.f21077a;
                    this.f21077a = i + 1;
                    return (freemarker.template.l) arrayList.get(i);
                } catch (IndexOutOfBoundsException e) {
                    throw new _TemplateModelException(e, "There were no more regular expression matches");
                }
            }
            if (!this.f21078b) {
                throw new _TemplateModelException("There were no more regular expression matches");
            }
            d dVar = new d(i4.this.f21073b, this.f21079c);
            this.f21077a++;
            this.f21078b = this.f21079c.find();
            return dVar;
        }
    }

    class c implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21080a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f21081b;

        c(ArrayList arrayList) {
            this.f21081b = arrayList;
        }

        @Override // defpackage.du3
        public boolean hasNext() {
            return this.f21080a < this.f21081b.size();
        }

        @Override // defpackage.du3
        public freemarker.template.l next() throws TemplateModelException {
            try {
                ArrayList arrayList = this.f21081b;
                int i = this.f21080a;
                this.f21080a = i + 1;
                return (freemarker.template.l) arrayList.get(i);
            } catch (IndexOutOfBoundsException e) {
                throw new _TemplateModelException(e, "There were no more regular expression matches");
            }
        }
    }

    static class d implements nu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f21083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SimpleSequence f21084b;

        d(String str, Matcher matcher) {
            this.f21083a = str.substring(matcher.start(), matcher.end());
            int iGroupCount = matcher.groupCount() + 1;
            this.f21084b = new SimpleSequence(iGroupCount);
            for (int i = 0; i < iGroupCount; i++) {
                this.f21084b.add(matcher.group(i));
            }
        }

        @Override // defpackage.nu3
        public String getAsString() {
            return this.f21083a;
        }
    }

    i4(Pattern pattern, String str) {
        this.f21072a = pattern;
        this.f21073b = str;
    }

    private ArrayList e() throws TemplateModelException {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = this.f21072a.matcher(this.f21073b);
        while (matcher.find()) {
            arrayList.add(new d(this.f21073b, matcher));
        }
        this.f = arrayList;
        return arrayList;
    }

    private boolean g() {
        Matcher matcher = this.f21072a.matcher(this.f21073b);
        boolean zMatches = matcher.matches();
        this.f21074c = matcher;
        this.d = Boolean.valueOf(zMatches);
        return zMatches;
    }

    freemarker.template.l d() {
        ou3 ou3Var = this.e;
        if (ou3Var != null) {
            return ou3Var;
        }
        Matcher matcher = this.f21074c;
        if (matcher == null) {
            g();
            matcher = this.f21074c;
        }
        a aVar = new a(matcher);
        this.e = aVar;
        return aVar;
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        ArrayList arrayListE = this.f;
        if (arrayListE == null) {
            arrayListE = e();
        }
        return (freemarker.template.l) arrayListE.get(i);
    }

    @Override // freemarker.template.j
    public boolean getAsBoolean() {
        Boolean bool = this.d;
        return bool != null ? bool.booleanValue() : g();
    }

    @Override // defpackage.jt3
    public du3 iterator() {
        ArrayList arrayList = this.f;
        return arrayList == null ? new b(this.f21072a.matcher(this.f21073b)) : new c(arrayList);
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        ArrayList arrayListE = this.f;
        if (arrayListE == null) {
            arrayListE = e();
        }
        return arrayListE.size();
    }
}
