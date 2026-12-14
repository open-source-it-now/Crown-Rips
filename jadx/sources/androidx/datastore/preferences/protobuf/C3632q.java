package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3267b;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3632q {

    /* JADX INFO: renamed from: d */
    private static final C3632q f14287d = new C3632q(true);

    /* JADX INFO: renamed from: a */
    private final AbstractC3607b0 f14288a;

    /* JADX INFO: renamed from: b */
    private boolean f14289b;

    /* JADX INFO: renamed from: c */
    private boolean f14290c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14291a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f14292b;

        static {
            int[] iArr = new int[AbstractC3625k0.b.values().length];
            f14292b = iArr;
            try {
                iArr[AbstractC3625k0.b.f14245c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14246d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14247e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14248f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14249i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14250n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14251o.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14252p.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14254r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14255s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14253q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14256t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14257u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14259w.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14260x.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14261y.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14262z.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14292b[AbstractC3625k0.b.f14258v.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[AbstractC3625k0.c.values().length];
            f14291a = iArr2;
            try {
                iArr2[AbstractC3625k0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14291a[AbstractC3625k0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14291a[AbstractC3625k0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14291a[AbstractC3625k0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14291a[AbstractC3625k0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14291a[AbstractC3625k0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14291a[AbstractC3625k0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14291a[AbstractC3625k0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14291a[AbstractC3625k0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b extends Comparable {
        /* JADX INFO: renamed from: A */
        boolean m15537A();

        /* JADX INFO: renamed from: g */
        boolean m15538g();

        int getNumber();

        /* JADX INFO: renamed from: i */
        AbstractC3625k0.b m15539i();
    }

    private C3632q() {
        this.f14288a = AbstractC3607b0.m15051r();
    }

    /* JADX INFO: renamed from: b */
    static int m15515b(AbstractC3625k0.b bVar, int i10, Object obj) {
        int iM15252O = AbstractC3620i.m15252O(i10);
        if (bVar == AbstractC3625k0.b.f14254r) {
            iM15252O *= 2;
        }
        return iM15252O + m15516c(bVar, obj);
    }

    /* JADX INFO: renamed from: c */
    static int m15516c(AbstractC3625k0.b bVar, Object obj) {
        switch (a.f14292b[bVar.ordinal()]) {
            case 1:
                return AbstractC3620i.m15267i(((Double) obj).doubleValue());
            case 2:
                return AbstractC3620i.m15275q(((Float) obj).floatValue());
            case 3:
                return AbstractC3620i.m15282x(((Long) obj).longValue());
            case 4:
                return AbstractC3620i.m15256S(((Long) obj).longValue());
            case 5:
                return AbstractC3620i.m15280v(((Integer) obj).intValue());
            case 6:
                return AbstractC3620i.m15273o(((Long) obj).longValue());
            case 7:
                return AbstractC3620i.m15271m(((Integer) obj).intValue());
            case 8:
                return AbstractC3620i.m15262d(((Boolean) obj).booleanValue());
            case 9:
                return AbstractC3620i.m15277s((InterfaceC3588J) obj);
            case 10:
                return AbstractC3620i.m15238A((InterfaceC3588J) obj);
            case 11:
                return obj instanceof AbstractC3614f ? AbstractC3620i.m15265g((AbstractC3614f) obj) : AbstractC3620i.m15251N((String) obj);
            case 12:
                return obj instanceof AbstractC3614f ? AbstractC3620i.m15265g((AbstractC3614f) obj) : AbstractC3620i.m15263e((byte[]) obj);
            case 13:
                return AbstractC3620i.m15254Q(((Integer) obj).intValue());
            case 14:
                return AbstractC3620i.m15243F(((Integer) obj).intValue());
            case 15:
                return AbstractC3620i.m15245H(((Long) obj).longValue());
            case 16:
                return AbstractC3620i.m15247J(((Integer) obj).intValue());
            case 17:
                return AbstractC3620i.m15249L(((Long) obj).longValue());
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                return AbstractC3620i.m15269k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m15517d(b bVar, Object obj) {
        AbstractC3625k0.b bVarM15539i = bVar.m15539i();
        int number = bVar.getNumber();
        if (!bVar.m15538g()) {
            return m15515b(bVarM15539i, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!bVar.m15537A()) {
            int iM15515b = 0;
            while (i10 < size) {
                iM15515b += m15515b(bVarM15539i, number, list.get(i10));
                i10++;
            }
            return iM15515b;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM15516c = 0;
        while (i10 < size) {
            iM15516c += m15516c(bVarM15539i, list.get(i10));
            i10++;
        }
        return AbstractC3620i.m15252O(number) + iM15516c + AbstractC3620i.m15254Q(iM15516c);
    }

    /* JADX INFO: renamed from: g */
    private int m15518g(Map.Entry entry) {
        AbstractC3267b.m12643a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* JADX INFO: renamed from: i */
    static int m15519i(AbstractC3625k0.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.m15496b();
    }

    /* JADX INFO: renamed from: l */
    private static boolean m15520l(Map.Entry entry) {
        AbstractC3267b.m12643a(entry.getKey());
        throw null;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m15521m(AbstractC3625k0.b bVar, Object obj) {
        AbstractC3636u.m15580a(obj);
        switch (a.f14291a[bVar.m15495a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC3614f) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case 9:
                return obj instanceof InterfaceC3588J;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m15522q(Map.Entry entry) {
        AbstractC3267b.m12643a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public static C3632q m15523r() {
        return new C3632q();
    }

    /* JADX INFO: renamed from: t */
    private void m15524t(b bVar, Object obj) {
        if (!m15521m(bVar.m15539i(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.getNumber()), bVar.m15539i().m15495a(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: u */
    static void m15525u(AbstractC3620i abstractC3620i, AbstractC3625k0.b bVar, int i10, Object obj) {
        if (bVar == AbstractC3625k0.b.f14254r) {
            abstractC3620i.m15322q0(i10, (InterfaceC3588J) obj);
        } else {
            abstractC3620i.mo15297M0(i10, m15519i(bVar, false));
            m15526v(abstractC3620i, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: v */
    static void m15526v(AbstractC3620i abstractC3620i, AbstractC3625k0.b bVar, Object obj) {
        switch (a.f14292b[bVar.ordinal()]) {
            case 1:
                abstractC3620i.m15313h0(((Double) obj).doubleValue());
                break;
            case 2:
                abstractC3620i.m15321p0(((Float) obj).floatValue());
                break;
            case 3:
                abstractC3620i.m15329x0(((Long) obj).longValue());
                break;
            case 4:
                abstractC3620i.mo15301Q0(((Long) obj).longValue());
                break;
            case 5:
                abstractC3620i.mo15327v0(((Integer) obj).intValue());
                break;
            case 6:
                abstractC3620i.mo15319n0(((Long) obj).longValue());
                break;
            case 7:
                abstractC3620i.mo15317l0(((Integer) obj).intValue());
                break;
            case 8:
                abstractC3620i.m15307b0(((Boolean) obj).booleanValue());
                break;
            case 9:
                abstractC3620i.m15324s0((InterfaceC3588J) obj);
                break;
            case 10:
                abstractC3620i.mo15331z0((InterfaceC3588J) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC3614f)) {
                    abstractC3620i.mo15296L0((String) obj);
                } else {
                    abstractC3620i.mo15311f0((AbstractC3614f) obj);
                }
                break;
            case 12:
                if (!(obj instanceof AbstractC3614f)) {
                    abstractC3620i.m15308c0((byte[]) obj);
                } else {
                    abstractC3620i.mo15311f0((AbstractC3614f) obj);
                }
                break;
            case 13:
                abstractC3620i.mo15299O0(((Integer) obj).intValue());
                break;
            case 14:
                abstractC3620i.m15288D0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC3620i.m15290F0(((Long) obj).longValue());
                break;
            case 16:
                abstractC3620i.m15292H0(((Integer) obj).intValue());
                break;
            case 17:
                abstractC3620i.m15294J0(((Long) obj).longValue());
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                abstractC3620i.m15315j0(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3632q clone() {
        C3632q c3632qM15523r = m15523r();
        int iM15055l = this.f14288a.m15055l();
        for (int i10 = 0; i10 < iM15055l; i10++) {
            Map.Entry entryM15054k = this.f14288a.m15054k(i10);
            AbstractC3267b.m12643a(entryM15054k.getKey());
            c3632qM15523r.m15536s(null, entryM15054k.getValue());
        }
        for (Map.Entry entry : this.f14288a.m15057n()) {
            AbstractC3267b.m12643a(entry.getKey());
            c3632qM15523r.m15536s(null, entry.getValue());
        }
        c3632qM15523r.f14290c = this.f14290c;
        return c3632qM15523r;
    }

    /* JADX INFO: renamed from: e */
    Iterator m15528e() {
        if (m15531j()) {
            return Collections.emptyIterator();
        }
        return this.f14290c ? new C3639x(this.f14288a.m15053i().iterator()) : this.f14288a.m15053i().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3632q) {
            return this.f14288a.equals(((C3632q) obj).f14288a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m15529f() {
        int iM15055l = this.f14288a.m15055l();
        int iM15518g = 0;
        for (int i10 = 0; i10 < iM15055l; i10++) {
            iM15518g += m15518g(this.f14288a.m15054k(i10));
        }
        Iterator it = this.f14288a.m15057n().iterator();
        while (it.hasNext()) {
            iM15518g += m15518g((Map.Entry) it.next());
        }
        return iM15518g;
    }

    /* JADX INFO: renamed from: h */
    public int m15530h() {
        int iM15055l = this.f14288a.m15055l();
        int iM15517d = 0;
        for (int i10 = 0; i10 < iM15055l; i10++) {
            Map.Entry entryM15054k = this.f14288a.m15054k(i10);
            AbstractC3267b.m12643a(entryM15054k.getKey());
            iM15517d += m15517d(null, entryM15054k.getValue());
        }
        for (Map.Entry entry : this.f14288a.m15057n()) {
            AbstractC3267b.m12643a(entry.getKey());
            iM15517d += m15517d(null, entry.getValue());
        }
        return iM15517d;
    }

    public int hashCode() {
        return this.f14288a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    boolean m15531j() {
        return this.f14288a.isEmpty();
    }

    /* JADX INFO: renamed from: k */
    public boolean m15532k() {
        int iM15055l = this.f14288a.m15055l();
        for (int i10 = 0; i10 < iM15055l; i10++) {
            if (!m15520l(this.f14288a.m15054k(i10))) {
                return false;
            }
        }
        Iterator it = this.f14288a.m15057n().iterator();
        while (it.hasNext()) {
            if (!m15520l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public Iterator m15533n() {
        if (m15531j()) {
            return Collections.emptyIterator();
        }
        return this.f14290c ? new C3639x(this.f14288a.entrySet().iterator()) : this.f14288a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: o */
    public void m15534o() {
        if (this.f14289b) {
            return;
        }
        int iM15055l = this.f14288a.m15055l();
        for (int i10 = 0; i10 < iM15055l; i10++) {
            Map.Entry entryM15054k = this.f14288a.m15054k(i10);
            if (entryM15054k.getValue() instanceof AbstractC3635t) {
                ((AbstractC3635t) entryM15054k.getValue()).m15555D();
            }
        }
        this.f14288a.mo15059q();
        this.f14289b = true;
    }

    /* JADX INFO: renamed from: p */
    public void m15535p(C3632q c3632q) {
        int iM15055l = c3632q.f14288a.m15055l();
        for (int i10 = 0; i10 < iM15055l; i10++) {
            m15522q(c3632q.f14288a.m15054k(i10));
        }
        Iterator it = c3632q.f14288a.m15057n().iterator();
        while (it.hasNext()) {
            m15522q((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: s */
    public void m15536s(b bVar, Object obj) {
        if (!bVar.m15538g()) {
            m15524t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m15524t(bVar, it.next());
            }
            obj = arrayList;
        }
        this.f14288a.m15060s(bVar, obj);
    }

    private C3632q(boolean z10) {
        this(AbstractC3607b0.m15051r());
        m15534o();
    }

    private C3632q(AbstractC3607b0 abstractC3607b0) {
        this.f14288a = abstractC3607b0;
        m15534o();
    }
}
