package io.sentry.internal.modules;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7679b;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.internal.modules.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7472c extends AbstractC7473d {

    /* JADX INFO: renamed from: e */
    private final Pattern f29196e;

    /* JADX INFO: renamed from: f */
    private final Pattern f29197f;

    /* JADX INFO: renamed from: g */
    private final ClassLoader f29198g;

    /* JADX INFO: renamed from: io.sentry.internal.modules.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final String f29199a;

        /* JADX INFO: renamed from: b */
        private final String f29200b;

        public a(String str, String str2) {
            this.f29199a = str;
            this.f29200b = str2;
        }
    }

    public C7472c(ILogger iLogger) {
        this(C7472c.class.getClassLoader(), iLogger);
    }

    /* JADX INFO: renamed from: d */
    private a m32292d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = this.f29197f.matcher(str);
        if (matcher.matches() && matcher.groupCount() == 2) {
            return new a(matcher.group(1), matcher.group(2));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private List m32293e() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f29198g.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                a aVarM32292d = m32292d(m32294f(resources.nextElement()));
                if (aVarM32292d != null) {
                    arrayList.add(aVarM32292d);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            this.f29202a.mo30529b(EnumC7422f3.ERROR, "Unable to detect modules via manifest files.", th);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: f */
    private String m32294f(URL url) {
        Matcher matcher = this.f29196e.matcher(url.toString());
        if (matcher.matches() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // io.sentry.internal.modules.AbstractC7473d
    /* JADX INFO: renamed from: b */
    protected Map mo31200b() {
        HashMap map = new HashMap();
        for (a aVar : m32293e()) {
            map.put(aVar.f29199a, aVar.f29200b);
        }
        return map;
    }

    C7472c(ClassLoader classLoader, ILogger iLogger) {
        super(iLogger);
        this.f29196e = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f29197f = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f29198g = AbstractC7679b.m33361a(classLoader);
    }
}
