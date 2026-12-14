package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7994c implements InterfaceC8486c {

    /* JADX INFO: renamed from: a */
    public static final C7994c f30710a = new C7994c();

    private C7994c() {
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
