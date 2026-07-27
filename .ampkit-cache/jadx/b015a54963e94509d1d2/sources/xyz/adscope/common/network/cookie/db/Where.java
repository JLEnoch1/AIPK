package xyz.adscope.common.network.cookie.db;

import java.util.Iterator;
import java.util.List;
import xyz.adscope.common.v2.persistent.db.IBaseDbHelper;

/* JADX INFO: loaded from: classes6.dex */
public class Where {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f28126a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f28127a;

        public Builder add(CharSequence charSequence, Options options, Object obj) {
            a(charSequence, options).append("'").append(obj).append("'");
            return this;
        }

        public Builder and() {
            if (this.f28127a.length() > 0) {
                this.f28127a.append(" AND ");
            }
            return this;
        }

        public Builder andNull(CharSequence charSequence) {
            return and().isNull(charSequence);
        }

        public Builder append(Object obj) {
            this.f28127a.append(obj);
            return this;
        }

        public Builder bracket() {
            return insert(0, "(").append(')');
        }

        public Where build() {
            return new Where(this);
        }

        public <T> Builder in(CharSequence charSequence, List<T> list) {
            StringBuilder sb = this.f28127a;
            sb.append(charSequence);
            sb.append(IBaseDbHelper.CONDITION_IN);
            sb.append("(");
            StringBuilder sb2 = new StringBuilder();
            Iterator<T> it = list.iterator();
            if (it.hasNext()) {
                sb2.append("'");
                sb2.append(it.next());
                sb2.append("'");
                while (it.hasNext()) {
                    sb2.append(", '");
                    sb2.append(it.next());
                    sb2.append("'");
                }
            }
            StringBuilder sb3 = this.f28127a;
            sb3.append((CharSequence) sb2);
            sb3.append(")");
            return this;
        }

        public Builder insert(int i, CharSequence charSequence) {
            this.f28127a.insert(i, charSequence);
            return this;
        }

        public Builder isNull(CharSequence charSequence) {
            StringBuilder sb = this.f28127a;
            sb.append("\"");
            sb.append(charSequence);
            sb.append("\"");
            sb.append(" IS ");
            sb.append("NULL");
            return this;
        }

        public Builder or() {
            if (this.f28127a.length() > 0) {
                this.f28127a.append(" OR ");
            }
            return this;
        }

        public Builder orNull(CharSequence charSequence) {
            return or().isNull(charSequence);
        }

        public Builder set(String str) {
            StringBuilder sb = this.f28127a;
            sb.delete(0, sb.length()).append(str);
            return this;
        }

        private Builder() {
            this.f28127a = new StringBuilder();
        }

        private Builder a(CharSequence charSequence, Options options) {
            StringBuilder sb = this.f28127a;
            sb.append("\"");
            sb.append(charSequence);
            sb.append("\"");
            sb.append(options.f28129a);
            return this;
        }

        public Builder and(CharSequence charSequence, Options options, Object obj) {
            return and().add(charSequence, options, obj);
        }

        public Builder and(Where where) {
            return and().append(where);
        }

        public Builder or(CharSequence charSequence, Options options, Object obj) {
            return or().add(charSequence, options, obj);
        }

        public Builder or(Where where) {
            return or().append(where);
        }
    }

    public enum Options {
        EQUAL(" = "),
        NO_EQUAL(" != "),
        BIGGER(" > "),
        SMALLER(" < ");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28129a;

        Options(String str) {
            this.f28129a = str;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public String toString() {
        return this.f28126a.toString();
    }

    private Where(Builder builder) {
        this.f28126a = builder.f28127a;
    }
}
