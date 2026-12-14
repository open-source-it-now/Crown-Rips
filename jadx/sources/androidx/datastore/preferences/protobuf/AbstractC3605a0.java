package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3605a0 {

    /* JADX INFO: renamed from: a */
    private static final Class f14131a = m14987A();

    /* JADX INFO: renamed from: b */
    private static final AbstractC3615f0 f14132b = m14988B();

    /* JADX INFO: renamed from: c */
    private static final AbstractC3615f0 f14133c = new C3619h0();

    /* JADX INFO: renamed from: A */
    private static Class m14987A() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    private static AbstractC3615f0 m14988B() {
        try {
            Class clsM14989C = m14989C();
            if (clsM14989C == null) {
                return null;
            }
            return (AbstractC3615f0) clsM14989C.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static Class m14989C() {
        if (C3598U.f14121d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    static void m14990D(AbstractC3629n abstractC3629n, Object obj, Object obj2) {
        C3632q c3632qMo15504c = abstractC3629n.mo15504c(obj2);
        if (c3632qMo15504c.m15531j()) {
            return;
        }
        abstractC3629n.mo15505d(obj).m15535p(c3632qMo15504c);
    }

    /* JADX INFO: renamed from: E */
    static void m14991E(InterfaceC3583E interfaceC3583E, Object obj, Object obj2, long j10) {
        AbstractC3621i0.m15358O(obj, j10, interfaceC3583E.mo14824a(AbstractC3621i0.m15386z(obj, j10), AbstractC3621i0.m15386z(obj2, j10)));
    }

    /* JADX INFO: renamed from: F */
    static void m14992F(AbstractC3615f0 abstractC3615f0, Object obj, Object obj2) {
        abstractC3615f0.mo15121p(obj, abstractC3615f0.mo15117k(abstractC3615f0.mo15113g(obj), abstractC3615f0.mo15113g(obj2)));
    }

    /* JADX INFO: renamed from: G */
    public static void m14993G(Class cls) {
        Class cls2;
        if (!AbstractC3635t.class.isAssignableFrom(cls) && !C3598U.f14121d && (cls2 = f14131a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* JADX INFO: renamed from: H */
    static boolean m14994H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: I */
    static Object m14995I(Object obj, int i10, int i11, Object obj2, AbstractC3615f0 abstractC3615f0) {
        if (obj2 == null) {
            obj2 = abstractC3615f0.mo15112f(obj);
        }
        abstractC3615f0.mo15111e(obj2, i10, i11);
        return obj2;
    }

    /* JADX INFO: renamed from: J */
    public static AbstractC3615f0 m14996J() {
        return f14132b;
    }

    /* JADX INFO: renamed from: K */
    public static AbstractC3615f0 m14997K() {
        return f14133c;
    }

    /* JADX INFO: renamed from: L */
    public static void m14998L(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15424A(i10, list, z10);
    }

    /* JADX INFO: renamed from: M */
    public static void m14999M(int i10, List list, InterfaceC3627l0 interfaceC3627l0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15437N(i10, list);
    }

    /* JADX INFO: renamed from: N */
    public static void m15000N(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15434K(i10, list, z10);
    }

    /* JADX INFO: renamed from: O */
    public static void m15001O(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15433J(i10, list, z10);
    }

    /* JADX INFO: renamed from: P */
    public static void m15002P(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15465y(i10, list, z10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m15003Q(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15461u(i10, list, z10);
    }

    /* JADX INFO: renamed from: R */
    public static void m15004R(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15439a(i10, list, z10);
    }

    /* JADX INFO: renamed from: S */
    public static void m15005S(int i10, List list, InterfaceC3627l0 interfaceC3627l0, InterfaceC3602Y interfaceC3602Y) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15452l(i10, list, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: T */
    public static void m15006T(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15455o(i10, list, z10);
    }

    /* JADX INFO: renamed from: U */
    public static void m15007U(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15432I(i10, list, z10);
    }

    /* JADX INFO: renamed from: V */
    public static void m15008V(int i10, List list, InterfaceC3627l0 interfaceC3627l0, InterfaceC3602Y interfaceC3602Y) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15450j(i10, list, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: W */
    public static void m15009W(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15462v(i10, list, z10);
    }

    /* JADX INFO: renamed from: X */
    public static void m15010X(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15444f(i10, list, z10);
    }

    /* JADX INFO: renamed from: Y */
    public static void m15011Y(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15430G(i10, list, z10);
    }

    /* JADX INFO: renamed from: Z */
    public static void m15012Z(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15426C(i10, list, z10);
    }

    /* JADX INFO: renamed from: a */
    static int m15013a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(size) : size * AbstractC3620i.m15261c(i10, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m15014a0(int i10, List list, InterfaceC3627l0 interfaceC3627l0) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15451k(i10, list);
    }

    /* JADX INFO: renamed from: b */
    static int m15015b(List list) {
        return list.size();
    }

    /* JADX INFO: renamed from: b0 */
    public static void m15016b0(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15425B(i10, list, z10);
    }

    /* JADX INFO: renamed from: c */
    static int m15017c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15252O = size * AbstractC3620i.m15252O(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iM15252O += AbstractC3620i.m15265g((AbstractC3614f) list.get(i11));
        }
        return iM15252O;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m15018c0(int i10, List list, InterfaceC3627l0 interfaceC3627l0, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3627l0.mo15446g(i10, list, z10);
    }

    /* JADX INFO: renamed from: d */
    static int m15019d(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15020e = m15020e(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15020e) : iM15020e + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: e */
    static int m15020e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15269k = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15269k += AbstractC3620i.m15269k(((Integer) list.get(i10)).intValue());
        }
        return iM15269k;
    }

    /* JADX INFO: renamed from: f */
    static int m15021f(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(size * 4) : size * AbstractC3620i.m15270l(i10, 0);
    }

    /* JADX INFO: renamed from: g */
    static int m15022g(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: h */
    static int m15023h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(size * 8) : size * AbstractC3620i.m15272n(i10, 0L);
    }

    /* JADX INFO: renamed from: i */
    static int m15024i(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: j */
    static int m15025j(int i10, List list, InterfaceC3602Y interfaceC3602Y) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15276r = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iM15276r += AbstractC3620i.m15276r(i10, (InterfaceC3588J) list.get(i11), interfaceC3602Y);
        }
        return iM15276r;
    }

    /* JADX INFO: renamed from: k */
    static int m15026k(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15027l = m15027l(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15027l) : iM15027l + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: l */
    static int m15027l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15280v = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15280v += AbstractC3620i.m15280v(((Integer) list.get(i10)).intValue());
        }
        return iM15280v;
    }

    /* JADX INFO: renamed from: m */
    static int m15028m(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iM15029n = m15029n(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15029n) : iM15029n + (list.size() * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: n */
    static int m15029n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15282x = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15282x += AbstractC3620i.m15282x(((Long) list.get(i10)).longValue());
        }
        return iM15282x;
    }

    /* JADX INFO: renamed from: o */
    static int m15030o(int i10, Object obj, InterfaceC3602Y interfaceC3602Y) {
        return AbstractC3620i.m15284z(i10, (InterfaceC3588J) obj, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: p */
    static int m15031p(int i10, List list, InterfaceC3602Y interfaceC3602Y) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15252O = AbstractC3620i.m15252O(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iM15252O += AbstractC3620i.m15239B((InterfaceC3588J) list.get(i11), interfaceC3602Y);
        }
        return iM15252O;
    }

    /* JADX INFO: renamed from: q */
    static int m15032q(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15033r = m15033r(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15033r) : iM15033r + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: r */
    static int m15033r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15247J = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15247J += AbstractC3620i.m15247J(((Integer) list.get(i10)).intValue());
        }
        return iM15247J;
    }

    /* JADX INFO: renamed from: s */
    static int m15034s(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15035t = m15035t(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15035t) : iM15035t + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: t */
    static int m15035t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15249L = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15249L += AbstractC3620i.m15249L(((Long) list.get(i10)).longValue());
        }
        return iM15249L;
    }

    /* JADX INFO: renamed from: u */
    static int m15036u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15252O = AbstractC3620i.m15252O(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iM15252O += obj instanceof AbstractC3614f ? AbstractC3620i.m15265g((AbstractC3614f) obj) : AbstractC3620i.m15251N((String) obj);
        }
        return iM15252O;
    }

    /* JADX INFO: renamed from: v */
    static int m15037v(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15038w = m15038w(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15038w) : iM15038w + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: w */
    static int m15038w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15254Q = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15254Q += AbstractC3620i.m15254Q(((Integer) list.get(i10)).intValue());
        }
        return iM15254Q;
    }

    /* JADX INFO: renamed from: x */
    static int m15039x(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15040y = m15040y(list);
        return z10 ? AbstractC3620i.m15252O(i10) + AbstractC3620i.m15283y(iM15040y) : iM15040y + (size * AbstractC3620i.m15252O(i10));
    }

    /* JADX INFO: renamed from: y */
    static int m15040y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM15256S = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM15256S += AbstractC3620i.m15256S(((Long) list.get(i10)).longValue());
        }
        return iM15256S;
    }

    /* JADX INFO: renamed from: z */
    static Object m15041z(Object obj, int i10, List list, AbstractC3636u.a aVar, Object obj2, AbstractC3615f0 abstractC3615f0) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!aVar.m15587a(iIntValue)) {
                    obj2 = m14995I(obj, i10, iIntValue, obj2, abstractC3615f0);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (aVar.m15587a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = m14995I(obj, i10, iIntValue2, obj2, abstractC3615f0);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }
}
