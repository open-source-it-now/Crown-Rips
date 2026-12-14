package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0344E0;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.C0370V;
import p046D9.AbstractC0473g;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1413o;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;
import p586v9.C9258g;
import p586v9.C9271t;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1861a extends AbstractC1886z {

    /* JADX INFO: renamed from: b */
    private final C7922f f6632b;

    /* JADX INFO: renamed from: c */
    protected final InterfaceC0200i f6633c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f6634d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f6635e;

    /* JADX INFO: renamed from: O8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Function0 {

        /* JADX INFO: renamed from: O8.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9529a implements Function1 {
            C9529a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC0382d0 invoke(AbstractC0473g abstractC0473g) {
                InterfaceC1399h interfaceC1399hMo1872f = abstractC0473g.mo1872f(AbstractC1861a.this);
                if (interfaceC1399hMo1872f == null) {
                    return (AbstractC0382d0) AbstractC1861a.this.f6633c.invoke();
                }
                if (interfaceC1399hMo1872f instanceof InterfaceC1408l0) {
                    return C0370V.m1404c((InterfaceC1408l0) interfaceC1399hMo1872f, AbstractC0354J0.m1346g(interfaceC1399hMo1872f.mo240k().getParameters()));
                }
                return interfaceC1399hMo1872f instanceof AbstractC1886z ? AbstractC0354J0.m1360u(interfaceC1399hMo1872f.mo240k().mo1392a(abstractC0473g), ((AbstractC1886z) interfaceC1399hMo1872f).mo223H(abstractC0473g), this) : interfaceC1399hMo1872f.mo180s();
            }
        }

        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0382d0 invoke() {
            AbstractC1861a abstractC1861a = AbstractC1861a.this;
            return AbstractC0354J0.m1361v(abstractC1861a, abstractC1861a.mo5206B0(), new C9529a());
        }
    }

    /* JADX INFO: renamed from: O8.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Function0 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC9262k invoke() {
            return new C9258g(AbstractC1861a.this.mo5206B0());
        }
    }

    /* JADX INFO: renamed from: O8.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Function0 {
        c() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1390c0 invoke() {
            return new C1880t(AbstractC1861a.this);
        }
    }

    public AbstractC1861a(InterfaceC0205n interfaceC0205n, C7922f c7922f) {
        if (interfaceC0205n == null) {
            m7218y0(0);
        }
        if (c7922f == null) {
            m7218y0(1);
        }
        this.f6632b = c7922f;
        this.f6633c = interfaceC0205n.mo767d(new a());
        this.f6634d = interfaceC0205n.mo767d(new b());
        this.f6635e = interfaceC0205n.mo767d(new c());
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m7218y0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: B0 */
    public InterfaceC9262k mo5206B0() {
        InterfaceC9262k interfaceC9262kMo223H = mo223H(AbstractC9005e.m38600r(AbstractC8498i.m36733g(this)));
        if (interfaceC9262kMo223H == null) {
            m7218y0(17);
        }
        return interfaceC9262kMo223H;
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: E0 */
    public InterfaceC1393e mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7218y0(18);
        }
        return c0348g0.m1312k() ? this : new C1885y(this, c0348g0);
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: F0 */
    public List mo221F0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7218y0(6);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: H0 */
    public InterfaceC1390c0 mo5207H0() {
        InterfaceC1390c0 interfaceC1390c0 = (InterfaceC1390c0) this.f6635e.invoke();
        if (interfaceC1390c0 == null) {
            m7218y0(5);
        }
        return interfaceC1390c0;
    }

    @Override // p141L8.InterfaceC1369J
    public C7922f getName() {
        C7922f c7922f = this.f6632b;
        if (c7922f == null) {
            m7218y0(2);
        }
        return c7922f;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5227b(this, obj);
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: s */
    public AbstractC0382d0 mo180s() {
        AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) this.f6633c.invoke();
        if (abstractC0382d0 == null) {
            m7218y0(20);
        }
        return abstractC0382d0;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: w */
    public InterfaceC9262k mo5208w(AbstractC0344E0 abstractC0344E0) {
        if (abstractC0344E0 == null) {
            m7218y0(15);
        }
        InterfaceC9262k interfaceC9262kMo2231x = mo2231x(abstractC0344E0, AbstractC9005e.m38600r(AbstractC8498i.m36733g(this)));
        if (interfaceC9262kMo2231x == null) {
            m7218y0(16);
        }
        return interfaceC9262kMo2231x;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: w0 */
    public InterfaceC9262k mo5209w0() {
        InterfaceC9262k interfaceC9262k = (InterfaceC9262k) this.f6634d.invoke();
        if (interfaceC9262k == null) {
            m7218y0(4);
        }
        return interfaceC9262k;
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: x */
    public InterfaceC9262k mo2231x(AbstractC0344E0 abstractC0344E0, AbstractC0473g abstractC0473g) {
        if (abstractC0344E0 == null) {
            m7218y0(10);
        }
        if (abstractC0473g == null) {
            m7218y0(11);
        }
        if (!abstractC0344E0.mo1277f()) {
            return new C9271t(mo223H(abstractC0473g), C0348G0.m1303g(abstractC0344E0));
        }
        InterfaceC9262k interfaceC9262kMo223H = mo223H(abstractC0473g);
        if (interfaceC9262kMo223H == null) {
            m7218y0(12);
        }
        return interfaceC9262kMo223H;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: a */
    public InterfaceC1393e mo2263a() {
        return this;
    }
}
