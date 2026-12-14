package io.sentry.android.core.cache;

import io.sentry.C6950H;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrV2Integration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.TombstoneIntegration;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.core.performance.C7224i;
import io.sentry.cache.C7366f;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.runtime.InterfaceC7697a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.cache.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7129f extends C7366f {

    /* JADX INFO: renamed from: q */
    private static final List f28127q = Arrays.asList(new a(AnrV2Integration.C7054a.class, "ANR", "last_anr_report", new a.InterfaceC9616a() { // from class: io.sentry.android.core.cache.a
        @Override // io.sentry.android.core.cache.C7129f.a.InterfaceC9616a
        public final Long extract(Object obj) {
            return ((AnrV2Integration.C7054a) obj).mo30894a();
        }
    }), new a(TombstoneIntegration.C7103a.class, "Tombstone", "last_tombstone_report", new a.InterfaceC9616a() { // from class: io.sentry.android.core.cache.b
        @Override // io.sentry.android.core.cache.C7129f.a.InterfaceC9616a
        public final Long extract(Object obj) {
            return ((TombstoneIntegration.C7103a) obj).mo31036a();
        }
    }));

    /* JADX INFO: renamed from: p */
    private final InterfaceC7651o f28128p;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.sentry.android.core.cache.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final Class f28129a;

        /* JADX INFO: renamed from: b */
        private final String f28130b;

        /* JADX INFO: renamed from: c */
        private final String f28131c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC9616a f28132d;

        /* JADX INFO: renamed from: io.sentry.android.core.cache.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        interface InterfaceC9616a {
            Long extract(Object obj);
        }

        a(Class cls, String str, String str2, InterfaceC9616a interfaceC9616a) {
            this.f28129a = cls;
            this.f28130b = str;
            this.f28131c = str2;
            this.f28132d = interfaceC9616a;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m31128a(a aVar, SentryAndroidOptions sentryAndroidOptions, C7129f c7129f, Object obj) {
            Long lExtract = aVar.f28132d.extract(obj);
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Writing last reported %s marker with timestamp %d", aVar.f28130b, lExtract);
            c7129f.m31125W(lExtract, aVar.f28131c, aVar.f28130b);
        }

        /* JADX INFO: renamed from: b */
        void m31129b(final C7129f c7129f, C6950H c6950h, final SentryAndroidOptions sentryAndroidOptions) {
            AbstractC7689l.m33399h(c6950h, this.f28129a, new AbstractC7689l.a() { // from class: io.sentry.android.core.cache.e
                @Override // io.sentry.util.AbstractC7689l.a
                public final void accept(Object obj) {
                    C7129f.a.m31128a(this.f28124a, sentryAndroidOptions, c7129f, obj);
                }
            });
        }
    }

    public C7129f(SentryAndroidOptions sentryAndroidOptions) {
        this(sentryAndroidOptions, C7181f.m31303b());
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m31120Q(C7725w3 c7725w3) {
        String outboxPath = c7725w3.getOutboxPath();
        if (outboxPath == null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
            return false;
        }
        final File file = new File(outboxPath, "startup_crash");
        try {
            boolean zBooleanValue = ((Boolean) c7725w3.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.cache.c
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return Boolean.valueOf(file.exists());
                }
            })).booleanValue();
            if (!zBooleanValue || ((Boolean) c7725w3.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.cache.d
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return Boolean.valueOf(file.delete());
                }
            })).booleanValue()) {
                return zBooleanValue;
            }
            c7725w3.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
            return zBooleanValue;
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: R */
    public static Long m31121R(C7725w3 c7725w3) {
        return m31122S(c7725w3, "last_anr_report", "ANR");
    }

    /* JADX INFO: renamed from: S */
    private static Long m31122S(C7725w3 c7725w3, String str, String str2) {
        File file = new File((String) AbstractC7706w.m33458c(c7725w3.getCacheDirPath(), "Cache dir path should be set for getting " + str2 + "s reported"), str);
        try {
            String strM33391c = AbstractC7686i.m33391c(file);
            if (strM33391c != null && !strM33391c.equals("null")) {
                return Long.valueOf(Long.parseLong(strM33391c.trim()));
            }
            return null;
        } catch (Throwable th) {
            if (th instanceof FileNotFoundException) {
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Last " + str2 + " marker does not exist. %s.", file.getAbsolutePath());
            } else {
                c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Error reading last " + str2 + " marker", th);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    public static Long m31123T(C7725w3 c7725w3) {
        return m31122S(c7725w3, "last_tombstone_report", "Tombstone");
    }

    /* JADX INFO: renamed from: V */
    private boolean m31124V(C7580q2 c7580q2, C6950H c6950h) {
        boolean zMo31127x0 = super.mo31127x0(c7580q2, c6950h);
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f28972a;
        C7224i c7224iM31417r = C7223h.m31405q().m31417r();
        if (AbstractC7689l.m33397f(c6950h, UncaughtExceptionHandlerIntegration.C7019a.class) && c7224iM31417r.m31438o()) {
            long jMo31068a = this.f28128p.mo31068a() - c7224iM31417r.m31435l();
            if (jMo31068a <= sentryAndroidOptions.getStartupCrashDurationThresholdMillis()) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Startup Crash detected %d milliseconds after SDK init. Writing a startup crash marker file to disk.", Long.valueOf(jMo31068a));
                m31126X();
            }
        }
        Iterator it = f28127q.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m31129b(this, c6950h, sentryAndroidOptions);
        }
        return zMo31127x0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m31125W(Long l10, String str, String str2) {
        String cacheDirPath = this.f28972a.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Cache dir path is null, the " + str2 + " marker will not be written", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(cacheDirPath, str));
            try {
                fileOutputStream.write(String.valueOf(l10).getBytes(f28971e));
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error writing the " + str2 + " marker to the disk", th3);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m31126X() {
        String outboxPath = this.f28972a.getOutboxPath();
        if (outboxPath == null) {
            this.f28972a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Outbox path is null, the startup crash marker file will not be written", new Object[0]);
            return;
        }
        try {
            new File(outboxPath, "startup_crash").createNewFile();
        } catch (Throwable th) {
            this.f28972a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error writing the startup crash marker file to the disk", th);
        }
    }

    @Override // io.sentry.cache.C7366f, io.sentry.cache.InterfaceC7367g
    /* JADX INFO: renamed from: x0 */
    public boolean mo31127x0(C7580q2 c7580q2, C6950H c6950h) {
        return m31124V(c7580q2, c6950h);
    }

    C7129f(SentryAndroidOptions sentryAndroidOptions, InterfaceC7651o interfaceC7651o) {
        super(sentryAndroidOptions, (String) AbstractC7706w.m33458c(sentryAndroidOptions.getCacheDirPath(), "cacheDirPath must not be null"), sentryAndroidOptions.getMaxCacheItems());
        this.f28128p = interfaceC7651o;
    }
}
