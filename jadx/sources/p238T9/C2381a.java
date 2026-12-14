package p238T9;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: T9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2381a extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient Object f8185a;

    public C2381a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f8185a = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
