package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.C3874a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: androidx.lifecycle.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3718A implements C3874a.c {

    /* JADX INFO: renamed from: a */
    private final C3874a f14836a;

    /* JADX INFO: renamed from: b */
    private boolean f14837b;

    /* JADX INFO: renamed from: c */
    private Bundle f14838c;

    /* JADX INFO: renamed from: d */
    private final Lazy f14839d;

    /* JADX INFO: renamed from: androidx.lifecycle.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC3728J f14840a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3728J interfaceC3728J) {
            super(0);
            this.f14840a = interfaceC3728J;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3719B invoke() {
            return AbstractC3765z.m16315e(this.f14840a);
        }
    }

    public C3718A(C3874a savedStateRegistry, InterfaceC3728J viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f14836a = savedStateRegistry;
        this.f14839d = AbstractC8202g.m35228a(new a(viewModelStoreOwner));
    }

    /* JADX INFO: renamed from: c */
    private final C3719B m16167c() {
        return (C3719B) this.f14839d.getValue();
    }

    @Override // androidx.savedstate.C3874a.c
    /* JADX INFO: renamed from: a */
    public Bundle mo12689a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14838c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : m16167c().m16171f().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo12689a = ((C3764y) entry.getValue()).m16307c().mo12689a();
            if (!Intrinsics.m34617b(bundleMo12689a, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleMo12689a);
            }
        }
        this.f14837b = false;
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m16168b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m16169d();
        Bundle bundle = this.f14838c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f14838c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f14838c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f14838c = null;
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: d */
    public final void m16169d() {
        if (this.f14837b) {
            return;
        }
        Bundle bundleM17449b = this.f14836a.m17449b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14838c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleM17449b != null) {
            bundle.putAll(bundleM17449b);
        }
        this.f14838c = bundle;
        this.f14837b = true;
        m16167c();
    }
}
