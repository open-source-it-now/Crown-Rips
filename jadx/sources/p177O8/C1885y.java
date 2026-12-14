package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import p022B9.C0197f;
import p034C9.AbstractC0339C;
import p034C9.AbstractC0344E0;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.C0370V;
import p034C9.C0415u;
import p034C9.C0421x;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p141L8.AbstractC1420r0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;
import p586v9.C9271t;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1885y extends AbstractC1886z {

    /* JADX INFO: renamed from: b */
    private final AbstractC1886z f6760b;

    /* JADX INFO: renamed from: c */
    private final C0348G0 f6761c;

    /* JADX INFO: renamed from: d */
    private C0348G0 f6762d;

    /* JADX INFO: renamed from: e */
    private List f6763e;

    /* JADX INFO: renamed from: f */
    private List f6764f;

    /* JADX INFO: renamed from: i */
    private InterfaceC0418v0 f6765i;

    /* JADX INFO: renamed from: O8.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Function1 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(InterfaceC1410m0 interfaceC1410m0) {
            return Boolean.valueOf(!interfaceC1410m0.mo5204k0());
        }
    }

    /* JADX INFO: renamed from: O8.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Function1 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0382d0 invoke(AbstractC0382d0 abstractC0382d0) {
            return C1885y.this.m7344K0(abstractC0382d0);
        }
    }

    public C1885y(AbstractC1886z abstractC1886z, C0348G0 c0348g0) {
        this.f6760b = abstractC1886z;
        this.f6761c = c0348g0;
    }

    /* JADX INFO: renamed from: I0 */
    private C0348G0 m7343I0() {
        if (this.f6762d == null) {
            if (this.f6761c.m1312k()) {
                this.f6762d = this.f6761c;
            } else {
                List parameters = this.f6760b.mo240k().getParameters();
                this.f6763e = new ArrayList(parameters.size());
                this.f6762d = AbstractC0339C.m1270b(parameters, this.f6761c.m1311j(), this, this.f6763e);
                this.f6764f = CollectionsKt.m34284f0(this.f6763e, new a());
            }
        }
        return this.f6762d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public AbstractC0382d0 m7344K0(AbstractC0382d0 abstractC0382d0) {
        return (abstractC0382d0 == null || this.f6761c.m1312k()) ? abstractC0382d0 : (AbstractC0382d0) m7343I0().m1315p(abstractC0382d0, EnumC0362N0.INVARIANT);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m7345y0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: B0 */
    public InterfaceC9262k mo5206B0() {
        InterfaceC9262k interfaceC9262kMo223H = mo223H(AbstractC9005e.m38600r(AbstractC8498i.m36733g(this.f6760b)));
        if (interfaceC9262kMo223H == null) {
            m7345y0(12);
        }
        return interfaceC9262kMo223H;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: C */
    public boolean mo219C() {
        return this.f6760b.mo219C();
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return this.f6760b.mo220D0();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: F0 */
    public List mo221F0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7345y0(17);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: G0 */
    public boolean mo222G0() {
        return this.f6760b.mo222G0();
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: H */
    public InterfaceC9262k mo223H(AbstractC0473g abstractC0473g) {
        if (abstractC0473g == null) {
            m7345y0(13);
        }
        InterfaceC9262k interfaceC9262kMo223H = this.f6760b.mo223H(abstractC0473g);
        if (!this.f6761c.m1312k()) {
            return new C9271t(interfaceC9262kMo223H, m7343I0());
        }
        if (interfaceC9262kMo223H == null) {
            m7345y0(14);
        }
        return interfaceC9262kMo223H;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: H0 */
    public InterfaceC1390c0 mo5207H0() {
        throw new UnsupportedOperationException();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: J */
    public Collection mo224J() {
        Collection collectionMo224J = this.f6760b.mo224J();
        if (collectionMo224J == null) {
            m7345y0(31);
        }
        return collectionMo224J;
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7345y0(23);
        }
        return c0348g0.m1312k() ? this : new C1885y(this, C0348G0.m1304h(c0348g0.m1311j(), m7343I0().m1311j()));
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return this.f6760b.mo225K();
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        return this.f6760b.mo226L();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: O */
    public InterfaceC1391d mo227O() {
        return this.f6760b.mo227O();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: P */
    public InterfaceC9262k mo228P() {
        InterfaceC9262k interfaceC9262kMo228P = this.f6760b.mo228P();
        if (interfaceC9262kMo228P == null) {
            m7345y0(15);
        }
        return interfaceC9262kMo228P;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: R */
    public InterfaceC1393e mo229R() {
        return this.f6760b.mo229R();
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1411n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        InterfaceC1409m interfaceC1409mMo230b = this.f6760b.mo230b();
        if (interfaceC1409mMo230b == null) {
            m7345y0(22);
        }
        return interfaceC1409mMo230b;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: f */
    public Collection mo234f() {
        Collection<InterfaceC1391d> collectionMo234f = this.f6760b.mo234f();
        ArrayList arrayList = new ArrayList(collectionMo234f.size());
        for (InterfaceC1391d interfaceC1391d : collectionMo234f) {
            arrayList.add(((InterfaceC1391d) interfaceC1391d.mo2237t().mo2249k(interfaceC1391d.mo2263a()).mo2248j(interfaceC1391d.mo241l()).mo2253o(interfaceC1391d.getVisibility()).mo2242d(interfaceC1391d.mo2280i()).mo2247i(false).build()).mo177c(m7343I0()));
        }
        return arrayList;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        InterfaceC1548h annotations = this.f6760b.getAnnotations();
        if (annotations == null) {
            m7345y0(19);
        }
        return annotations;
    }

    @Override // p141L8.InterfaceC1369J
    public C7922f getName() {
        C7922f name = this.f6760b.getName();
        if (name == null) {
            m7345y0(20);
        }
        return name;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u visibility = this.f6760b.getVisibility();
        if (visibility == null) {
            m7345y0(27);
        }
        return visibility;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: i */
    public EnumC1395f mo237i() {
        EnumC1395f enumC1395fMo237i = this.f6760b.mo237i();
        if (enumC1395fMo237i == null) {
            m7345y0(25);
        }
        return enumC1395fMo237i;
    }

    @Override // p141L8.InterfaceC1363D
    public boolean isExternal() {
        return this.f6760b.isExternal();
    }

    @Override // p141L8.InterfaceC1393e
    public boolean isInline() {
        return this.f6760b.isInline();
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 interfaceC1400h0 = InterfaceC1400h0.f4611a;
        if (interfaceC1400h0 == null) {
            m7345y0(29);
        }
        return interfaceC1400h0;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        InterfaceC0418v0 interfaceC0418v0Mo240k = this.f6760b.mo240k();
        if (this.f6761c.m1312k()) {
            if (interfaceC0418v0Mo240k == null) {
                m7345y0(0);
            }
            return interfaceC0418v0Mo240k;
        }
        if (this.f6765i == null) {
            C0348G0 c0348g0M7343I0 = m7343I0();
            Collection collectionMo1399p = interfaceC0418v0Mo240k.mo1399p();
            ArrayList arrayList = new ArrayList(collectionMo1399p.size());
            Iterator it = collectionMo1399p.iterator();
            while (it.hasNext()) {
                arrayList.add(c0348g0M7343I0.m1315p((AbstractC0367S) it.next(), EnumC0362N0.INVARIANT));
            }
            this.f6765i = new C0415u(this, this.f6763e, arrayList, C0197f.f704e);
        }
        InterfaceC0418v0 interfaceC0418v0 = this.f6765i;
        if (interfaceC0418v0 == null) {
            m7345y0(1);
        }
        return interfaceC0418v0;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        EnumC1364E enumC1364EMo241l = this.f6760b.mo241l();
        if (enumC1364EMo241l == null) {
            m7345y0(26);
        }
        return enumC1364EMo241l;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: m */
    public boolean mo242m() {
        return this.f6760b.mo242m();
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5227b(this, obj);
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: s */
    public AbstractC0382d0 mo180s() {
        AbstractC0382d0 abstractC0382d0M1414m = C0370V.m1414m(C0421x.f1459a.mo1547a(getAnnotations(), null, null), mo240k(), AbstractC0354J0.m1346g(mo240k().getParameters()), false, mo5206B0());
        if (abstractC0382d0M1414m == null) {
            m7345y0(16);
        }
        return abstractC0382d0M1414m;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        m7343I0();
        List list = this.f6764f;
        if (list == null) {
            m7345y0(30);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: w */
    public InterfaceC9262k mo5208w(AbstractC0344E0 abstractC0344E0) {
        if (abstractC0344E0 == null) {
            m7345y0(10);
        }
        InterfaceC9262k interfaceC9262kMo2231x = mo2231x(abstractC0344E0, AbstractC9005e.m38600r(AbstractC8498i.m36733g(this)));
        if (interfaceC9262kMo2231x == null) {
            m7345y0(11);
        }
        return interfaceC9262kMo2231x;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: w0 */
    public InterfaceC9262k mo5209w0() {
        InterfaceC9262k interfaceC9262kMo5209w0 = this.f6760b.mo5209w0();
        if (interfaceC9262kMo5209w0 == null) {
            m7345y0(28);
        }
        return interfaceC9262kMo5209w0;
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: x */
    public InterfaceC9262k mo2231x(AbstractC0344E0 abstractC0344E0, AbstractC0473g abstractC0473g) {
        if (abstractC0344E0 == null) {
            m7345y0(5);
        }
        if (abstractC0473g == null) {
            m7345y0(6);
        }
        InterfaceC9262k interfaceC9262kMo2231x = this.f6760b.mo2231x(abstractC0344E0, abstractC0473g);
        if (!this.f6761c.m1312k()) {
            return new C9271t(interfaceC9262kMo2231x, m7343I0());
        }
        if (interfaceC9262kMo2231x == null) {
            m7345y0(7);
        }
        return interfaceC9262kMo2231x;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: x0 */
    public AbstractC1420r0 mo244x0() {
        AbstractC1420r0 abstractC1420r0Mo244x0 = this.f6760b.mo244x0();
        if (abstractC1420r0Mo244x0 == null) {
            return null;
        }
        return abstractC1420r0Mo244x0.m5249b(new b());
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: z */
    public boolean mo245z() {
        return this.f6760b.mo245z();
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: a */
    public InterfaceC1393e mo2263a() {
        InterfaceC1393e interfaceC1393eMo2263a = this.f6760b.mo2263a();
        if (interfaceC1393eMo2263a == null) {
            m7345y0(21);
        }
        return interfaceC1393eMo2263a;
    }
}
