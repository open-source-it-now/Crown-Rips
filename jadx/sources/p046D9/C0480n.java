package p046D9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0338B0;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p513p9.InterfaceC8642b;

/* JADX INFO: renamed from: D9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0480n implements InterfaceC8642b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0338B0 f1573a;

    /* JADX INFO: renamed from: b */
    private Function0 f1574b;

    /* JADX INFO: renamed from: c */
    private final C0480n f1575c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1410m0 f1576d;

    /* JADX INFO: renamed from: e */
    private final Lazy f1577e;

    public C0480n(InterfaceC0338B0 projection, Function0 function0, C0480n c0480n, InterfaceC1410m0 interfaceC1410m0) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f1573a = projection;
        this.f1574b = function0;
        this.f1575c = c0480n;
        this.f1576d = interfaceC1410m0;
        this.f1577e = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0476j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m1885d(C0480n c0480n) {
        Function0 function0 = c0480n.f1574b;
        if (function0 != null) {
            return (List) function0.invoke();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private final List m1890j() {
        return (List) this.f1577e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final List m1892n(C0480n c0480n, AbstractC0473g abstractC0473g) {
        List listMo1399p = c0480n.mo1399p();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo1399p, 10));
        Iterator it = listMo1399p.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC0360M0) it.next()).mo1247V0(abstractC0473g));
        }
        return arrayList;
    }

    @Override // p513p9.InterfaceC8642b
    /* JADX INFO: renamed from: b */
    public InterfaceC0338B0 mo1893b() {
        return this.f1573a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C0480n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        C0480n c0480n = (C0480n) obj;
        C0480n c0480n2 = this.f1575c;
        if (c0480n2 != null) {
            this = c0480n2;
        }
        C0480n c0480n3 = c0480n.f1575c;
        if (c0480n3 != null) {
            obj = c0480n3;
        }
        return this == obj;
    }

    @Override // p034C9.InterfaceC0418v0
    public List getParameters() {
        return CollectionsKt.m34527m();
    }

    public int hashCode() {
        C0480n c0480n = this.f1575c;
        return c0480n != null ? c0480n.hashCode() : super.hashCode();
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public List mo1399p() {
        List listM1890j = m1890j();
        return listM1890j == null ? CollectionsKt.m34527m() : listM1890j;
    }

    /* JADX INFO: renamed from: k */
    public final void m1895k(List supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        this.f1574b = new C0478l(supertypes);
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0480n mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        InterfaceC0338B0 interfaceC0338B0Mo1266a = mo1893b().mo1266a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(interfaceC0338B0Mo1266a, "refine(...)");
        C0479m c0479m = this.f1574b != null ? new C0479m(this, kotlinTypeRefiner) : null;
        C0480n c0480n = this.f1575c;
        if (c0480n == null) {
            c0480n = this;
        }
        return new C0480n(interfaceC0338B0Mo1266a, c0479m, c0480n, this.f1576d);
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo1398o() {
        AbstractC0367S type = mo1893b().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return AbstractC0889d.m3417n(type);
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

    public String toString() {
        return "CapturedType(" + mo1893b() + ')';
    }

    public /* synthetic */ C0480n(InterfaceC0338B0 interfaceC0338B0, Function0 function0, C0480n c0480n, InterfaceC1410m0 interfaceC1410m0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0338B0, (i10 & 2) != 0 ? null : function0, (i10 & 4) != 0 ? null : c0480n, (i10 & 8) != 0 ? null : interfaceC1410m0);
    }

    public /* synthetic */ C0480n(InterfaceC0338B0 interfaceC0338B0, List list, C0480n c0480n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0338B0, list, (i10 & 4) != 0 ? null : c0480n);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0480n(InterfaceC0338B0 projection, List supertypes, C0480n c0480n) {
        this(projection, new C0477k(supertypes), c0480n, null, 8, null);
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final List m1884c(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final List m1891l(List list) {
        return list;
    }
}
