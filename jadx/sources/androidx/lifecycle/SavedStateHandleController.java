package androidx.lifecycle;

import androidx.savedstate.C3874a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34231d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/i;", "", "key", "Landroidx/lifecycle/y;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/y;)V", "Landroidx/savedstate/a;", "registry", "Landroidx/lifecycle/f;", "lifecycle", "", "b", "(Landroidx/savedstate/a;Landroidx/lifecycle/f;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/f$a;", "event", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V", "Ljava/lang/String;", "Landroidx/lifecycle/y;", "c", "()Landroidx/lifecycle/y;", "", "<set-?>", "Z", "d", "()Z", "isAttached", "lifecycle-viewmodel-savedstate_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class SavedStateHandleController implements InterfaceC3748i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C3764y handle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isAttached;

    public SavedStateHandleController(String key, C3764y handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.key = key;
        this.handle = handle;
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC3745f.a.ON_DESTROY) {
            this.isAttached = false;
            source.getLifecycle().mo16261d(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16247b(C3874a registry, AbstractC3745f lifecycle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.isAttached) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.isAttached = true;
        lifecycle.mo16258a(this);
        registry.m17454h(this.key, this.handle.m16307c());
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C3764y getHandle() {
        return this.handle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }
}
