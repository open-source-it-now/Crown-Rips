package p250U9;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: U9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2593h extends RuntimeException {

    /* JADX INFO: renamed from: a */
    private final transient CoroutineContext f9168a;

    public C2593h(CoroutineContext coroutineContext) {
        this.f9168a = coroutineContext;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return String.valueOf(this.f9168a);
    }
}
