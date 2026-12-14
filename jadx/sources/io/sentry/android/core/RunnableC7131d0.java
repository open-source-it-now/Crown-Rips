package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.C6950H;
import io.sentry.C7023V2;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7046a0;
import io.sentry.cache.C7366f;
import io.sentry.cache.InterfaceC7367g;
import io.sentry.hints.AbstractC7443d;
import io.sentry.protocol.C7574x;
import io.sentry.transport.InterfaceC7651o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p169O0.AbstractC1766d;

/* JADX INFO: renamed from: io.sentry.android.core.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC7131d0 implements Runnable {

    /* JADX INFO: renamed from: f */
    static final long f28133f = TimeUnit.DAYS.toMillis(91);

    /* JADX INFO: renamed from: a */
    private final Context f28134a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7046a0 f28135b;

    /* JADX INFO: renamed from: c */
    private final SentryAndroidOptions f28136c;

    /* JADX INFO: renamed from: d */
    private final a f28137d;

    /* JADX INFO: renamed from: e */
    private final long f28138e;

    /* JADX INFO: renamed from: io.sentry.android.core.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        int mo30900a();

        /* JADX INFO: renamed from: b */
        Long mo30901b();

        /* JADX INFO: renamed from: c */
        String mo30902c();

        /* JADX INFO: renamed from: d */
        boolean mo30903d();

        /* JADX INFO: renamed from: e */
        b mo30904e(ApplicationExitInfo applicationExitInfo, boolean z10);
    }

    /* JADX INFO: renamed from: io.sentry.android.core.d0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final C7023V2 f28139a;

        /* JADX INFO: renamed from: b */
        private final C6950H f28140b;

        /* JADX INFO: renamed from: c */
        private final AbstractC7443d f28141c;

        b(C7023V2 c7023v2, C6950H c6950h, AbstractC7443d abstractC7443d) {
            this.f28139a = c7023v2;
            this.f28140b = c6950h;
            this.f28141c = abstractC7443d;
        }

        /* JADX INFO: renamed from: a */
        public C7023V2 m31134a() {
            return this.f28139a;
        }

        /* JADX INFO: renamed from: b */
        public AbstractC7443d m31135b() {
            return this.f28141c;
        }

        /* JADX INFO: renamed from: c */
        public C6950H m31136c() {
            return this.f28140b;
        }
    }

    RunnableC7131d0(Context context, InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions, InterfaceC7651o interfaceC7651o, a aVar) {
        this.f28134a = AbstractC7205k0.m31348g(context);
        this.f28135b = interfaceC7046a0;
        this.f28136c = sentryAndroidOptions;
        this.f28137d = aVar;
        this.f28138e = interfaceC7651o.mo31068a() - f28133f;
    }

    /* JADX INFO: renamed from: a */
    private ApplicationExitInfo m31130a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM6991a = AbstractC1766d.m6991a(it.next());
            if (applicationExitInfoM6991a.getReason() == this.f28137d.mo30900a()) {
                it.remove();
                return applicationExitInfoM6991a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m31131b(ApplicationExitInfo applicationExitInfo, boolean z10) {
        AbstractC7443d abstractC7443dM31135b;
        b bVarMo30904e = this.f28137d.mo30904e(applicationExitInfo, z10);
        if (bVarMo30904e == null || this.f28135b.mo30570y(bVarMo30904e.m31134a(), bVarMo30904e.m31136c()).equals(C7574x.f29569b) || (abstractC7443dM31135b = bVarMo30904e.m31135b()) == null || abstractC7443dM31135b.mo31484e()) {
            return;
        }
        this.f28136c.getLogger().mo30530c(EnumC7422f3.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", this.f28137d.mo30902c(), bVarMo30904e.m31134a().m32353G());
    }

    /* JADX INFO: renamed from: c */
    private void m31132c(List list, Long l10) {
        Collections.reverse(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM6991a = AbstractC1766d.m6991a(it.next());
            if (applicationExitInfoM6991a.getReason() == this.f28137d.mo30900a()) {
                if (applicationExitInfoM6991a.getTimestamp() < this.f28138e) {
                    this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "%s happened too long ago %s.", this.f28137d.mo30902c(), applicationExitInfoM6991a);
                } else if (l10 == null || applicationExitInfoM6991a.getTimestamp() > l10.longValue()) {
                    m31131b(applicationExitInfoM6991a, false);
                } else {
                    this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "%s has already been reported %s.", this.f28137d.mo30902c(), applicationExitInfoM6991a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m31133d() {
        InterfaceC7367g envelopeDiskCache = this.f28136c.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof C7366f) && this.f28136c.isEnableAutoSessionTracking()) {
            C7366f c7366f = (C7366f) envelopeDiskCache;
            if (c7366f.m31944H()) {
                return;
            }
            this.f28136c.getLogger().mo30530c(EnumC7422f3.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
            c7366f.m31945x();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ActivityManager activityManager = (ActivityManager) this.f28134a.getSystemService("activity");
        if (activityManager == null) {
            this.f28136c.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
            return;
        }
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.isEmpty()) {
            this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "No records in historical exit reasons.", new Object[0]);
            return;
        }
        m31133d();
        ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
        Long lMo30901b = this.f28137d.mo30901b();
        ApplicationExitInfo applicationExitInfoM31130a = m31130a(arrayList);
        if (applicationExitInfoM31130a == null) {
            this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "No %ss have been found in the historical exit reasons list.", this.f28137d.mo30902c());
            return;
        }
        if (applicationExitInfoM31130a.getTimestamp() < this.f28138e) {
            this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Latest %s happened too long ago, returning early.", this.f28137d.mo30902c());
            return;
        }
        if (lMo30901b != null && applicationExitInfoM31130a.getTimestamp() <= lMo30901b.longValue()) {
            this.f28136c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Latest %s has already been reported, returning early.", this.f28137d.mo30902c());
            return;
        }
        if (this.f28137d.mo30903d()) {
            m31132c(arrayList, lMo30901b);
        }
        m31131b(applicationExitInfoM31130a, true);
    }
}
