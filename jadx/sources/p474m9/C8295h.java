package p474m9;

import com.google.android.gms.common.ConnectionResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: m9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8295h {

    /* JADX INFO: renamed from: d */
    private static final C8295h f31404d = new C8295h(true);

    /* JADX INFO: renamed from: b */
    private boolean f31406b;

    /* JADX INFO: renamed from: c */
    private boolean f31407c = false;

    /* JADX INFO: renamed from: a */
    private final AbstractC8308u f31405a = AbstractC8308u.m35776o(16);

    /* JADX INFO: renamed from: m9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f31408a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f31409b;

        static {
            int[] iArr = new int[AbstractC8312y.b.values().length];
            f31409b = iArr;
            try {
                iArr[AbstractC8312y.b.f31482c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31409b[AbstractC8312y.b.f31483d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31409b[AbstractC8312y.b.f31484e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31409b[AbstractC8312y.b.f31485f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31409b[AbstractC8312y.b.f31486i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31409b[AbstractC8312y.b.f31487n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31409b[AbstractC8312y.b.f31488o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31409b[AbstractC8312y.b.f31489p.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31409b[AbstractC8312y.b.f31490q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31409b[AbstractC8312y.b.f31493t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31409b[AbstractC8312y.b.f31494u.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31409b[AbstractC8312y.b.f31496w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31409b[AbstractC8312y.b.f31497x.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31409b[AbstractC8312y.b.f31498y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31409b[AbstractC8312y.b.f31499z.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31409b[AbstractC8312y.b.f31491r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31409b[AbstractC8312y.b.f31492s.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31409b[AbstractC8312y.b.f31495v.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[AbstractC8312y.c.values().length];
            f31408a = iArr2;
            try {
                iArr2[AbstractC8312y.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f31408a[AbstractC8312y.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f31408a[AbstractC8312y.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f31408a[AbstractC8312y.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f31408a[AbstractC8312y.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f31408a[AbstractC8312y.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f31408a[AbstractC8312y.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f31408a[AbstractC8312y.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f31408a[AbstractC8312y.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: m9.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b extends Comparable {
        /* JADX INFO: renamed from: A */
        boolean mo35688A();

        /* JADX INFO: renamed from: g */
        boolean mo35689g();

        int getNumber();

        /* JADX INFO: renamed from: i */
        AbstractC8312y.b mo35690i();

        /* JADX INFO: renamed from: k1 */
        InterfaceC8303p.a mo35691k1(InterfaceC8303p.a aVar, InterfaceC8303p interfaceC8303p);

        /* JADX INFO: renamed from: v1 */
        AbstractC8312y.c mo35692v1();
    }

    private C8295h() {
    }

    /* JADX INFO: renamed from: c */
    private Object m35662c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private static int m35663d(AbstractC8312y.b bVar, int i10, Object obj) {
        int iM35583C = C8293f.m35583C(i10);
        if (bVar == AbstractC8312y.b.f31491r) {
            iM35583C *= 2;
        }
        return iM35583C + m35664e(bVar, obj);
    }

    /* JADX INFO: renamed from: e */
    private static int m35664e(AbstractC8312y.b bVar, Object obj) {
        switch (a.f31409b[bVar.ordinal()]) {
            case 1:
                return C8293f.m35596g(((Double) obj).doubleValue());
            case 2:
                return C8293f.m35602m(((Float) obj).floatValue());
            case 3:
                return C8293f.m35606q(((Long) obj).longValue());
            case 4:
                return C8293f.m35585E(((Long) obj).longValue());
            case 5:
                return C8293f.m35605p(((Integer) obj).intValue());
            case 6:
                return C8293f.m35600k(((Long) obj).longValue());
            case 7:
                return C8293f.m35599j(((Integer) obj).intValue());
            case 8:
                return C8293f.m35591b(((Boolean) obj).booleanValue());
            case 9:
                return C8293f.m35582B((String) obj);
            case 10:
                return obj instanceof AbstractC8291d ? C8293f.m35594e((AbstractC8291d) obj) : C8293f.m35592c((byte[]) obj);
            case 11:
                return C8293f.m35584D(((Integer) obj).intValue());
            case 12:
                return C8293f.m35612w(((Integer) obj).intValue());
            case 13:
                return C8293f.m35613x(((Long) obj).longValue());
            case 14:
                return C8293f.m35614y(((Integer) obj).intValue());
            case 15:
                return C8293f.m35581A(((Long) obj).longValue());
            case 16:
                return C8293f.m35603n((InterfaceC8303p) obj);
            case 17:
                return C8293f.m35608s((InterfaceC8303p) obj);
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                return obj instanceof AbstractC8297j.a ? C8293f.m35598i(((AbstractC8297j.a) obj).getNumber()) : C8293f.m35598i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m35665f(b bVar, Object obj) {
        AbstractC8312y.b bVarMo35690i = bVar.mo35690i();
        int number = bVar.getNumber();
        if (!bVar.mo35689g()) {
            return m35663d(bVarMo35690i, number, obj);
        }
        int iM35663d = 0;
        if (bVar.mo35688A()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM35663d += m35664e(bVarMo35690i, it.next());
            }
            return C8293f.m35583C(number) + iM35663d + C8293f.m35610u(iM35663d);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iM35663d += m35663d(bVarMo35690i, number, it2.next());
        }
        return iM35663d;
    }

    /* JADX INFO: renamed from: g */
    public static C8295h m35666g() {
        return f31404d;
    }

    /* JADX INFO: renamed from: l */
    static int m35667l(AbstractC8312y.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.m35813b();
    }

    /* JADX INFO: renamed from: o */
    private boolean m35668o(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        if (bVar.mo35692v1() != AbstractC8312y.c.MESSAGE) {
            return true;
        }
        if (!bVar.mo35689g()) {
            Object value = entry.getValue();
            if (value instanceof InterfaceC8303p) {
                return ((InterfaceC8303p) value).mo27667d();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((InterfaceC8303p) it.next()).mo27667d()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m35669s(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.mo35689g()) {
            Object objM35678h = m35678h(bVar);
            if (objM35678h == null) {
                objM35678h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM35678h).add(m35662c(it.next()));
            }
            this.f31405a.m35783p(bVar, objM35678h);
            return;
        }
        if (bVar.mo35692v1() != AbstractC8312y.c.MESSAGE) {
            this.f31405a.m35783p(bVar, m35662c(value));
            return;
        }
        Object objM35678h2 = m35678h(bVar);
        if (objM35678h2 == null) {
            this.f31405a.m35783p(bVar, m35662c(value));
        } else {
            this.f31405a.m35783p(bVar, bVar.mo35691k1(((InterfaceC8303p) objM35678h2).mo27668e(), (InterfaceC8303p) value).build());
        }
    }

    /* JADX INFO: renamed from: t */
    public static C8295h m35670t() {
        return new C8295h();
    }

    /* JADX INFO: renamed from: u */
    public static Object m35671u(C8292e c8292e, AbstractC8312y.b bVar, boolean z10) {
        switch (a.f31409b[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(c8292e.m35567l());
            case 2:
                return Float.valueOf(c8292e.m35571p());
            case 3:
                return Long.valueOf(c8292e.m35574s());
            case 4:
                return Long.valueOf(c8292e.m35556L());
            case 5:
                return Integer.valueOf(c8292e.m35573r());
            case 6:
                return Long.valueOf(c8292e.m35570o());
            case 7:
                return Integer.valueOf(c8292e.m35569n());
            case 8:
                return Boolean.valueOf(c8292e.m35565j());
            case 9:
                return z10 ? c8292e.m35553I() : c8292e.m35552H();
            case 10:
                return c8292e.m35566k();
            case 11:
                return Integer.valueOf(c8292e.m35555K());
            case 12:
                return Integer.valueOf(c8292e.m35548D());
            case 13:
                return Long.valueOf(c8292e.m35549E());
            case 14:
                return Integer.valueOf(c8292e.m35550F());
            case 15:
                return Long.valueOf(c8292e.m35551G());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX INFO: renamed from: w */
    private static void m35672w(AbstractC8312y.b bVar, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f31408a[bVar.m35812a().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof AbstractC8291d) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof AbstractC8297j.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                z11 = obj instanceof InterfaceC8303p;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m35673x(C8293f c8293f, AbstractC8312y.b bVar, int i10, Object obj) throws IOException {
        if (bVar == AbstractC8312y.b.f31491r) {
            c8293f.m35630X(i10, (InterfaceC8303p) obj);
        } else {
            c8293f.m35654v0(i10, m35667l(bVar, false));
            m35674y(c8293f, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m35674y(C8293f c8293f, AbstractC8312y.b bVar, Object obj) throws IOException {
        switch (a.f31409b[bVar.ordinal()]) {
            case 1:
                c8293f.m35623Q(((Double) obj).doubleValue());
                break;
            case 2:
                c8293f.m35629W(((Float) obj).floatValue());
                break;
            case 3:
                c8293f.m35634b0(((Long) obj).longValue());
                break;
            case 4:
                c8293f.m35657y0(((Long) obj).longValue());
                break;
            case 5:
                c8293f.m35633a0(((Integer) obj).intValue());
                break;
            case 6:
                c8293f.m35627U(((Long) obj).longValue());
                break;
            case 7:
                c8293f.m35626T(((Integer) obj).intValue());
                break;
            case 8:
                c8293f.m35618L(((Boolean) obj).booleanValue());
                break;
            case 9:
                c8293f.m35653u0((String) obj);
                break;
            case 10:
                if (!(obj instanceof AbstractC8291d)) {
                    c8293f.m35619M((byte[]) obj);
                } else {
                    c8293f.m35621O((AbstractC8291d) obj);
                }
                break;
            case 11:
                c8293f.m35656x0(((Integer) obj).intValue());
                break;
            case 12:
                c8293f.m35648p0(((Integer) obj).intValue());
                break;
            case 13:
                c8293f.m35649q0(((Long) obj).longValue());
                break;
            case 14:
                c8293f.m35650r0(((Integer) obj).intValue());
                break;
            case 15:
                c8293f.m35652t0(((Long) obj).longValue());
                break;
            case 16:
                c8293f.m35631Y((InterfaceC8303p) obj);
                break;
            case 17:
                c8293f.m35636d0((InterfaceC8303p) obj);
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                if (!(obj instanceof AbstractC8297j.a)) {
                    c8293f.m35625S(((Integer) obj).intValue());
                } else {
                    c8293f.m35625S(((AbstractC8297j.a) obj).getNumber());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m35675z(b bVar, Object obj, C8293f c8293f) throws IOException {
        AbstractC8312y.b bVarMo35690i = bVar.mo35690i();
        int number = bVar.getNumber();
        if (!bVar.mo35689g()) {
            m35673x(c8293f, bVarMo35690i, number, obj);
            return;
        }
        List list = (List) obj;
        if (!bVar.mo35688A()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m35673x(c8293f, bVarMo35690i, number, it.next());
            }
            return;
        }
        c8293f.m35654v0(number, 2);
        Iterator it2 = list.iterator();
        int iM35664e = 0;
        while (it2.hasNext()) {
            iM35664e += m35664e(bVarMo35690i, it2.next());
        }
        c8293f.m35646n0(iM35664e);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            m35674y(c8293f, bVarMo35690i, it3.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35676a(b bVar, Object obj) {
        List arrayList;
        if (!bVar.mo35689g()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m35672w(bVar.mo35690i(), obj);
        Object objM35678h = m35678h(bVar);
        if (objM35678h == null) {
            arrayList = new ArrayList();
            this.f31405a.m35783p(bVar, arrayList);
        } else {
            arrayList = (List) objM35678h;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8295h clone() {
        C8295h c8295hM35670t = m35670t();
        for (int i10 = 0; i10 < this.f31405a.m35779j(); i10++) {
            Map.Entry entryM35778i = this.f31405a.m35778i(i10);
            c8295hM35670t.m35687v((b) entryM35778i.getKey(), entryM35778i.getValue());
        }
        for (Map.Entry entry : this.f31405a.m35780k()) {
            c8295hM35670t.m35687v((b) entry.getKey(), entry.getValue());
        }
        c8295hM35670t.f31407c = this.f31407c;
        return c8295hM35670t;
    }

    /* JADX INFO: renamed from: h */
    public Object m35678h(b bVar) {
        return this.f31405a.get(bVar);
    }

    /* JADX INFO: renamed from: i */
    public Object m35679i(b bVar, int i10) {
        if (!bVar.mo35689g()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM35678h = m35678h(bVar);
        if (objM35678h != null) {
            return ((List) objM35678h).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: j */
    public int m35680j(b bVar) {
        if (!bVar.mo35689g()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM35678h = m35678h(bVar);
        if (objM35678h == null) {
            return 0;
        }
        return ((List) objM35678h).size();
    }

    /* JADX INFO: renamed from: k */
    public int m35681k() {
        int iM35665f = 0;
        for (int i10 = 0; i10 < this.f31405a.m35779j(); i10++) {
            Map.Entry entryM35778i = this.f31405a.m35778i(i10);
            iM35665f += m35665f((b) entryM35778i.getKey(), entryM35778i.getValue());
        }
        for (Map.Entry entry : this.f31405a.m35780k()) {
            iM35665f += m35665f((b) entry.getKey(), entry.getValue());
        }
        return iM35665f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m35682m(b bVar) {
        if (bVar.mo35689g()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f31405a.get(bVar) != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m35683n() {
        for (int i10 = 0; i10 < this.f31405a.m35779j(); i10++) {
            if (!m35668o(this.f31405a.m35778i(i10))) {
                return false;
            }
        }
        Iterator it = this.f31405a.m35780k().iterator();
        while (it.hasNext()) {
            if (!m35668o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public Iterator m35684p() {
        return this.f31407c ? new C8299l(this.f31405a.entrySet().iterator()) : this.f31405a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: q */
    public void m35685q() {
        if (this.f31406b) {
            return;
        }
        this.f31405a.mo35782n();
        this.f31406b = true;
    }

    /* JADX INFO: renamed from: r */
    public void m35686r(C8295h c8295h) {
        for (int i10 = 0; i10 < c8295h.f31405a.m35779j(); i10++) {
            m35669s(c8295h.f31405a.m35778i(i10));
        }
        Iterator it = c8295h.f31405a.m35780k().iterator();
        while (it.hasNext()) {
            m35669s((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    public void m35687v(b bVar, Object obj) {
        if (!bVar.mo35689g()) {
            m35672w(bVar.mo35690i(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m35672w(bVar.mo35690i(), it.next());
            }
            obj = arrayList;
        }
        this.f31405a.m35783p(bVar, obj);
    }

    private C8295h(boolean z10) {
        m35685q();
    }
}
