package p390g0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC3714w;
import androidx.fragment.app.Fragment;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6631c {

    /* JADX INFO: renamed from: a */
    public static final C6631c f25884a = new C6631c();

    /* JADX INFO: renamed from: b */
    private static c f25885b = c.f25896d;

    /* JADX INFO: renamed from: g0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: g0.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
    }

    /* JADX INFO: renamed from: g0.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final a f25895c = new a(null);

        /* JADX INFO: renamed from: d */
        public static final c f25896d = new c(AbstractC7953V.m34364e(), null, AbstractC7944L.m34333i());

        /* JADX INFO: renamed from: a */
        private final Set f25897a;

        /* JADX INFO: renamed from: b */
        private final Map f25898b;

        /* JADX INFO: renamed from: g0.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public c(Set flags, b bVar, Map allowedViolations) {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(allowedViolations, "allowedViolations");
            this.f25897a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f25898b = linkedHashMap;
        }

        /* JADX INFO: renamed from: a */
        public final Set m29041a() {
            return this.f25897a;
        }

        /* JADX INFO: renamed from: b */
        public final b m29042b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final Map m29043c() {
            return this.f25898b;
        }
    }

    private C6631c() {
    }

    /* JADX INFO: renamed from: b */
    private final c m29025b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                AbstractC3714w parentFragmentManager = fragment.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.m16046B0() != null) {
                    c cVarM16046B0 = parentFragmentManager.m16046B0();
                    Intrinsics.m34619d(cVarM16046B0);
                    return cVarM16046B0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f25885b;
    }

    /* JADX INFO: renamed from: c */
    private final void m29026c(c cVar, final AbstractC6641m abstractC6641m) {
        Fragment fragmentM29044a = abstractC6641m.m29044a();
        final String name = fragmentM29044a.getClass().getName();
        if (cVar.m29041a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, abstractC6641m);
        }
        cVar.m29042b();
        if (cVar.m29041a().contains(a.PENALTY_DEATH)) {
            m29038o(fragmentM29044a, new Runnable() { // from class: g0.b
                @Override // java.lang.Runnable
                public final void run() {
                    C6631c.m29027d(name, abstractC6641m);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m29027d(String str, AbstractC6641m violation) {
        Intrinsics.checkNotNullParameter(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* JADX INFO: renamed from: e */
    private final void m29028e(AbstractC6641m abstractC6641m) {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + abstractC6641m.m29044a().getClass().getName(), abstractC6641m);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m29029f(Fragment fragment, String previousFragmentId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousFragmentId, "previousFragmentId");
        C6629a c6629a = new C6629a(fragment, previousFragmentId);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6629a);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_FRAGMENT_REUSE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6629a.getClass())) {
            c6631c.m29026c(cVarM29025b, c6629a);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m29030g(Fragment fragment, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6632d c6632d = new C6632d(fragment, viewGroup);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6632d);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6632d.getClass())) {
            c6631c.m29026c(cVarM29025b, c6632d);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m29031h(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6633e c6633e = new C6633e(fragment);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6633e);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6633e.getClass())) {
            c6631c.m29026c(cVarM29025b, c6633e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m29032i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6634f c6634f = new C6634f(fragment);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6634f);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6634f.getClass())) {
            c6631c.m29026c(cVarM29025b, c6634f);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m29033j(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6635g c6635g = new C6635g(fragment);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6635g);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6635g.getClass())) {
            c6631c.m29026c(cVarM29025b, c6635g);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m29034k(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6637i c6637i = new C6637i(fragment);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6637i);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6637i.getClass())) {
            c6631c.m29026c(cVarM29025b, c6637i);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m29035l(Fragment violatingFragment, Fragment targetFragment, int i10) {
        Intrinsics.checkNotNullParameter(violatingFragment, "violatingFragment");
        Intrinsics.checkNotNullParameter(targetFragment, "targetFragment");
        C6638j c6638j = new C6638j(violatingFragment, targetFragment, i10);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6638j);
        c cVarM29025b = c6631c.m29025b(violatingFragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c6631c.m29039p(cVarM29025b, violatingFragment.getClass(), c6638j.getClass())) {
            c6631c.m29026c(cVarM29025b, c6638j);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m29036m(Fragment fragment, boolean z10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C6639k c6639k = new C6639k(fragment, z10);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6639k);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6639k.getClass())) {
            c6631c.m29026c(cVarM29025b, c6639k);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m29037n(Fragment fragment, ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        C6642n c6642n = new C6642n(fragment, container);
        C6631c c6631c = f25884a;
        c6631c.m29028e(c6642n);
        c cVarM29025b = c6631c.m29025b(fragment);
        if (cVarM29025b.m29041a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c6631c.m29039p(cVarM29025b, fragment.getClass(), c6642n.getClass())) {
            c6631c.m29026c(cVarM29025b, c6642n);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m29038o(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerM15985g = fragment.getParentFragmentManager().m16118v0().m15985g();
        Intrinsics.checkNotNullExpressionValue(handlerM15985g, "fragment.parentFragmentManager.host.handler");
        if (Intrinsics.m34617b(handlerM15985g.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM15985g.post(runnable);
        }
    }

    /* JADX INFO: renamed from: p */
    private final boolean m29039p(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.m29043c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.m34617b(cls2.getSuperclass(), AbstractC6641m.class) || !CollectionsKt.m34271Y(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
