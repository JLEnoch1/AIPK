package freemarker.template.utility;

import defpackage.du3;
import defpackage.jt3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.vt3;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import freemarker.template.j;
import freemarker.template.k;
import freemarker.template.l;
import java.io.Serializable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f21333a = j.l0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f21334b = j.j0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final nu3 f21335c = (nu3) nu3.g0;
    public static final lu3 d = new SimpleNumber(0);
    public static final lu3 e = new SimpleNumber(1);
    public static final lu3 f = new SimpleNumber(-1);
    public static final du3 g;
    public static final jt3 h;
    public static final ou3 i;
    public static final vt3 j;
    public static final k.b k;

    private static class EmptyCollectionModel implements jt3, Serializable {
        private EmptyCollectionModel() {
        }

        @Override // defpackage.jt3
        public du3 iterator() throws TemplateModelException {
            return Constants.g;
        }
    }

    private static class EmptyHashModel implements k, Serializable {
        private EmptyHashModel() {
        }

        @Override // defpackage.ut3
        public l get(String str) throws TemplateModelException {
            return null;
        }

        @Override // defpackage.ut3
        public boolean isEmpty() throws TemplateModelException {
            return true;
        }

        @Override // freemarker.template.k
        public k.b keyValuePairIterator() throws TemplateModelException {
            return Constants.k;
        }

        @Override // defpackage.vt3
        public jt3 keys() throws TemplateModelException {
            return Constants.h;
        }

        @Override // defpackage.vt3
        public int size() throws TemplateModelException {
            return 0;
        }

        @Override // defpackage.vt3
        public jt3 values() throws TemplateModelException {
            return Constants.h;
        }
    }

    private static class EmptyIteratorModel implements du3, Serializable {
        private EmptyIteratorModel() {
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            return false;
        }

        @Override // defpackage.du3
        public l next() throws TemplateModelException {
            throw new TemplateModelException("The collection has no more elements.");
        }
    }

    private static class EmptySequenceModel implements ou3, Serializable {
        private EmptySequenceModel() {
        }

        @Override // defpackage.ou3
        public l get(int i) throws TemplateModelException {
            return null;
        }

        @Override // defpackage.ou3
        public int size() throws TemplateModelException {
            return 0;
        }
    }

    private static class b implements k.b {
        @Override // freemarker.template.k.b
        public boolean hasNext() throws TemplateModelException {
            return false;
        }

        @Override // freemarker.template.k.b
        public k.a next() throws TemplateModelException {
            throw new NoSuchElementException("Can't retrieve element from empty key-value pair iterator.");
        }

        private b() {
        }
    }

    static {
        g = new EmptyIteratorModel();
        h = new EmptyCollectionModel();
        i = new EmptySequenceModel();
        j = new EmptyHashModel();
        k = new b();
    }
}
