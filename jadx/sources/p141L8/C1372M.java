package p141L8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0205n;
import p034C9.C0415u;
import p034C9.EnumC0362N0;
import p046D9.AbstractC0473g;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1870j;
import p177O8.C1856U;
import p177O8.C1876p;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: L8.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1372M {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0205n f4570a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1367H f4571b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0198g f4572c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0198g f4573d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L8.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final C7918b f4574a;

        /* JADX INFO: renamed from: b */
        private final List f4575b;

        public a(C7918b classId, List typeParametersCount) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
            this.f4574a = classId;
            this.f4575b = typeParametersCount;
        }

        /* JADX INFO: renamed from: a */
        public final C7918b m5175a() {
            return this.f4574a;
        }

        /* JADX INFO: renamed from: b */
        public final List m5176b() {
            return this.f4575b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f4574a, aVar.f4574a) && Intrinsics.m34617b(this.f4575b, aVar.f4575b);
        }

        public int hashCode() {
            return (this.f4574a.hashCode() * 31) + this.f4575b.hashCode();
        }

        public String toString() {
            return "ClassRequest(classId=" + this.f4574a + ", typeParametersCount=" + this.f4575b + ')';
        }
    }

    /* JADX INFO: renamed from: L8.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1870j {

        /* JADX INFO: renamed from: o */
        private final boolean f4576o;

        /* JADX INFO: renamed from: p */
        private final List f4577p;

        /* JADX INFO: renamed from: q */
        private final C0415u f4578q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0205n storageManager, InterfaceC1409m container, C7922f name, boolean z10, int i10) {
            super(storageManager, container, name, InterfaceC1400h0.f4611a, false);
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f4576o = z10;
            IntRange intRangeP = AbstractC8056f.m34721p(0, i10);
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRangeP, 10));
            Iterator it = intRangeP.iterator();
            while (it.hasNext()) {
                int iNextInt = ((AbstractC7941I) it).nextInt();
                InterfaceC1548h interfaceC1548hM5836b = InterfaceC1548h.f5150g.m5836b();
                EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(iNextInt);
                arrayList.add(C1856U.m7199P0(this, interfaceC1548hM5836b, false, enumC0362N0, C7922f.m34180f(sb2.toString()), iNextInt, storageManager));
            }
            this.f4577p = arrayList;
            this.f4578q = new C0415u(this, AbstractC1418q0.m5242g(this), AbstractC7953V.m34363d(AbstractC9005e.m38601s(this).mo2265o().m3781i()), storageManager);
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: C */
        public boolean mo219C() {
            return false;
        }

        @Override // p141L8.InterfaceC1363D
        /* JADX INFO: renamed from: D0 */
        public boolean mo220D0() {
            return false;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: G0 */
        public boolean mo222G0() {
            return false;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
        public InterfaceC9262k.b mo228P() {
            return InterfaceC9262k.b.f34826b;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: J */
        public Collection mo224J() {
            return CollectionsKt.m34527m();
        }

        @Override // p141L8.InterfaceC1399h
        /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
        public C0415u mo240k() {
            return this.f4578q;
        }

        @Override // p141L8.InterfaceC1363D
        /* JADX INFO: renamed from: K */
        public boolean mo225K() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p177O8.AbstractC1886z
        /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
        public InterfaceC9262k.b mo223H(AbstractC0473g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return InterfaceC9262k.b.f34826b;
        }

        @Override // p141L8.InterfaceC1401i
        /* JADX INFO: renamed from: L */
        public boolean mo226L() {
            return this.f4576o;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: O */
        public InterfaceC1391d mo227O() {
            return null;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: R */
        public InterfaceC1393e mo229R() {
            return null;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: f */
        public Collection mo234f() {
            return AbstractC7953V.m34364e();
        }

        @Override // p153M8.InterfaceC1541a
        public InterfaceC1548h getAnnotations() {
            return InterfaceC1548h.f5150g.m5836b();
        }

        @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
        public AbstractC1425u getVisibility() {
            AbstractC1425u PUBLIC = AbstractC1423t.f4623e;
            Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: i */
        public EnumC1395f mo237i() {
            return EnumC1395f.CLASS;
        }

        @Override // p177O8.AbstractC1870j, p141L8.InterfaceC1363D
        public boolean isExternal() {
            return false;
        }

        @Override // p141L8.InterfaceC1393e
        public boolean isInline() {
            return false;
        }

        @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
        /* JADX INFO: renamed from: l */
        public EnumC1364E mo241l() {
            return EnumC1364E.FINAL;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: m */
        public boolean mo242m() {
            return false;
        }

        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
        /* JADX INFO: renamed from: u */
        public List mo243u() {
            return this.f4577p;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: x0 */
        public AbstractC1420r0 mo244x0() {
            return null;
        }

        @Override // p141L8.InterfaceC1393e
        /* JADX INFO: renamed from: z */
        public boolean mo245z() {
            return false;
        }
    }

    public C1372M(InterfaceC0205n storageManager, InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f4570a = storageManager;
        this.f4571b = module;
        this.f4572c = storageManager.mo771h(new C1370K(this));
        this.f4573d = storageManager.mo771h(new C1371L(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC1393e m5172c(C1372M c1372m, a aVar) {
        InterfaceC1409m interfaceC1409mM5174d;
        Intrinsics.checkNotNullParameter(aVar, "<destruct>");
        C7918b c7918bM5175a = aVar.m5175a();
        List listM5176b = aVar.m5176b();
        if (c7918bM5175a.m34142i()) {
            throw new UnsupportedOperationException("Unresolved local class: " + c7918bM5175a);
        }
        C7918b c7918bM34138e = c7918bM5175a.m34138e();
        if (c7918bM34138e == null || (interfaceC1409mM5174d = c1372m.m5174d(c7918bM34138e, CollectionsKt.m34275a0(listM5176b, 1))) == null) {
            interfaceC1409mM5174d = (InterfaceC1397g) c1372m.f4572c.invoke(c7918bM5175a.m34139f());
        }
        InterfaceC1409m interfaceC1409m = interfaceC1409mM5174d;
        boolean zM34143j = c7918bM5175a.m34143j();
        InterfaceC0205n interfaceC0205n = c1372m.f4570a;
        C7922f c7922fM34141h = c7918bM5175a.m34141h();
        Integer num = (Integer) CollectionsKt.firstOrNull(listM5176b);
        return new b(interfaceC0205n, interfaceC1409m, c7922fM34141h, zM34143j, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC1373N m5173e(C1372M c1372m, C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new C1876p(c1372m.f4571b, fqName);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC1393e m5174d(C7918b classId, List typeParametersCount) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(typeParametersCount, "typeParametersCount");
        return (InterfaceC1393e) this.f4573d.invoke(new a(classId, typeParametersCount));
    }
}
