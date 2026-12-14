package io.sentry.exception;

import io.sentry.protocol.C7559l;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.exception.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7416a extends RuntimeException {
    private static final long serialVersionUID = 142345454265713915L;

    /* JADX INFO: renamed from: a */
    private final C7559l f29094a;

    /* JADX INFO: renamed from: b */
    private final Throwable f29095b;

    /* JADX INFO: renamed from: c */
    private final Thread f29096c;

    /* JADX INFO: renamed from: d */
    private final boolean f29097d;

    public C7416a(C7559l c7559l, Throwable th, Thread thread, boolean z10) {
        this.f29094a = (C7559l) AbstractC7706w.m33458c(c7559l, "Mechanism is required.");
        this.f29095b = (Throwable) AbstractC7706w.m33458c(th, "Throwable is required.");
        this.f29096c = (Thread) AbstractC7706w.m33458c(thread, "Thread is required.");
        this.f29097d = z10;
    }

    /* JADX INFO: renamed from: a */
    public C7559l m32128a() {
        return this.f29094a;
    }

    /* JADX INFO: renamed from: b */
    public Thread m32129b() {
        return this.f29096c;
    }

    /* JADX INFO: renamed from: c */
    public Throwable m32130c() {
        return this.f29095b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m32131d() {
        return this.f29097d;
    }

    public C7416a(C7559l c7559l, Throwable th, Thread thread) {
        this(c7559l, th, thread, false);
    }
}
