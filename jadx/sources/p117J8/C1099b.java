package p117J8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0377b;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p105I8.C0995o;
import p141L8.AbstractC1420r0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.AbstractC1433y;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1548h;
import p166N9.AbstractC1748a;
import p177O8.AbstractC1861a;
import p177O8.C1856U;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.C8199d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: J8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1099b extends AbstractC1861a {

    /* JADX INFO: renamed from: t */
    public static final a f3521t = new a(null);

    /* JADX INFO: renamed from: u */
    private static final C7918b f3522u;

    /* JADX INFO: renamed from: v */
    private static final C7918b f3523v;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0205n f3524f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1373N f3525i;

    /* JADX INFO: renamed from: n */
    private final AbstractC1103f f3526n;

    /* JADX INFO: renamed from: o */
    private final int f3527o;

    /* JADX INFO: renamed from: p */
    private final b f3528p;

    /* JADX INFO: renamed from: q */
    private final C1101d f3529q;

    /* JADX INFO: renamed from: r */
    private final List f3530r;

    /* JADX INFO: renamed from: s */
    private final EnumC1100c f3531s;

    /* JADX INFO: renamed from: J8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: J8.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends AbstractC0377b {
        public b() {
            super(C1099b.this.f3524f);
        }

        @Override // p034C9.AbstractC0417v, p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public C1099b mo267q() {
            return C1099b.this;
        }

        @Override // p034C9.InterfaceC0418v0
        public List getParameters() {
            return C1099b.this.f3530r;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: n */
        protected Collection mo266n() {
            List<C7918b> listP;
            AbstractC1103f abstractC1103fM4187S0 = C1099b.this.m4187S0();
            AbstractC1103f.a aVar = AbstractC1103f.a.f3547f;
            if (Intrinsics.m34617b(abstractC1103fM4187S0, aVar)) {
                listP = CollectionsKt.m34519e(C1099b.f3522u);
            } else if (Intrinsics.m34617b(abstractC1103fM4187S0, AbstractC1103f.b.f3548f)) {
                listP = CollectionsKt.m34530p(C1099b.f3523v, new C7918b(C0995o.f3102A, aVar.m4201c(C1099b.this.m4183O0())));
            } else {
                AbstractC1103f.d dVar = AbstractC1103f.d.f3550f;
                if (Intrinsics.m34617b(abstractC1103fM4187S0, dVar)) {
                    listP = CollectionsKt.m34519e(C1099b.f3522u);
                } else {
                    if (!Intrinsics.m34617b(abstractC1103fM4187S0, AbstractC1103f.c.f3549f)) {
                        AbstractC1748a.m6830b(null, 1, null);
                        throw new C8199d();
                    }
                    listP = CollectionsKt.m34530p(C1099b.f3523v, new C7918b(C0995o.f3130s, dVar.m4201c(C1099b.this.m4183O0())));
                }
            }
            InterfaceC1367H interfaceC1367HMo230b = C1099b.this.f3525i.mo230b();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listP, 10));
            for (C7918b c7918b : listP) {
                InterfaceC1393e interfaceC1393eM5290b = AbstractC1433y.m5290b(interfaceC1367HMo230b, c7918b);
                if (interfaceC1393eM5290b == null) {
                    throw new IllegalStateException(("Built-in class " + c7918b + " not found").toString());
                }
                List listN0 = CollectionsKt.m34256N0(getParameters(), interfaceC1393eM5290b.mo240k().getParameters().size());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listN0, 10));
                Iterator it = listN0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C0342D0(((InterfaceC1410m0) it.next()).mo180s()));
                }
                arrayList.add(C0370V.m1409h(C0410r0.f1427b.m1560k(), interfaceC1393eM5290b, arrayList2));
            }
            return CollectionsKt.m34262T0(arrayList);
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: r */
        public boolean mo268r() {
            return true;
        }

        public String toString() {
            return mo267q().toString();
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: v */
        protected InterfaceC1406k0 mo269v() {
            return InterfaceC1406k0.a.f4614a;
        }
    }

    static {
        C7919c c7919c = C0995o.f3102A;
        C7922f c7922fM34180f = C7922f.m34180f("Function");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        f3522u = new C7918b(c7919c, c7922fM34180f);
        C7919c c7919c2 = C0995o.f3135x;
        C7922f c7922fM34180f2 = C7922f.m34180f("KFunction");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
        f3523v = new C7918b(c7919c2, c7922fM34180f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099b(InterfaceC0205n storageManager, InterfaceC1373N containingDeclaration, AbstractC1103f functionTypeKind, int i10) {
        super(storageManager, functionTypeKind.m4201c(i10));
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
        this.f3524f = storageManager;
        this.f3525i = containingDeclaration;
        this.f3526n = functionTypeKind;
        this.f3527o = i10;
        this.f3528p = new b();
        this.f3529q = new C1101d(storageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i10);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(intRange, 10));
        Iterator it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC7941I) it).nextInt();
            EnumC0362N0 enumC0362N0 = EnumC0362N0.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iNextInt);
            m4177I0(arrayList, this, enumC0362N0, sb2.toString());
            arrayList2.add(Unit.f30640a);
        }
        m4177I0(arrayList, this, EnumC0362N0.OUT_VARIANCE, "R");
        this.f3530r = CollectionsKt.m34262T0(arrayList);
        this.f3531s = EnumC1100c.f3533a.m4194a(this.f3526n);
    }

    /* JADX INFO: renamed from: I0 */
    private static final void m4177I0(ArrayList arrayList, C1099b c1099b, EnumC0362N0 enumC0362N0, String str) {
        arrayList.add(C1856U.m7199P0(c1099b, InterfaceC1548h.f5150g.m5836b(), false, enumC0362N0, C7922f.m34180f(str), arrayList.size(), c1099b.f3524f));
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

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return false;
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        return false;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: O */
    public /* bridge */ /* synthetic */ InterfaceC1391d mo227O() {
        return (InterfaceC1391d) m4191W0();
    }

    /* JADX INFO: renamed from: O0 */
    public final int m4183O0() {
        return this.f3527o;
    }

    /* JADX INFO: renamed from: P0 */
    public Void m4184P0() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public List mo234f() {
        return CollectionsKt.m34527m();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: R */
    public /* bridge */ /* synthetic */ InterfaceC1393e mo229R() {
        return (InterfaceC1393e) m4184P0();
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1411n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1373N mo230b() {
        return this.f3525i;
    }

    /* JADX INFO: renamed from: S0 */
    public final AbstractC1103f m4187S0() {
        return this.f3526n;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public List mo224J() {
        return CollectionsKt.m34527m();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public InterfaceC9262k.b mo228P() {
        return InterfaceC9262k.b.f34826b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public C1101d mo223H(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f3529q;
    }

    /* JADX INFO: renamed from: W0 */
    public Void m4191W0() {
        return null;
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
        return EnumC1395f.INTERFACE;
    }

    @Override // p141L8.InterfaceC1363D
    public boolean isExternal() {
        return false;
    }

    @Override // p141L8.InterfaceC1393e
    public boolean isInline() {
        return false;
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        return this.f3528p;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        return EnumC1364E.ABSTRACT;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: m */
    public boolean mo242m() {
        return false;
    }

    public String toString() {
        String strM34183b = getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        return this.f3530r;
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
