package io.sentry;

import io.sentry.util.AbstractC7706w;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.D1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6932D1 {

    /* JADX INFO: renamed from: a */
    private final C7423f4 f27510a;

    /* JADX INFO: renamed from: b */
    private final Double f27511b;

    /* JADX INFO: renamed from: c */
    private final Map f27512c;

    public C6932D1(C7423f4 c7423f4, AbstractC7476j abstractC7476j, Double d10, Map map) {
        this.f27510a = (C7423f4) AbstractC7706w.m33458c(c7423f4, "transactionContexts is required");
        this.f27511b = d10;
        this.f27512c = map == null ? Collections.EMPTY_MAP : map;
    }

    /* JADX INFO: renamed from: a */
    public Double m30288a() {
        return this.f27511b;
    }

    /* JADX INFO: renamed from: b */
    public C7423f4 m30289b() {
        return this.f27510a;
    }
}
