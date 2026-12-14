package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34231d2 = {"Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;", "Landroidx/lifecycle/i;", "", "Landroidx/lifecycle/d;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/d;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/f$a;", "event", "", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V", "[Landroidx/lifecycle/d;", "lifecycle-common"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class CompositeGeneratedAdaptersObserver implements InterfaceC3748i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InterfaceC3743d[] generatedAdapters;

    public CompositeGeneratedAdaptersObserver(InterfaceC3743d[] generatedAdapters) {
        Intrinsics.checkNotNullParameter(generatedAdapters, "generatedAdapters");
        this.generatedAdapters = generatedAdapters;
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        new C3757r();
        InterfaceC3743d[] interfaceC3743dArr = this.generatedAdapters;
        if (interfaceC3743dArr.length > 0) {
            InterfaceC3743d interfaceC3743d = interfaceC3743dArr[0];
            throw null;
        }
        if (interfaceC3743dArr.length <= 0) {
            return;
        }
        InterfaceC3743d interfaceC3743d2 = interfaceC3743dArr[0];
        throw null;
    }
}
