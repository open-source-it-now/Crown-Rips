package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC3745f;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p390g0.C6631c;

/* JADX INFO: renamed from: androidx.fragment.app.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3667E {

    /* JADX INFO: renamed from: a */
    private final AbstractC3705n f14521a;

    /* JADX INFO: renamed from: b */
    private final ClassLoader f14522b;

    /* JADX INFO: renamed from: d */
    int f14524d;

    /* JADX INFO: renamed from: e */
    int f14525e;

    /* JADX INFO: renamed from: f */
    int f14526f;

    /* JADX INFO: renamed from: g */
    int f14527g;

    /* JADX INFO: renamed from: h */
    int f14528h;

    /* JADX INFO: renamed from: i */
    boolean f14529i;

    /* JADX INFO: renamed from: k */
    String f14531k;

    /* JADX INFO: renamed from: l */
    int f14532l;

    /* JADX INFO: renamed from: m */
    CharSequence f14533m;

    /* JADX INFO: renamed from: n */
    int f14534n;

    /* JADX INFO: renamed from: o */
    CharSequence f14535o;

    /* JADX INFO: renamed from: p */
    ArrayList f14536p;

    /* JADX INFO: renamed from: q */
    ArrayList f14537q;

    /* JADX INFO: renamed from: s */
    ArrayList f14539s;

    /* JADX INFO: renamed from: c */
    ArrayList f14523c = new ArrayList();

    /* JADX INFO: renamed from: j */
    boolean f14530j = true;

    /* JADX INFO: renamed from: r */
    boolean f14538r = false;

    /* JADX INFO: renamed from: androidx.fragment.app.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        int f14540a;

        /* JADX INFO: renamed from: b */
        Fragment f14541b;

        /* JADX INFO: renamed from: c */
        boolean f14542c;

        /* JADX INFO: renamed from: d */
        int f14543d;

        /* JADX INFO: renamed from: e */
        int f14544e;

        /* JADX INFO: renamed from: f */
        int f14545f;

        /* JADX INFO: renamed from: g */
        int f14546g;

        /* JADX INFO: renamed from: h */
        AbstractC3745f.b f14547h;

        /* JADX INFO: renamed from: i */
        AbstractC3745f.b f14548i;

        a() {
        }

        a(int i10, Fragment fragment) {
            this.f14540a = i10;
            this.f14541b = fragment;
            this.f14542c = false;
            AbstractC3745f.b bVar = AbstractC3745f.b.RESUMED;
            this.f14547h = bVar;
            this.f14548i = bVar;
        }

        a(int i10, Fragment fragment, boolean z10) {
            this.f14540a = i10;
            this.f14541b = fragment;
            this.f14542c = z10;
            AbstractC3745f.b bVar = AbstractC3745f.b.RESUMED;
            this.f14547h = bVar;
            this.f14548i = bVar;
        }
    }

    AbstractC3667E(AbstractC3705n abstractC3705n, ClassLoader classLoader) {
        this.f14521a = abstractC3705n;
        this.f14522b = classLoader;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC3667E m15807b(int i10, Fragment fragment, String str) {
        mo15816k(i10, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    AbstractC3667E m15808c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return m15807b(viewGroup.getId(), fragment, str);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC3667E m15809d(Fragment fragment, String str) {
        mo15816k(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: e */
    void m15810e(a aVar) {
        this.f14523c.add(aVar);
        aVar.f14543d = this.f14524d;
        aVar.f14544e = this.f14525e;
        aVar.f14545f = this.f14526f;
        aVar.f14546g = this.f14527g;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo15811f();

    /* JADX INFO: renamed from: g */
    public abstract int mo15812g();

    /* JADX INFO: renamed from: h */
    public abstract void mo15813h();

    /* JADX INFO: renamed from: i */
    public abstract void mo15814i();

    /* JADX INFO: renamed from: j */
    public AbstractC3667E m15815j() {
        if (this.f14529i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f14530j = false;
        return this;
    }

    /* JADX INFO: renamed from: k */
    void mo15816k(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            C6631c.m29029f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i10);
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        m15810e(new a(i11, fragment));
    }

    /* JADX INFO: renamed from: l */
    public AbstractC3667E mo15817l(Fragment fragment) {
        m15810e(new a(3, fragment));
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC3667E m15818m(int i10, Fragment fragment) {
        return m15819n(i10, fragment, null);
    }

    /* JADX INFO: renamed from: n */
    public AbstractC3667E m15819n(int i10, Fragment fragment, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo15816k(i10, fragment, str, 2);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC3667E m15820o(boolean z10) {
        this.f14538r = z10;
        return this;
    }
}
