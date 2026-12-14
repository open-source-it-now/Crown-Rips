package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p552t0.InterfaceC9022d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0002\u000f\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m34231d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/i;", "Lt0/d;", "owner", "<init>", "(Lt0/d;)V", "", "className", "", "b", "(Ljava/lang/String;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/f$a;", "event", "a", "(Landroidx/lifecycle/m;Landroidx/lifecycle/f$a;)V", "Lt0/d;", "savedstate_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class Recreator implements InterfaceC3748i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InterfaceC9022d owner;

    /* JADX INFO: renamed from: androidx.savedstate.Recreator$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3873b implements C3874a.c {

        /* JADX INFO: renamed from: a */
        private final Set f15635a;

        public C3873b(C3874a registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            this.f15635a = new LinkedHashSet();
            registry.m17454h("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.C3874a.c
        /* JADX INFO: renamed from: a */
        public Bundle mo12689a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f15635a));
            return bundle;
        }

        /* JADX INFO: renamed from: b */
        public final void m17446b(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f15635a.add(className);
        }
    }

    public Recreator(InterfaceC9022d owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
    }

    /* JADX INFO: renamed from: b */
    private final void m17445b(String className) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(className, false, Recreator.class.getClassLoader()).asSubclass(C3874a.a.class);
            Intrinsics.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                constr…wInstance()\n            }");
                    ((C3874a.a) objNewInstance).mo16209a(this.owner);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + className, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + className + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m source, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != AbstractC3745f.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().mo16261d(this);
        Bundle bundleM17449b = this.owner.getSavedStateRegistry().m17449b("androidx.savedstate.Restarter");
        if (bundleM17449b == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleM17449b.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            m17445b(it.next());
        }
    }
}
