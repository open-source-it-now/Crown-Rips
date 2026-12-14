package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import androidx.savedstate.C3874a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p464m.C8244b;
import p552t0.InterfaceC9022d;

/* JADX INFO: renamed from: androidx.savedstate.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3874a {

    /* JADX INFO: renamed from: g */
    private static final b f15636g = new b(null);

    /* JADX INFO: renamed from: b */
    private boolean f15638b;

    /* JADX INFO: renamed from: c */
    private Bundle f15639c;

    /* JADX INFO: renamed from: d */
    private boolean f15640d;

    /* JADX INFO: renamed from: e */
    private Recreator.C3873b f15641e;

    /* JADX INFO: renamed from: a */
    private final C8244b f15637a = new C8244b();

    /* JADX INFO: renamed from: f */
    private boolean f15642f = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo16209a(InterfaceC9022d interfaceC9022d);
    }

    /* JADX INFO: renamed from: androidx.savedstate.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: androidx.savedstate.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        Bundle mo12689a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m17448d(C3874a this$0, InterfaceC3752m interfaceC3752m, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(interfaceC3752m, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC3745f.a.ON_START) {
            this$0.f15642f = true;
        } else if (event == AbstractC3745f.a.ON_STOP) {
            this$0.f15642f = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m17449b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f15640d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f15639c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f15639c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f15639c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f15639c = null;
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public final c m17450c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (Map.Entry components : this.f15637a) {
            Intrinsics.checkNotNullExpressionValue(components, "components");
            String str = (String) components.getKey();
            c cVar = (c) components.getValue();
            if (Intrinsics.m34617b(str, key)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m17451e(AbstractC3745f lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f15638b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.mo16258a(new InterfaceC3748i() { // from class: t0.b
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public final void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                C3874a.m17448d(this.f33841a, interfaceC3752m, aVar);
            }
        });
        this.f15638b = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m17452f(Bundle bundle) {
        if (!this.f15638b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f15640d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f15639c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f15640d = true;
    }

    /* JADX INFO: renamed from: g */
    public final void m17453g(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f15639c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        C8244b.d dVarM35291d = this.f15637a.m35291d();
        Intrinsics.checkNotNullExpressionValue(dVarM35291d, "this.components.iteratorWithAdditions()");
        while (dVarM35291d.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarM35291d.next();
            bundle.putBundle((String) entry.getKey(), ((c) entry.getValue()).mo12689a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    /* JADX INFO: renamed from: h */
    public final void m17454h(String key, c provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (((c) this.f15637a.mo35287g(key, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m17455i(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!this.f15642f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.C3873b c3873b = this.f15641e;
        if (c3873b == null) {
            c3873b = new Recreator.C3873b(this);
        }
        this.f15641e = c3873b;
        try {
            clazz.getDeclaredConstructor(null);
            Recreator.C3873b c3873b2 = this.f15641e;
            if (c3873b2 != null) {
                String name = clazz.getName();
                Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
                c3873b2.m17446b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
