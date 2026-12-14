package io.sentry.android.core;

import io.sentry.util.AbstractC7706w;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ApplicationNotResponding extends RuntimeException {
    private static final long serialVersionUID = 252541144579117016L;

    /* JADX INFO: renamed from: a */
    private final Thread f27894a;

    ApplicationNotResponding(String str, Thread thread) {
        super(str);
        Thread thread2 = (Thread) AbstractC7706w.m33458c(thread, "Thread must be provided.");
        this.f27894a = thread2;
        setStackTrace(thread2.getStackTrace());
    }

    /* JADX INFO: renamed from: a */
    public Thread m30925a() {
        return this.f27894a;
    }
}
