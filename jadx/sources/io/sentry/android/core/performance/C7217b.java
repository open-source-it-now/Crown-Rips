package io.sentry.android.core.performance;

import android.os.Looper;
import android.os.SystemClock;
import io.sentry.AbstractC7523o2;
import io.sentry.EnumC7034X3;
import io.sentry.EnumC7521o0;
import io.sentry.InterfaceC7435h0;
import io.sentry.android.core.AbstractC7241x;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.performance.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7217b {

    /* JADX INFO: renamed from: a */
    private final String f28374a;

    /* JADX INFO: renamed from: b */
    private AbstractC7523o2 f28375b = null;

    /* JADX INFO: renamed from: c */
    private AbstractC7523o2 f28376c = null;

    /* JADX INFO: renamed from: d */
    private InterfaceC7435h0 f28377d = null;

    /* JADX INFO: renamed from: e */
    private InterfaceC7435h0 f28378e = null;

    public C7217b(String str) {
        this.f28374a = str;
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC7435h0 m31389d(InterfaceC7435h0 interfaceC7435h0, String str, AbstractC7523o2 abstractC7523o2) {
        InterfaceC7435h0 interfaceC7435h0Mo30510g = interfaceC7435h0.mo30510g("activity.load", str, abstractC7523o2, EnumC7521o0.SENTRY);
        m31390f(interfaceC7435h0Mo30510g);
        return interfaceC7435h0Mo30510g;
    }

    /* JADX INFO: renamed from: f */
    private void m31390f(InterfaceC7435h0 interfaceC7435h0) {
        interfaceC7435h0.mo30506c("thread.id", Long.valueOf(Looper.getMainLooper().getThread().getId()));
        interfaceC7435h0.mo30506c("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        interfaceC7435h0.mo30506c("ui.contributes_to_ttid", bool);
        interfaceC7435h0.mo30506c("ui.contributes_to_ttfd", bool);
    }

    /* JADX INFO: renamed from: a */
    public void m31391a() {
        InterfaceC7435h0 interfaceC7435h0 = this.f28377d;
        if (interfaceC7435h0 != null && !interfaceC7435h0.mo30504a()) {
            this.f28377d.mo30508e(EnumC7034X3.CANCELLED);
        }
        this.f28377d = null;
        InterfaceC7435h0 interfaceC7435h1 = this.f28378e;
        if (interfaceC7435h1 != null && !interfaceC7435h1.mo30504a()) {
            this.f28378e.mo30508e(EnumC7034X3.CANCELLED);
        }
        this.f28378e = null;
    }

    /* JADX INFO: renamed from: b */
    public void m31392b(InterfaceC7435h0 interfaceC7435h0) {
        if (this.f28375b == null || interfaceC7435h0 == null) {
            return;
        }
        InterfaceC7435h0 interfaceC7435h0M31389d = m31389d(interfaceC7435h0, this.f28374a + ".onCreate", this.f28375b);
        this.f28377d = interfaceC7435h0M31389d;
        interfaceC7435h0M31389d.mo30511h();
    }

    /* JADX INFO: renamed from: c */
    public void m31393c(InterfaceC7435h0 interfaceC7435h0) {
        if (this.f28376c == null || interfaceC7435h0 == null) {
            return;
        }
        InterfaceC7435h0 interfaceC7435h0M31389d = m31389d(interfaceC7435h0, this.f28374a + ".onStart", this.f28376c);
        this.f28378e = interfaceC7435h0M31389d;
        interfaceC7435h0M31389d.mo30511h();
    }

    /* JADX INFO: renamed from: e */
    public void m31394e() {
        InterfaceC7435h0 interfaceC7435h0 = this.f28377d;
        if (interfaceC7435h0 == null || this.f28378e == null) {
            return;
        }
        AbstractC7523o2 abstractC7523o2Mo30520q = interfaceC7435h0.mo30520q();
        AbstractC7523o2 abstractC7523o2Mo30520q2 = this.f28378e.mo30520q();
        if (abstractC7523o2Mo30520q == null || abstractC7523o2Mo30520q2 == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC7523o2 abstractC7523o2M31486a = AbstractC7241x.m31486a();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long millis = timeUnit.toMillis(abstractC7523o2M31486a.mo32505b(this.f28377d.mo30523t()));
        long millis2 = timeUnit.toMillis(abstractC7523o2M31486a.mo32505b(abstractC7523o2Mo30520q));
        long millis3 = timeUnit.toMillis(abstractC7523o2M31486a.mo32505b(this.f28378e.mo30523t()));
        long millis4 = timeUnit.toMillis(abstractC7523o2M31486a.mo32505b(abstractC7523o2Mo30520q2));
        C7218c c7218c = new C7218c();
        c7218c.m31398b().m31442s(this.f28377d.getDescription(), timeUnit.toMillis(this.f28377d.mo30523t().mo31898f()), jUptimeMillis - millis, jUptimeMillis - millis2);
        c7218c.m31399c().m31442s(this.f28378e.getDescription(), timeUnit.toMillis(this.f28378e.mo30523t().mo31898f()), jUptimeMillis - millis3, jUptimeMillis - millis4);
        C7223h.m31405q().m31406e(c7218c);
    }

    /* JADX INFO: renamed from: g */
    public void m31395g(AbstractC7523o2 abstractC7523o2) {
        this.f28375b = abstractC7523o2;
    }

    /* JADX INFO: renamed from: h */
    public void m31396h(AbstractC7523o2 abstractC7523o2) {
        this.f28376c = abstractC7523o2;
    }
}
