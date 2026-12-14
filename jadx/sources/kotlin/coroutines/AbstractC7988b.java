package kotlin.coroutines;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7988b implements CoroutineContext.InterfaceC7986b {

    /* JADX INFO: renamed from: a */
    private final Function1 f30701a;

    /* JADX INFO: renamed from: b */
    private final CoroutineContext.InterfaceC7986b f30702b;

    public AbstractC7988b(CoroutineContext.InterfaceC7986b baseKey, Function1 safeCast) {
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        this.f30701a = safeCast;
        this.f30702b = baseKey instanceof AbstractC7988b ? ((AbstractC7988b) baseKey).f30702b : baseKey;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m34568a(CoroutineContext.InterfaceC7986b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return key == this || this.f30702b == key;
    }

    /* JADX INFO: renamed from: b */
    public final CoroutineContext.Element m34569b(CoroutineContext.Element element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return (CoroutineContext.Element) this.f30701a.invoke(element);
    }
}
