package io.sentry.util;

import io.sentry.C7408d3;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.util.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7681d {

    /* JADX INFO: renamed from: a */
    public static String f29835a = "sentry-debug-meta.properties";

    /* JADX INFO: renamed from: a */
    public static void m33367a(C7725w3 c7725w3, List list) {
        if (list != null) {
            m33372f(c7725w3, list);
            m33368b(c7725w3, list);
            m33370d(c7725w3, list);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m33368b(C7725w3 c7725w3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Properties properties = (Properties) it.next();
            String strM33373g = m33373g(properties);
            if (strM33373g != null) {
                String strM33374h = m33374h(properties);
                if (strM33374h == null) {
                    strM33374h = "unknown";
                }
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Build tool found: %s, version %s", strM33373g, strM33374h);
                C7408d3.m32082d().m32084b(strM33373g, strM33374h);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m33369c(C7725w3 c7725w3, List list) {
        if (c7725w3.getBundleIds().isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String property = ((Properties) it.next()).getProperty("io.sentry.bundle-ids");
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Bundle IDs found: %s", property);
                if (property != null) {
                    for (String str : property.split(",", -1)) {
                        c7725w3.addBundleId(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m33370d(C7725w3 c7725w3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Properties properties = (Properties) it.next();
            String strM33377k = m33377k(properties);
            String strM33378l = m33378l(properties);
            String strM33375i = m33375i(properties);
            String strM33376j = m33376j(properties);
            if (strM33377k != null || strM33378l != null || strM33375i != null || strM33376j != null) {
                C7725w3.g distribution = c7725w3.getDistribution();
                if (strM33377k != null && !strM33377k.isEmpty() && distribution.f29966b.isEmpty()) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Distribution org slug found: %s", strM33377k);
                    distribution.f29966b = strM33377k;
                }
                if (strM33378l != null && !strM33378l.isEmpty() && distribution.f29967c.isEmpty()) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Distribution project slug found: %s", strM33378l);
                    distribution.f29967c = strM33378l;
                }
                if (strM33375i != null && !strM33375i.isEmpty() && distribution.f29965a.isEmpty()) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Distribution org auth token found", new Object[0]);
                    distribution.f29965a = strM33375i;
                }
                if (strM33376j == null || strM33376j.isEmpty() || distribution.f29969e != null) {
                    return;
                }
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Distribution build configuration found: %s", strM33376j);
                distribution.f29969e = strM33376j;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m33371e(C7725w3 c7725w3, List list) {
        if (c7725w3.getProguardUuid() == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strM33379m = m33379m((Properties) it.next());
                if (strM33379m != null) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Proguard UUID found: %s", strM33379m);
                    c7725w3.setProguardUuid(strM33379m);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m33372f(C7725w3 c7725w3, List list) {
        if (list != null) {
            m33369c(c7725w3, list);
            m33371e(c7725w3, list);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m33373g(Properties properties) {
        return properties.getProperty("io.sentry.build-tool");
    }

    /* JADX INFO: renamed from: h */
    public static String m33374h(Properties properties) {
        return properties.getProperty("io.sentry.build-tool-version");
    }

    /* JADX INFO: renamed from: i */
    private static String m33375i(Properties properties) {
        return properties.getProperty("io.sentry.distribution.auth-token");
    }

    /* JADX INFO: renamed from: j */
    private static String m33376j(Properties properties) {
        return properties.getProperty("io.sentry.distribution.build-configuration");
    }

    /* JADX INFO: renamed from: k */
    private static String m33377k(Properties properties) {
        return properties.getProperty("io.sentry.distribution.org-slug");
    }

    /* JADX INFO: renamed from: l */
    private static String m33378l(Properties properties) {
        return properties.getProperty("io.sentry.distribution.project-slug");
    }

    /* JADX INFO: renamed from: m */
    public static String m33379m(Properties properties) {
        return properties.getProperty("io.sentry.ProguardUuids");
    }
}
