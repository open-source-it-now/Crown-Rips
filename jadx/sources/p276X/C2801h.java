package p276X;

import androidx.datastore.preferences.protobuf.AbstractC3614f;
import androidx.datastore.preferences.protobuf.AbstractC3635t;
import androidx.datastore.preferences.protobuf.InterfaceC3589K;
import androidx.datastore.preferences.protobuf.InterfaceC3596S;

/* JADX INFO: renamed from: X.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2801h extends AbstractC3635t implements InterfaceC3589K {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C2801h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC3596S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: renamed from: X.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3635t.a implements InterfaceC3589K {
        /* synthetic */ a(AbstractC2798e abstractC2798e) {
            this();
        }

        /* JADX INFO: renamed from: r */
        public a m10884r(boolean z10) {
            m15577m();
            ((C2801h) this.f14362b).m10867i0(z10);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m10885s(AbstractC3614f abstractC3614f) {
            m15577m();
            ((C2801h) this.f14362b).m10868j0(abstractC3614f);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m10886t(double d10) {
            m15577m();
            ((C2801h) this.f14362b).m10869k0(d10);
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m10887u(float f10) {
            m15577m();
            ((C2801h) this.f14362b).m10870l0(f10);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m10888v(int i10) {
            m15577m();
            ((C2801h) this.f14362b).m10871m0(i10);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m10889w(long j10) {
            m15577m();
            ((C2801h) this.f14362b).m10872n0(j10);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public a m10890x(String str) {
            m15577m();
            ((C2801h) this.f14362b).m10873o0(str);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public a m10891y(C2800g.a aVar) {
            m15577m();
            ((C2801h) this.f14362b).m10874p0((C2800g) aVar.m15574j());
            return this;
        }

        private a() {
            super(C2801h.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: X.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* JADX INFO: renamed from: a */
        private final int f9998a;

        b(int i10) {
            this.f9998a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static b m10893b(int i10) {
            switch (i10) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        C2801h c2801h = new C2801h();
        DEFAULT_INSTANCE = c2801h;
        AbstractC3635t.m15547L(C2801h.class, c2801h);
    }

    private C2801h() {
    }

    /* JADX INFO: renamed from: Z */
    public static C2801h m10865Z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: h0 */
    public static a m10866h0() {
        return (a) DEFAULT_INSTANCE.m15565p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m10867i0(boolean z10) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m10868j0(AbstractC3614f abstractC3614f) {
        abstractC3614f.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC3614f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public void m10869k0(double d10) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public void m10870l0(float f10) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public void m10871m0(int i10) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public void m10872n0(long j10) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public void m10873o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m10874p0(C2800g c2800g) {
        c2800g.getClass();
        this.value_ = c2800g;
        this.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: X */
    public boolean m10875X() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC3614f m10876Y() {
        return this.valueCase_ == 8 ? (AbstractC3614f) this.value_ : AbstractC3614f.f14159b;
    }

    /* JADX INFO: renamed from: a0 */
    public double m10877a0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: b0 */
    public float m10878b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c0 */
    public int m10879c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public long m10880d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e0 */
    public String m10881e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: f0 */
    public C2800g m10882f0() {
        return this.valueCase_ == 6 ? (C2800g) this.value_ : C2800g.m10852S();
    }

    /* JADX INFO: renamed from: g0 */
    public b m10883g0() {
        return b.m10893b(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3635t
    /* JADX INFO: renamed from: s */
    protected final Object mo10846s(AbstractC3635t.d dVar, Object obj, Object obj2) {
        InterfaceC3596S bVar;
        int i10 = AbstractC2798e.f9986a[dVar.ordinal()];
        AbstractC2798e abstractC2798e = null;
        switch (i10) {
            case 1:
                return new C2801h();
            case 2:
                return new a(abstractC2798e);
            case 3:
                return AbstractC3635t.m15544H(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C2800g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3596S interfaceC3596S = PARSER;
                if (interfaceC3596S != null) {
                    return interfaceC3596S;
                }
                synchronized (C2801h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC3635t.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
