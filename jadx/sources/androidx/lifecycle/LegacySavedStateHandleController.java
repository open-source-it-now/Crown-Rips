package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.C3874a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p552t0.InterfaceC9022d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* JADX INFO: renamed from: a */
    public static final LegacySavedStateHandleController f14877a = new LegacySavedStateHandleController();

    /* JADX INFO: renamed from: androidx.lifecycle.LegacySavedStateHandleController$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3731a implements C3874a.a {
        @Override // androidx.savedstate.C3874a.a
        /* JADX INFO: renamed from: a */
        public void mo16209a(InterfaceC9022d owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof InterfaceC3728J)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            C3727I viewModelStore = ((InterfaceC3728J) owner).getViewModelStore();
            C3874a savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = viewModelStore.m16202c().iterator();
            while (it.hasNext()) {
                AbstractC3724F abstractC3724FM16201b = viewModelStore.m16201b((String) it.next());
                Intrinsics.m34619d(abstractC3724FM16201b);
                LegacySavedStateHandleController.m16206a(abstractC3724FM16201b, savedStateRegistry, owner.getLifecycle());
            }
            if (viewModelStore.m16202c().isEmpty()) {
                return;
            }
            savedStateRegistry.m17455i(C3731a.class);
        }
    }

    private LegacySavedStateHandleController() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m16206a(AbstractC3724F viewModel, C3874a registry, AbstractC3745f lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.m16187c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.getIsAttached()) {
            return;
        }
        savedStateHandleController.m16247b(registry, lifecycle);
        f14877a.m16208c(registry, lifecycle);
    }

    /* JADX INFO: renamed from: b */
    public static final SavedStateHandleController m16207b(C3874a registry, AbstractC3745f lifecycle, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.m34619d(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C3764y.f14960f.m16309a(registry.m17449b(str), bundle));
        savedStateHandleController.m16247b(registry, lifecycle);
        f14877a.m16208c(registry, lifecycle);
        return savedStateHandleController;
    }

    /* JADX INFO: renamed from: c */
    private final void m16208c(final C3874a c3874a, final AbstractC3745f abstractC3745f) {
        AbstractC3745f.b bVarMo16259b = abstractC3745f.mo16259b();
        if (bVarMo16259b == AbstractC3745f.b.INITIALIZED || bVarMo16259b.m16270b(AbstractC3745f.b.STARTED)) {
            c3874a.m17455i(C3731a.class);
        } else {
            abstractC3745f.mo16258a(new InterfaceC3748i() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.InterfaceC3748i
                /* JADX INFO: renamed from: a */
                public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == AbstractC3745f.a.ON_START) {
                        abstractC3745f.mo16261d(this);
                        c3874a.m17455i(LegacySavedStateHandleController.C3731a.class);
                    }
                }
            });
        }
    }
}
