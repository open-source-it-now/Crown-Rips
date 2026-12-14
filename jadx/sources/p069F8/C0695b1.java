package p069F8;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.AbstractC8022d;
import kotlin.jvm.internal.AbstractC8028j;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.AbstractC8035q;
import kotlin.jvm.internal.AbstractC8039u;
import kotlin.jvm.internal.AbstractC8041w;
import kotlin.jvm.internal.AbstractC8043y;
import kotlin.jvm.internal.C8011G;
import kotlin.jvm.internal.InterfaceC8023e;
import kotlin.jvm.internal.InterfaceC8027i;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8066f;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8069i;
import kotlin.reflect.InterfaceC8072l;
import kotlin.reflect.InterfaceC8073m;
import kotlin.reflect.InterfaceC8074n;
import kotlin.reflect.InterfaceC8075o;
import p045D8.AbstractC0465d;
import p057E8.AbstractC0552d;

/* JADX INFO: renamed from: F8.b1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0695b1 extends C8011G {
    /* JADX INFO: renamed from: k */
    private static AbstractC0700d0 m2789k(AbstractC8022d abstractC8022d) {
        InterfaceC8066f owner = abstractC8022d.getOwner();
        return owner instanceof AbstractC0700d0 ? (AbstractC0700d0) owner : C0720k.f2334d;
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: a */
    public InterfaceC8067g mo2790a(AbstractC8028j abstractC8028j) {
        return new C0715i0(m2789k(abstractC8028j), abstractC8028j.getName(), abstractC8028j.getSignature(), abstractC8028j.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: b */
    public InterfaceC8064d mo2791b(Class cls) {
        return AbstractC0711h.m2864m(cls);
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: c */
    public InterfaceC8066f mo2792c(Class cls, String str) {
        return AbstractC0711h.m2865n(cls);
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: d */
    public InterfaceC8069i mo2793d(AbstractC8035q abstractC8035q) {
        return new C0726m0(m2789k(abstractC8035q), abstractC8035q.getName(), abstractC8035q.getSignature(), abstractC8035q.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: e */
    public InterfaceC8072l mo2794e(AbstractC8039u abstractC8039u) {
        return new C0642B0(m2789k(abstractC8039u), abstractC8039u.getName(), abstractC8039u.getSignature(), abstractC8039u.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: f */
    public InterfaceC8073m mo2795f(AbstractC8041w abstractC8041w) {
        return new C0648E0(m2789k(abstractC8041w), abstractC8041w.getName(), abstractC8041w.getSignature(), abstractC8041w.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: g */
    public InterfaceC8074n mo2796g(AbstractC8043y abstractC8043y) {
        return new C0654H0(m2789k(abstractC8043y), abstractC8043y.getName(), abstractC8043y.getSignature());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: h */
    public String mo2797h(InterfaceC8027i interfaceC8027i) {
        C0715i0 c0715i0M2892c;
        InterfaceC8067g interfaceC8067gM2228a = AbstractC0552d.m2228a(interfaceC8027i);
        return (interfaceC8067gM2228a == null || (c0715i0M2892c = AbstractC0719j1.m2892c(interfaceC8067gM2228a)) == null) ? super.mo2797h(interfaceC8027i) : C0704e1.f2304a.m2841h(c0715i0M2892c.mo2664Z());
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: i */
    public String mo2798i(AbstractC8033o abstractC8033o) {
        return mo2797h(abstractC8033o);
    }

    @Override // kotlin.jvm.internal.C8011G
    /* JADX INFO: renamed from: j */
    public InterfaceC8075o mo2799j(InterfaceC8065e interfaceC8065e, List list, boolean z10) {
        return interfaceC8065e instanceof InterfaceC8023e ? AbstractC0711h.m2862k(((InterfaceC8023e) interfaceC8065e).mo2717b(), list, z10) : AbstractC0465d.m1773b(interfaceC8065e, list, z10, Collections.EMPTY_LIST);
    }
}
