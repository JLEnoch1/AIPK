package org.apache.commons.cli;

import anetwork.channel.util.RequestConstant;
import com.baidu.mapapi.http.HttpClient;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.rz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements rz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CommandLine f24963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Options f24964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f24965c;

    @Override // defpackage.rz
    public CommandLine a(Options options, String[] strArr, boolean z) throws ParseException {
        return f(options, strArr, null, z);
    }

    protected void b() throws MissingOptionException {
        if (!e().isEmpty()) {
            throw new MissingOptionException(e());
        }
    }

    protected abstract String[] c(Options options, String[] strArr, boolean z);

    protected Options d() {
        return this.f24964b;
    }

    protected List e() {
        return this.f24965c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CommandLine f(Options options, String[] strArr, Properties properties, boolean z) throws ParseException {
        Iterator it = options.helpOptions().iterator();
        while (it.hasNext()) {
            ((Option) it.next()).clearValues();
        }
        j(options);
        this.f24963a = new CommandLine();
        boolean z2 = false;
        if (strArr == null) {
            strArr = new String[0];
        }
        ListIterator listIterator = Arrays.asList(c(d(), strArr, z)).listIterator();
        while (listIterator.hasNext()) {
            String str = (String) listIterator.next();
            if (!HttpClient.ENDFLAG.equals(str)) {
                if (Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(str)) {
                    if (z) {
                        z2 = true;
                    } else {
                        this.f24963a.addArg(str);
                    }
                } else if (!str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                    this.f24963a.addArg(str);
                    if (z) {
                    }
                } else if (!z || d().hasOption(str)) {
                    h(str, listIterator);
                } else {
                    this.f24963a.addArg(str);
                    z2 = true;
                }
            }
            if (z2) {
                while (listIterator.hasNext()) {
                    String str2 = (String) listIterator.next();
                    if (!HttpClient.ENDFLAG.equals(str2)) {
                        this.f24963a.addArg(str2);
                    }
                }
            }
        }
        i(properties);
        b();
        return this.f24963a;
    }

    public void g(Option option, ListIterator listIterator) throws ParseException {
        while (true) {
            if (!listIterator.hasNext()) {
                break;
            }
            String str = (String) listIterator.next();
            if (d().hasOption(str) && str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                listIterator.previous();
                break;
            } else {
                try {
                    option.addValueForProcessing(f.a(str));
                } catch (RuntimeException unused) {
                    listIterator.previous();
                }
            }
        }
        if (option.getValues() == null && !option.hasOptionalArg()) {
            throw new MissingArgumentException(option);
        }
    }

    protected void h(String str, ListIterator listIterator) throws ParseException {
        if (!d().hasOption(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unrecognized option: ");
            stringBuffer.append(str);
            throw new UnrecognizedOptionException(stringBuffer.toString(), str);
        }
        Option option = (Option) d().getOption(str).clone();
        if (option.isRequired()) {
            e().remove(option.getKey());
        }
        if (d().getOptionGroup(option) != null) {
            OptionGroup optionGroup = d().getOptionGroup(option);
            if (optionGroup.isRequired()) {
                e().remove(optionGroup);
            }
            optionGroup.setSelected(option);
        }
        if (option.hasArg()) {
            g(option, listIterator);
        }
        this.f24963a.addOption(option);
    }

    protected void i(Properties properties) {
        if (properties == null) {
            return;
        }
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            String string = enumerationPropertyNames.nextElement().toString();
            if (!this.f24963a.hasOption(string)) {
                Option option = d().getOption(string);
                String property = properties.getProperty(string);
                if (option.hasArg()) {
                    if (option.getValues() == null || option.getValues().length == 0) {
                        try {
                            option.addValueForProcessing(property);
                        } catch (RuntimeException unused) {
                        }
                    }
                } else if (!"yes".equalsIgnoreCase(property) && !RequestConstant.TRUE.equalsIgnoreCase(property) && !"1".equalsIgnoreCase(property)) {
                    return;
                }
                this.f24963a.addOption(option);
            }
        }
    }

    protected void j(Options options) {
        this.f24964b = options;
        this.f24965c = new ArrayList(options.getRequiredOptions());
    }
}
