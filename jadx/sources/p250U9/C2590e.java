package p250U9;

import kotlin.coroutines.CoroutineContext;
import p190P9.InterfaceC1956O;

/* JADX INFO: renamed from: U9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2590e implements InterfaceC1956O {

    /* JADX INFO: renamed from: a */
    private final CoroutineContext f9166a;

    public C2590e(CoroutineContext coroutineContext) {
        this.f9166a = coroutineContext;
    }

    @Override // p190P9.InterfaceC1956O
    /* JADX INFO: renamed from: j */
    public CoroutineContext mo7652j() {
        return this.f9166a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + mo7652j() + ')';
    }
}
