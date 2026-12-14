package p034C9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p082G9.InterfaceC0829h;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;
import p485n8.AbstractC8343a;
import p586v9.C9275x;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0366Q implements InterfaceC0418v0, InterfaceC0829h {

    /* JADX INFO: renamed from: a */
    private AbstractC0367S f1348a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f1349b;

    /* JADX INFO: renamed from: c */
    private final int f1350c;

    /* JADX INFO: renamed from: C9.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Comparator {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function1 f1351a;

        public a(Function1 function1) {
            this.f1351a = function1;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            AbstractC0367S abstractC0367S = (AbstractC0367S) obj;
            Function1 function1 = this.f1351a;
            Intrinsics.m34619d(abstractC0367S);
            String string = function1.invoke(abstractC0367S).toString();
            AbstractC0367S abstractC0367S2 = (AbstractC0367S) obj2;
            Function1 function2 = this.f1351a;
            Intrinsics.m34619d(abstractC0367S2);
            return AbstractC8343a.m35919a(string, function2.invoke(abstractC0367S2).toString());
        }
    }

    public C0366Q(Collection typesToIntersect) {
        Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f1349b = linkedHashSet;
        this.f1350c = linkedHashSet.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final AbstractC0382d0 m1388h(C0366Q c0366q, AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return c0366q.mo1392a(kotlinTypeRefiner).m1394g();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ String m1389k(C0366Q c0366q, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = C0363O.f1346a;
        }
        return c0366q.m1396j(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final String m1390l(AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final CharSequence m1391m(Function1 function1, AbstractC0367S abstractC0367S) {
        Intrinsics.m34619d(abstractC0367S);
        return function1.invoke(abstractC0367S).toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0366Q) {
            return Intrinsics.m34617b(this.f1349b, ((C0366Q) obj).f1349b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC9262k m1393f() {
        return C9275x.f34844d.m39761a("member scope for intersection type", this.f1349b);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC0382d0 m1394g() {
        return C0370V.m1415n(C0410r0.f1427b.m1560k(), this, CollectionsKt.m34527m(), false, m1393f(), new C0365P(this));
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        return CollectionsKt.m34527m();
    }

    public int hashCode() {
        return this.f1350c;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC0367S m1395i() {
        return this.f1348a;
    }

    /* JADX INFO: renamed from: j */
    public final String m1396j(Function1 getProperTypeRelatedToStringify) {
        Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt.m34297s0(CollectionsKt.m34253K0(this.f1349b, new a(getProperTypeRelatedToStringify)), " & ", "{", "}", 0, null, new C0361N(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0366Q mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection collectionMo1399p = mo1399p();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo1399p, 10));
        Iterator it = collectionMo1399p.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            arrayList.add(((AbstractC0367S) it.next()).mo1247V0(kotlinTypeRefiner));
            z10 = true;
        }
        C0366Q c0366qM1400s = null;
        if (z10) {
            AbstractC0367S abstractC0367SM1395i = m1395i();
            c0366qM1400s = new C0366Q(arrayList).m1400s(abstractC0367SM1395i != null ? abstractC0367SM1395i.mo1247V0(kotlinTypeRefiner) : null);
        }
        return c0366qM1400s == null ? this : c0366qM1400s;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        AbstractC0989i abstractC0989iMo1398o = ((AbstractC0367S) this.f1349b.iterator().next()).mo1242L0().mo1398o();
        Intrinsics.checkNotNullExpressionValue(abstractC0989iMo1398o, "getBuiltIns(...)");
        return abstractC0989iMo1398o;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: p */
    public Collection mo1399p() {
        return this.f1349b;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: q */
    public InterfaceC1399h mo267q() {
        return null;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: r */
    public boolean mo268r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final C0366Q m1400s(AbstractC0367S abstractC0367S) {
        return new C0366Q(this.f1349b, abstractC0367S);
    }

    public String toString() {
        return m1389k(this, null, 1, null);
    }

    private C0366Q(Collection collection, AbstractC0367S abstractC0367S) {
        this(collection);
        this.f1348a = abstractC0367S;
    }
}
