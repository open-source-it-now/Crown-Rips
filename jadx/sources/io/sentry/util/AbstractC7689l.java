package io.sentry.util;

import io.sentry.C6950H;
import io.sentry.ILogger;
import io.sentry.hints.EnumC7447h;
import io.sentry.hints.InterfaceC7441b;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.hints.InterfaceC7444e;

/* JADX INFO: renamed from: io.sentry.util.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7689l {

    /* JADX INFO: renamed from: io.sentry.util.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        void accept(Object obj);
    }

    /* JADX INFO: renamed from: io.sentry.util.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo33291a(Object obj, Class cls);
    }

    /* JADX INFO: renamed from: c */
    public static C6950H m33394c(Object obj) {
        C6950H c6950h = new C6950H();
        m33404m(c6950h, obj);
        return c6950h;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC7447h m33395d(C6950H c6950h) {
        return (EnumC7447h) c6950h.m30441d("sentry:eventDropReason", EnumC7447h.class);
    }

    /* JADX INFO: renamed from: e */
    public static Object m33396e(C6950H c6950h) {
        return c6950h.m30440c("sentry:typeCheckHint");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m33397f(C6950H c6950h, Class cls) {
        return cls.isInstance(m33396e(c6950h));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m33398g(C6950H c6950h) {
        return Boolean.TRUE.equals(c6950h.m30441d("sentry:isFromHybridSdk", Boolean.class));
    }

    /* JADX INFO: renamed from: h */
    public static void m33399h(C6950H c6950h, Class cls, a aVar) {
        m33400i(c6950h, cls, aVar, new b() { // from class: io.sentry.util.j
            @Override // io.sentry.util.AbstractC7689l.b
            /* JADX INFO: renamed from: a */
            public final void mo33291a(Object obj, Class cls2) {
                AbstractC7689l.m33393b(obj, cls2);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static void m33400i(C6950H c6950h, Class cls, a aVar, b bVar) {
        Object objM33396e = m33396e(c6950h);
        if (!m33397f(c6950h, cls) || objM33396e == null) {
            bVar.mo33291a(objM33396e, cls);
        } else {
            aVar.accept(objM33396e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m33401j(C6950H c6950h, Class cls, final ILogger iLogger, a aVar) {
        m33400i(c6950h, cls, aVar, new b() { // from class: io.sentry.util.k
            @Override // io.sentry.util.AbstractC7689l.b
            /* JADX INFO: renamed from: a */
            public final void mo33291a(Object obj, Class cls2) {
                AbstractC7700t.m33429a(cls2, obj, iLogger);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static void m33402k(C6950H c6950h, EnumC7447h enumC7447h) {
        c6950h.m30447k("sentry:eventDropReason", enumC7447h);
    }

    /* JADX INFO: renamed from: l */
    public static void m33403l(C6950H c6950h, String str) {
        if (str.startsWith("sentry.javascript") || str.startsWith("sentry.dart") || str.startsWith("sentry.dotnet")) {
            c6950h.m30447k("sentry:isFromHybridSdk", Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m33404m(C6950H c6950h, Object obj) {
        c6950h.m30447k("sentry:typeCheckHint", obj);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m33405n(C6950H c6950h) {
        return !(m33397f(c6950h, InterfaceC7444e.class) || m33397f(c6950h, InterfaceC7442c.class)) || m33397f(c6950h, InterfaceC7441b.class);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m33393b(Object obj, Class cls) {
    }
}
