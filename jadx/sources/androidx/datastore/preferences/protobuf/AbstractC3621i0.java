package androidx.datastore.preferences.protobuf;

import com.facebook.imageutils.JfifUtil;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3621i0 {

    /* JADX INFO: renamed from: a */
    private static final Unsafe f14213a = m15344A();

    /* JADX INFO: renamed from: b */
    private static final Class f14214b = AbstractC3610d.m15073b();

    /* JADX INFO: renamed from: c */
    private static final boolean f14215c = m15373m(Long.TYPE);

    /* JADX INFO: renamed from: d */
    private static final boolean f14216d = m15373m(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    private static final e f14217e = m15385y();

    /* JADX INFO: renamed from: f */
    private static final boolean f14218f = m15360Q();

    /* JADX INFO: renamed from: g */
    private static final boolean f14219g = m15359P();

    /* JADX INFO: renamed from: h */
    static final long f14220h;

    /* JADX INFO: renamed from: i */
    private static final long f14221i;

    /* JADX INFO: renamed from: j */
    private static final long f14222j;

    /* JADX INFO: renamed from: k */
    private static final long f14223k;

    /* JADX INFO: renamed from: l */
    private static final long f14224l;

    /* JADX INFO: renamed from: m */
    private static final long f14225m;

    /* JADX INFO: renamed from: n */
    private static final long f14226n;

    /* JADX INFO: renamed from: o */
    private static final long f14227o;

    /* JADX INFO: renamed from: p */
    private static final long f14228p;

    /* JADX INFO: renamed from: q */
    private static final long f14229q;

    /* JADX INFO: renamed from: r */
    private static final long f14230r;

    /* JADX INFO: renamed from: s */
    private static final long f14231s;

    /* JADX INFO: renamed from: t */
    private static final long f14232t;

    /* JADX INFO: renamed from: u */
    private static final long f14233u;

    /* JADX INFO: renamed from: v */
    private static final int f14234v;

    /* JADX INFO: renamed from: w */
    static final boolean f14235w;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo15388c(Object obj, long j10) {
            return AbstractC3621i0.f14235w ? AbstractC3621i0.m15377q(obj, j10) : AbstractC3621i0.m15378r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: d */
        public double mo15389d(Object obj, long j10) {
            return Double.longBitsToDouble(m15400g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: e */
        public float mo15390e(Object obj, long j10) {
            return Float.intBitsToFloat(m15399f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: j */
        public void mo15391j(Object obj, long j10, boolean z10) {
            if (AbstractC3621i0.f14235w) {
                AbstractC3621i0.m15349F(obj, j10, z10);
            } else {
                AbstractC3621i0.m15350G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: k */
        public void mo15392k(Object obj, long j10, byte b10) {
            if (AbstractC3621i0.f14235w) {
                AbstractC3621i0.m15352I(obj, j10, b10);
            } else {
                AbstractC3621i0.m15353J(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: l */
        public void mo15393l(Object obj, long j10, double d10) {
            m15404o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: m */
        public void mo15394m(Object obj, long j10, float f10) {
            m15403n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo15395r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo15388c(Object obj, long j10) {
            return AbstractC3621i0.f14235w ? AbstractC3621i0.m15377q(obj, j10) : AbstractC3621i0.m15378r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: d */
        public double mo15389d(Object obj, long j10) {
            return Double.longBitsToDouble(m15400g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: e */
        public float mo15390e(Object obj, long j10) {
            return Float.intBitsToFloat(m15399f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: j */
        public void mo15391j(Object obj, long j10, boolean z10) {
            if (AbstractC3621i0.f14235w) {
                AbstractC3621i0.m15349F(obj, j10, z10);
            } else {
                AbstractC3621i0.m15350G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: k */
        public void mo15392k(Object obj, long j10, byte b10) {
            if (AbstractC3621i0.f14235w) {
                AbstractC3621i0.m15352I(obj, j10, b10);
            } else {
                AbstractC3621i0.m15353J(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: l */
        public void mo15393l(Object obj, long j10, double d10) {
            m15404o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: m */
        public void mo15394m(Object obj, long j10, float f10) {
            m15403n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo15395r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo15388c(Object obj, long j10) {
            return this.f14236a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: d */
        public double mo15389d(Object obj, long j10) {
            return this.f14236a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: e */
        public float mo15390e(Object obj, long j10) {
            return this.f14236a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: j */
        public void mo15391j(Object obj, long j10, boolean z10) {
            this.f14236a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: k */
        public void mo15392k(Object obj, long j10, byte b10) {
            this.f14236a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: l */
        public void mo15393l(Object obj, long j10, double d10) {
            this.f14236a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: m */
        public void mo15394m(Object obj, long j10, float f10) {
            this.f14236a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: q */
        public boolean mo15396q() {
            if (!super.mo15396q()) {
                return false;
            }
            try {
                Class<?> cls = this.f14236a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                AbstractC3621i0.m15347D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3621i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo15395r() {
            if (!super.mo15395r()) {
                return false;
            }
            try {
                Class<?> cls = this.f14236a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                AbstractC3621i0.m15347D(th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class e {

        /* JADX INFO: renamed from: a */
        Unsafe f14236a;

        e(Unsafe unsafe) {
            this.f14236a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m15397a(Class cls) {
            return this.f14236a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m15398b(Class cls) {
            return this.f14236a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo15388c(Object obj, long j10);

        /* JADX INFO: renamed from: d */
        public abstract double mo15389d(Object obj, long j10);

        /* JADX INFO: renamed from: e */
        public abstract float mo15390e(Object obj, long j10);

        /* JADX INFO: renamed from: f */
        public final int m15399f(Object obj, long j10) {
            return this.f14236a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: g */
        public final long m15400g(Object obj, long j10) {
            return this.f14236a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final Object m15401h(Object obj, long j10) {
            return this.f14236a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final long m15402i(Field field) {
            return this.f14236a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo15391j(Object obj, long j10, boolean z10);

        /* JADX INFO: renamed from: k */
        public abstract void mo15392k(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: l */
        public abstract void mo15393l(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: m */
        public abstract void mo15394m(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: n */
        public final void m15403n(Object obj, long j10, int i10) {
            this.f14236a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: o */
        public final void m15404o(Object obj, long j10, long j11) {
            this.f14236a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: p */
        public final void m15405p(Object obj, long j10, Object obj2) {
            this.f14236a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: q */
        public boolean mo15396q() {
            Unsafe unsafe = this.f14236a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                AbstractC3621i0.m15347D(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo15395r() {
            Unsafe unsafe = this.f14236a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC3621i0.m15372l() != null;
            } catch (Throwable th) {
                AbstractC3621i0.m15347D(th);
                return false;
            }
        }
    }

    static {
        long jM15370j = m15370j(byte[].class);
        f14220h = jM15370j;
        f14221i = m15370j(boolean[].class);
        f14222j = m15371k(boolean[].class);
        f14223k = m15370j(int[].class);
        f14224l = m15371k(int[].class);
        f14225m = m15370j(long[].class);
        f14226n = m15371k(long[].class);
        f14227o = m15370j(float[].class);
        f14228p = m15371k(float[].class);
        f14229q = m15370j(double[].class);
        f14230r = m15371k(double[].class);
        f14231s = m15370j(Object[].class);
        f14232t = m15371k(Object[].class);
        f14233u = m15375o(m15372l());
        f14234v = (int) (jM15370j & 7);
        f14235w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    static Unsafe m15344A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    static boolean m15345B() {
        return f14219g;
    }

    /* JADX INFO: renamed from: C */
    static boolean m15346C() {
        return f14218f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static void m15347D(Throwable th) {
        Logger.getLogger(AbstractC3621i0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: E */
    static void m15348E(Object obj, long j10, boolean z10) {
        f14217e.mo15391j(obj, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static void m15349F(Object obj, long j10, boolean z10) {
        m15352I(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static void m15350G(Object obj, long j10, boolean z10) {
        m15353J(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: H */
    static void m15351H(byte[] bArr, long j10, byte b10) {
        f14217e.mo15392k(bArr, f14220h + j10, b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static void m15352I(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM15383w = m15383w(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m15356M(obj, j11, ((255 & b10) << i10) | (iM15383w & (~(JfifUtil.MARKER_FIRST_BYTE << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static void m15353J(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m15356M(obj, j11, ((255 & b10) << i10) | (m15383w(obj, j11) & (~(JfifUtil.MARKER_FIRST_BYTE << i10))));
    }

    /* JADX INFO: renamed from: K */
    static void m15354K(Object obj, long j10, double d10) {
        f14217e.mo15393l(obj, j10, d10);
    }

    /* JADX INFO: renamed from: L */
    static void m15355L(Object obj, long j10, float f10) {
        f14217e.mo15394m(obj, j10, f10);
    }

    /* JADX INFO: renamed from: M */
    static void m15356M(Object obj, long j10, int i10) {
        f14217e.m15403n(obj, j10, i10);
    }

    /* JADX INFO: renamed from: N */
    static void m15357N(Object obj, long j10, long j11) {
        f14217e.m15404o(obj, j10, j11);
    }

    /* JADX INFO: renamed from: O */
    static void m15358O(Object obj, long j10, Object obj2) {
        f14217e.m15405p(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: P */
    private static boolean m15359P() {
        e eVar = f14217e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo15396q();
    }

    /* JADX INFO: renamed from: Q */
    private static boolean m15360Q() {
        e eVar = f14217e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo15395r();
    }

    /* JADX INFO: renamed from: i */
    static Object m15369i(Class cls) {
        try {
            return f14213a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m15370j(Class cls) {
        if (f14219g) {
            return f14217e.m15397a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private static int m15371k(Class cls) {
        if (f14219g) {
            return f14217e.m15398b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static Field m15372l() {
        Field fieldM15374n;
        if (AbstractC3610d.m15074c() && (fieldM15374n = m15374n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM15374n;
        }
        Field fieldM15374n2 = m15374n(Buffer.class, "address");
        if (fieldM15374n2 == null || fieldM15374n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM15374n2;
    }

    /* JADX INFO: renamed from: m */
    static boolean m15373m(Class cls) {
        if (!AbstractC3610d.m15074c()) {
            return false;
        }
        try {
            Class cls2 = f14214b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    private static Field m15374n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private static long m15375o(Field field) {
        e eVar;
        if (field == null || (eVar = f14217e) == null) {
            return -1L;
        }
        return eVar.m15402i(field);
    }

    /* JADX INFO: renamed from: p */
    static boolean m15376p(Object obj, long j10) {
        return f14217e.mo15388c(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static boolean m15377q(Object obj, long j10) {
        return m15379s(obj, j10) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static boolean m15378r(Object obj, long j10) {
        return m15380t(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: s */
    private static byte m15379s(Object obj, long j10) {
        return (byte) ((m15383w(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: t */
    private static byte m15380t(Object obj, long j10) {
        return (byte) ((m15383w(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: u */
    static double m15381u(Object obj, long j10) {
        return f14217e.mo15389d(obj, j10);
    }

    /* JADX INFO: renamed from: v */
    static float m15382v(Object obj, long j10) {
        return f14217e.mo15390e(obj, j10);
    }

    /* JADX INFO: renamed from: w */
    static int m15383w(Object obj, long j10) {
        return f14217e.m15399f(obj, j10);
    }

    /* JADX INFO: renamed from: x */
    static long m15384x(Object obj, long j10) {
        return f14217e.m15400g(obj, j10);
    }

    /* JADX INFO: renamed from: y */
    private static e m15385y() {
        Unsafe unsafe = f14213a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC3610d.m15074c()) {
            return new d(unsafe);
        }
        if (f14215c) {
            return new c(unsafe);
        }
        if (f14216d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    static Object m15386z(Object obj, long j10) {
        return f14217e.m15401h(obj, j10);
    }
}
