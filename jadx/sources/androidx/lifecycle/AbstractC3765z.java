package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.C3874a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p440k0.AbstractC7814a;
import p440k0.C7816c;
import p552t0.InterfaceC9022d;

/* JADX INFO: renamed from: androidx.lifecycle.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3765z {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7814a.b f14967a = new b();

    /* JADX INFO: renamed from: b */
    public static final AbstractC7814a.b f14968b = new c();

    /* JADX INFO: renamed from: c */
    public static final AbstractC7814a.b f14969c = new a();

    /* JADX INFO: renamed from: androidx.lifecycle.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements AbstractC7814a.b {
        a() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements AbstractC7814a.b {
        b() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements AbstractC7814a.b {
        c() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.z$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final d f14970a = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3719B invoke(AbstractC7814a initializer) {
            Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
            return new C3719B();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C3764y m16311a(AbstractC7814a abstractC7814a) {
        Intrinsics.checkNotNullParameter(abstractC7814a, "<this>");
        InterfaceC9022d interfaceC9022d = (InterfaceC9022d) abstractC7814a.mo33953a(f14967a);
        if (interfaceC9022d == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC3728J interfaceC3728J = (InterfaceC3728J) abstractC7814a.mo33953a(f14968b);
        if (interfaceC3728J == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC7814a.mo33953a(f14969c);
        String str = (String) abstractC7814a.mo33953a(C3725G.c.f14874d);
        if (str != null) {
            return m16312b(interfaceC9022d, interfaceC3728J, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* JADX INFO: renamed from: b */
    private static final C3764y m16312b(InterfaceC9022d interfaceC9022d, InterfaceC3728J interfaceC3728J, String str, Bundle bundle) {
        C3718A c3718aM16314d = m16314d(interfaceC9022d);
        C3719B c3719bM16315e = m16315e(interfaceC3728J);
        C3764y c3764y = (C3764y) c3719bM16315e.m16171f().get(str);
        if (c3764y != null) {
            return c3764y;
        }
        C3764y c3764yM16309a = C3764y.f14960f.m16309a(c3718aM16314d.m16168b(str), bundle);
        c3719bM16315e.m16171f().put(str, c3764yM16309a);
        return c3764yM16309a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m16313c(InterfaceC9022d interfaceC9022d) {
        Intrinsics.checkNotNullParameter(interfaceC9022d, "<this>");
        AbstractC3745f.b bVarMo16259b = interfaceC9022d.getLifecycle().mo16259b();
        if (bVarMo16259b != AbstractC3745f.b.INITIALIZED && bVarMo16259b != AbstractC3745f.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC9022d.getSavedStateRegistry().m17450c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            C3718A c3718a = new C3718A(interfaceC9022d.getSavedStateRegistry(), (InterfaceC3728J) interfaceC9022d);
            interfaceC9022d.getSavedStateRegistry().m17454h("androidx.lifecycle.internal.SavedStateHandlesProvider", c3718a);
            interfaceC9022d.getLifecycle().mo16258a(new SavedStateHandleAttacher(c3718a));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final C3718A m16314d(InterfaceC9022d interfaceC9022d) {
        Intrinsics.checkNotNullParameter(interfaceC9022d, "<this>");
        C3874a.c cVarM17450c = interfaceC9022d.getSavedStateRegistry().m17450c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C3718A c3718a = cVarM17450c instanceof C3718A ? (C3718A) cVarM17450c : null;
        if (c3718a != null) {
            return c3718a;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    /* JADX INFO: renamed from: e */
    public static final C3719B m16315e(InterfaceC3728J interfaceC3728J) {
        Intrinsics.checkNotNullParameter(interfaceC3728J, "<this>");
        C7816c c7816c = new C7816c();
        c7816c.m33955a(C8010F.m34599b(C3719B.class), d.f14970a);
        return (C3719B) new C3725G(interfaceC3728J, c7816c.m33956b()).m16190b("androidx.lifecycle.internal.SavedStateHandlesVM", C3719B.class);
    }
}
