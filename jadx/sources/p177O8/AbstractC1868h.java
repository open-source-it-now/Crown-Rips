package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0405p;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p498o9.C8496g;
import p550s9.AbstractC9005e;
import p586v9.C9260i;
import p586v9.C9275x;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1868h extends AbstractC1874n implements InterfaceC1410m0 {

    /* JADX INFO: renamed from: e */
    private final EnumC0362N0 f6650e;

    /* JADX INFO: renamed from: f */
    private final boolean f6651f;

    /* JADX INFO: renamed from: i */
    private final int f6652i;

    /* JADX INFO: renamed from: n */
    private final InterfaceC0200i f6653n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC0200i f6654o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC0205n f6655p;

    /* JADX INFO: renamed from: O8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC0205n f6656a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC1406k0 f6657b;

        a(InterfaceC0205n interfaceC0205n, InterfaceC1406k0 interfaceC1406k0) {
            this.f6656a = interfaceC0205n;
            this.f6657b = interfaceC1406k0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC0418v0 invoke() {
            return new c(AbstractC1868h.this, this.f6656a, this.f6657b);
        }
    }

    /* JADX INFO: renamed from: O8.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7922f f6659a;

        /* JADX INFO: renamed from: O8.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Function0 {
            a() {
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public InterfaceC9262k invoke() {
                return C9275x.m39757m("Scope for type parameter " + b.this.f6659a.m34183b(), AbstractC1868h.this.getUpperBounds());
            }
        }

        b(C7922f c7922f) {
            this.f6659a = c7922f;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0382d0 invoke() {
            return C0370V.m1414m(C0410r0.f1427b.m1560k(), AbstractC1868h.this.mo240k(), Collections.EMPTY_LIST, false, new C9260i(new a()));
        }
    }

    /* JADX INFO: renamed from: O8.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends AbstractC0405p {

        /* JADX INFO: renamed from: d */
        private final InterfaceC1406k0 f6662d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ AbstractC1868h f6663e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC1868h abstractC1868h, InterfaceC0205n interfaceC0205n, InterfaceC1406k0 interfaceC1406k0) {
            super(interfaceC0205n);
            if (interfaceC0205n == null) {
                m7243H(0);
            }
            this.f6663e = abstractC1868h;
            this.f6662d = interfaceC1406k0;
        }

        /* JADX INFO: renamed from: H */
        private static /* synthetic */ void m7243H(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p034C9.AbstractC0417v
        /* JADX INFO: renamed from: e */
        protected boolean mo1432e(InterfaceC1399h interfaceC1399h) {
            if (interfaceC1399h == null) {
                m7243H(9);
            }
            return (interfaceC1399h instanceof InterfaceC1410m0) && C8496g.f32190a.m36694m(this.f6663e, (InterfaceC1410m0) interfaceC1399h, true);
        }

        @Override // p034C9.InterfaceC0418v0
        public List getParameters() {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                m7243H(2);
            }
            return list;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: n */
        protected Collection mo266n() {
            List listMo184J0 = this.f6663e.mo184J0();
            if (listMo184J0 == null) {
                m7243H(1);
            }
            return listMo184J0;
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: o */
        public AbstractC0989i mo1398o() {
            AbstractC0989i abstractC0989iM38595m = AbstractC9005e.m38595m(this.f6663e);
            if (abstractC0989iM38595m == null) {
                m7243H(4);
            }
            return abstractC0989iM38595m;
        }

        @Override // p034C9.AbstractC0417v, p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: q */
        public InterfaceC1399h mo267q() {
            AbstractC1868h abstractC1868h = this.f6663e;
            if (abstractC1868h == null) {
                m7243H(3);
            }
            return abstractC1868h;
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: r */
        public boolean mo268r() {
            return true;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: s */
        protected AbstractC0367S mo1433s() {
            return C0564l.m2302d(EnumC0563k.f1865A, new String[0]);
        }

        public String toString() {
            return this.f6663e.getName().toString();
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: v */
        protected InterfaceC1406k0 mo269v() {
            InterfaceC1406k0 interfaceC1406k0 = this.f6662d;
            if (interfaceC1406k0 == null) {
                m7243H(5);
            }
            return interfaceC1406k0;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: x */
        protected List mo1533x(List list) {
            if (list == null) {
                m7243H(7);
            }
            List listMo7239E0 = this.f6663e.mo7239E0(list);
            if (listMo7239E0 == null) {
                m7243H(8);
            }
            return listMo7239E0;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: z */
        protected void mo1535z(AbstractC0367S abstractC0367S) {
            if (abstractC0367S == null) {
                m7243H(6);
            }
            this.f6663e.mo183I0(abstractC0367S);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1868h(InterfaceC0205n interfaceC0205n, InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, EnumC0362N0 enumC0362N0, boolean z10, int i10, InterfaceC1400h0 interfaceC1400h0, InterfaceC1406k0 interfaceC1406k0) {
        super(interfaceC1409m, interfaceC1548h, c7922f, interfaceC1400h0);
        if (interfaceC0205n == null) {
            m7238x(0);
        }
        if (interfaceC1409m == null) {
            m7238x(1);
        }
        if (interfaceC1548h == null) {
            m7238x(2);
        }
        if (c7922f == null) {
            m7238x(3);
        }
        if (enumC0362N0 == null) {
            m7238x(4);
        }
        if (interfaceC1400h0 == null) {
            m7238x(5);
        }
        if (interfaceC1406k0 == null) {
            m7238x(6);
        }
        this.f6650e = enumC0362N0;
        this.f6651f = z10;
        this.f6652i = i10;
        this.f6653n = interfaceC0205n.mo767d(new a(interfaceC0205n, interfaceC1406k0));
        this.f6654o = interfaceC0205n.mo767d(new b(c7922f));
        this.f6655p = interfaceC0205n;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7238x(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: E */
    public boolean mo5202E() {
        return this.f6651f;
    }

    /* JADX INFO: renamed from: E0 */
    protected List mo7239E0(List list) {
        if (list == null) {
            m7238x(12);
        }
        if (list == null) {
            m7238x(13);
        }
        return list;
    }

    /* JADX INFO: renamed from: I0 */
    protected abstract void mo183I0(AbstractC0367S abstractC0367S);

    /* JADX INFO: renamed from: J0 */
    protected abstract List mo184J0();

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: e0 */
    public InterfaceC0205n mo5203e0() {
        InterfaceC0205n interfaceC0205n = this.f6655p;
        if (interfaceC0205n == null) {
            m7238x(14);
        }
        return interfaceC0205n;
    }

    @Override // p141L8.InterfaceC1410m0
    public int getIndex() {
        return this.f6652i;
    }

    @Override // p141L8.InterfaceC1410m0
    public List getUpperBounds() {
        List listMo1399p = ((c) mo240k()).mo1399p();
        if (listMo1399p == null) {
            m7238x(8);
        }
        return listMo1399p;
    }

    @Override // p141L8.InterfaceC1410m0, p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public final InterfaceC0418v0 mo240k() {
        InterfaceC0418v0 interfaceC0418v0 = (InterfaceC0418v0) this.f6653n.invoke();
        if (interfaceC0418v0 == null) {
            m7238x(9);
        }
        return interfaceC0418v0;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: k0 */
    public boolean mo5204k0() {
        return false;
    }

    @Override // p141L8.InterfaceC1410m0
    /* JADX INFO: renamed from: n */
    public EnumC0362N0 mo5205n() {
        EnumC0362N0 enumC0362N0 = this.f6650e;
        if (enumC0362N0 == null) {
            m7238x(7);
        }
        return enumC0362N0;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5234l(this, obj);
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: s */
    public AbstractC0382d0 mo180s() {
        AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) this.f6654o.invoke();
        if (abstractC0382d0 == null) {
            m7238x(10);
        }
        return abstractC0382d0;
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: a */
    public InterfaceC1410m0 mo2263a() {
        InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) super.mo2263a();
        if (interfaceC1410m0 == null) {
            m7238x(11);
        }
        return interfaceC1410m0;
    }
}
