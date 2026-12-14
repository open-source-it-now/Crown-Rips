package io.sentry.cache;

import io.sentry.C7725w3;
import io.sentry.InterfaceC7009T;
import io.sentry.InterfaceC7583r0;
import io.sentry.protocol.C7568r;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.cache.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7368h implements InterfaceC7009T {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28981a;

    public C7368h(C7725w3 c7725w3) {
        this.f28981a = c7725w3;
    }

    /* JADX INFO: renamed from: a */
    private void m31946a(String str) {
        AbstractC7364d.m31926a(this.f28981a, ".options-cache", str);
    }

    /* JADX INFO: renamed from: b */
    public static Object m31947b(C7725w3 c7725w3, String str, Class cls) {
        return m31948c(c7725w3, str, cls, null);
    }

    /* JADX INFO: renamed from: c */
    public static Object m31948c(C7725w3 c7725w3, String str, Class cls, InterfaceC7583r0 interfaceC7583r0) {
        return AbstractC7364d.m31928c(c7725w3, ".options-cache", str, cls, interfaceC7583r0);
    }

    /* JADX INFO: renamed from: d */
    private void m31949d(Object obj, String str) {
        AbstractC7364d.m31929d(this.f28981a, obj, ".options-cache", str);
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: e */
    public void mo30678e(Map map) {
        m31949d(map, "tags.json");
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: f */
    public void mo30679f(C7568r c7568r) {
        if (c7568r == null) {
            m31946a("sdk-version.json");
        } else {
            m31949d(c7568r, "sdk-version.json");
        }
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: g */
    public void mo30680g(String str) {
        if (str == null) {
            m31946a("dist.json");
        } else {
            m31949d(str, "dist.json");
        }
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: h */
    public void mo30681h(Double d10) {
        if (d10 == null) {
            m31946a("replay-error-sample-rate.json");
        } else {
            m31949d(d10.toString(), "replay-error-sample-rate.json");
        }
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: i */
    public void mo30682i(String str) {
        if (str == null) {
            m31946a("environment.json");
        } else {
            m31949d(str, "environment.json");
        }
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: j */
    public void mo30683j(String str) {
        if (str == null) {
            m31946a("proguard-uuid.json");
        } else {
            m31949d(str, "proguard-uuid.json");
        }
    }

    @Override // io.sentry.InterfaceC7009T
    /* JADX INFO: renamed from: k */
    public void mo30684k(String str) {
        if (str == null) {
            m31946a("release.json");
        } else {
            m31949d(str, "release.json");
        }
    }
}
