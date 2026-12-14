package io.sentry.featureflags;

import io.sentry.InterfaceC7411e0;
import io.sentry.protocol.C7553f;
import io.sentry.protocol.C7554g;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.featureflags.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7427d implements InterfaceC7425b {

    /* JADX INFO: renamed from: a */
    private Map f29118a = null;

    /* JADX INFO: renamed from: b */
    private final C7678a f29119b = new C7678a();

    private C7427d() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7425b m32156a() {
        return new C7427d();
    }

    @Override // io.sentry.featureflags.InterfaceC7425b
    /* JADX INFO: renamed from: g */
    public C7554g mo32154g() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29119b.m33360a();
        try {
            Map map = this.f29118a;
            if (map != null && !map.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f29118a.size());
                for (Map.Entry entry : this.f29118a.entrySet()) {
                    arrayList.add(new C7553f((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                C7554g c7554g = new C7554g(arrayList);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                return c7554g;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return null;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.InterfaceC7425b
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7425b m40417clone() {
        return m32156a();
    }
}
