package io.sentry;

import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7706w;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.q2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7580q2 {

    /* JADX INFO: renamed from: a */
    private final C7585r2 f29583a;

    /* JADX INFO: renamed from: b */
    private final Iterable f29584b;

    public C7580q2(C7585r2 c7585r2, Iterable iterable) {
        this.f29583a = (C7585r2) AbstractC7706w.m33458c(c7585r2, "SentryEnvelopeHeader is required.");
        this.f29584b = (Iterable) AbstractC7706w.m33458c(iterable, "SentryEnvelope items are required.");
    }

    /* JADX INFO: renamed from: a */
    public static C7580q2 m32967a(InterfaceC7419f0 interfaceC7419f0, C6974L3 c6974l3, C7568r c7568r) {
        AbstractC7706w.m33458c(interfaceC7419f0, "Serializer is required.");
        AbstractC7706w.m33458c(c6974l3, "session is required.");
        return new C7580q2(null, c7568r, C7012T2.m30696K(interfaceC7419f0, c6974l3));
    }

    /* JADX INFO: renamed from: b */
    public C7585r2 m32968b() {
        return this.f29583a;
    }

    /* JADX INFO: renamed from: c */
    public Iterable m32969c() {
        return this.f29584b;
    }

    public C7580q2(C7574x c7574x, C7568r c7568r, C7012T2 c7012t2) {
        AbstractC7706w.m33458c(c7012t2, "SentryEnvelopeItem is required.");
        this.f29583a = new C7585r2(c7574x, c7568r);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(c7012t2);
        this.f29584b = arrayList;
    }
}
