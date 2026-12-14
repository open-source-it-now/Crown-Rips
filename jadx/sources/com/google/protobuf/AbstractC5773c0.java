package com.google.protobuf;

import com.facebook.imageutils.JfifUtil;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5773c0 {

    /* JADX INFO: renamed from: a */
    private static final Unsafe f22262a = m24690B();

    /* JADX INFO: renamed from: b */
    private static final Class f22263b = AbstractC5774d.m24752b();

    /* JADX INFO: renamed from: c */
    private static final boolean f22264c = m24718m(Long.TYPE);

    /* JADX INFO: renamed from: d */
    private static final boolean f22265d = m24718m(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    private static final e f22266e = m24731z();

    /* JADX INFO: renamed from: f */
    private static final boolean f22267f = m24705Q();

    /* JADX INFO: renamed from: g */
    private static final boolean f22268g = m24704P();

    /* JADX INFO: renamed from: h */
    static final long f22269h;

    /* JADX INFO: renamed from: i */
    private static final long f22270i;

    /* JADX INFO: renamed from: j */
    private static final long f22271j;

    /* JADX INFO: renamed from: k */
    private static final long f22272k;

    /* JADX INFO: renamed from: l */
    private static final long f22273l;

    /* JADX INFO: renamed from: m */
    private static final long f22274m;

    /* JADX INFO: renamed from: n */
    private static final long f22275n;

    /* JADX INFO: renamed from: o */
    private static final long f22276o;

    /* JADX INFO: renamed from: p */
    private static final long f22277p;

    /* JADX INFO: renamed from: q */
    private static final long f22278q;

    /* JADX INFO: renamed from: r */
    private static final long f22279r;

    /* JADX INFO: renamed from: s */
    private static final long f22280s;

    /* JADX INFO: renamed from: t */
    private static final long f22281t;

    /* JADX INFO: renamed from: u */
    private static final long f22282u;

    /* JADX INFO: renamed from: v */
    private static final int f22283v;

    /* JADX INFO: renamed from: w */
    static final boolean f22284w;

    /* JADX INFO: renamed from: com.google.protobuf.c0$a */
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

    /* JADX INFO: renamed from: com.google.protobuf.c0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: c */
        public boolean mo24733c(Object obj, long j10) {
            return AbstractC5773c0.f22284w ? AbstractC5773c0.m24722q(obj, j10) : AbstractC5773c0.m24723r(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: d */
        public byte mo24734d(Object obj, long j10) {
            return AbstractC5773c0.f22284w ? AbstractC5773c0.m24725t(obj, j10) : AbstractC5773c0.m24726u(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: e */
        public double mo24735e(Object obj, long j10) {
            return Double.longBitsToDouble(m24745h(obj, j10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: f */
        public float mo24736f(Object obj, long j10) {
            return Float.intBitsToFloat(m24744g(obj, j10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: k */
        public void mo24737k(Object obj, long j10, boolean z10) {
            if (AbstractC5773c0.f22284w) {
                AbstractC5773c0.m24695G(obj, j10, z10);
            } else {
                AbstractC5773c0.m24696H(obj, j10, z10);
            }
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: l */
        public void mo24738l(Object obj, long j10, double d10) {
            m24749o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: m */
        public void mo24739m(Object obj, long j10, float f10) {
            m24748n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: r */
        public boolean mo24740r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.c0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: c */
        public boolean mo24733c(Object obj, long j10) {
            return AbstractC5773c0.f22284w ? AbstractC5773c0.m24722q(obj, j10) : AbstractC5773c0.m24723r(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: d */
        public byte mo24734d(Object obj, long j10) {
            return AbstractC5773c0.f22284w ? AbstractC5773c0.m24725t(obj, j10) : AbstractC5773c0.m24726u(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: e */
        public double mo24735e(Object obj, long j10) {
            return Double.longBitsToDouble(m24745h(obj, j10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: f */
        public float mo24736f(Object obj, long j10) {
            return Float.intBitsToFloat(m24744g(obj, j10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: k */
        public void mo24737k(Object obj, long j10, boolean z10) {
            if (AbstractC5773c0.f22284w) {
                AbstractC5773c0.m24695G(obj, j10, z10);
            } else {
                AbstractC5773c0.m24696H(obj, j10, z10);
            }
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: l */
        public void mo24738l(Object obj, long j10, double d10) {
            m24749o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: m */
        public void mo24739m(Object obj, long j10, float f10) {
            m24748n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: r */
        public boolean mo24740r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.c0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: c */
        public boolean mo24733c(Object obj, long j10) {
            return this.f22285a.getBoolean(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: d */
        public byte mo24734d(Object obj, long j10) {
            return this.f22285a.getByte(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: e */
        public double mo24735e(Object obj, long j10) {
            return this.f22285a.getDouble(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: f */
        public float mo24736f(Object obj, long j10) {
            return this.f22285a.getFloat(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: k */
        public void mo24737k(Object obj, long j10, boolean z10) {
            this.f22285a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: l */
        public void mo24738l(Object obj, long j10, double d10) {
            this.f22285a.putDouble(obj, j10, d10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: m */
        public void mo24739m(Object obj, long j10, float f10) {
            this.f22285a.putFloat(obj, j10, f10);
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: q */
        public boolean mo24741q() {
            if (!super.mo24741q()) {
                return false;
            }
            try {
                Class<?> cls = this.f22285a.getClass();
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
                AbstractC5773c0.m24693E(th);
                return false;
            }
        }

        @Override // com.google.protobuf.AbstractC5773c0.e
        /* JADX INFO: renamed from: r */
        public boolean mo24740r() {
            if (!super.mo24740r()) {
                return false;
            }
            try {
                Class<?> cls = this.f22285a.getClass();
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
                AbstractC5773c0.m24693E(th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.c0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class e {

        /* JADX INFO: renamed from: a */
        Unsafe f22285a;

        e(Unsafe unsafe) {
            this.f22285a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m24742a(Class cls) {
            return this.f22285a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m24743b(Class cls) {
            return this.f22285a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo24733c(Object obj, long j10);

        /* JADX INFO: renamed from: d */
        public abstract byte mo24734d(Object obj, long j10);

        /* JADX INFO: renamed from: e */
        public abstract double mo24735e(Object obj, long j10);

        /* JADX INFO: renamed from: f */
        public abstract float mo24736f(Object obj, long j10);

        /* JADX INFO: renamed from: g */
        public final int m24744g(Object obj, long j10) {
            return this.f22285a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final long m24745h(Object obj, long j10) {
            return this.f22285a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final Object m24746i(Object obj, long j10) {
            return this.f22285a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m24747j(Field field) {
            return this.f22285a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo24737k(Object obj, long j10, boolean z10);

        /* JADX INFO: renamed from: l */
        public abstract void mo24738l(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: m */
        public abstract void mo24739m(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: n */
        public final void m24748n(Object obj, long j10, int i10) {
            this.f22285a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: o */
        public final void m24749o(Object obj, long j10, long j11) {
            this.f22285a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: p */
        public final void m24750p(Object obj, long j10, Object obj2) {
            this.f22285a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: q */
        public boolean mo24741q() {
            Unsafe unsafe = this.f22285a;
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
                AbstractC5773c0.m24693E(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo24740r() {
            Unsafe unsafe = this.f22285a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC5773c0.m24717l() != null;
            } catch (Throwable th) {
                AbstractC5773c0.m24693E(th);
                return false;
            }
        }
    }

    static {
        long jM24715j = m24715j(byte[].class);
        f22269h = jM24715j;
        f22270i = m24715j(boolean[].class);
        f22271j = m24716k(boolean[].class);
        f22272k = m24715j(int[].class);
        f22273l = m24716k(int[].class);
        f22274m = m24715j(long[].class);
        f22275n = m24716k(long[].class);
        f22276o = m24715j(float[].class);
        f22277p = m24716k(float[].class);
        f22278q = m24715j(double[].class);
        f22279r = m24716k(double[].class);
        f22280s = m24715j(Object[].class);
        f22281t = m24716k(Object[].class);
        f22282u = m24720o(m24717l());
        f22283v = (int) (jM24715j & 7);
        f22284w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    static Object m24689A(Object obj, long j10) {
        return f22266e.m24746i(obj, j10);
    }

    /* JADX INFO: renamed from: B */
    static Unsafe m24690B() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    static boolean m24691C() {
        return f22268g;
    }

    /* JADX INFO: renamed from: D */
    static boolean m24692D() {
        return f22267f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static void m24693E(Throwable th) {
        Logger.getLogger(AbstractC5773c0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: F */
    static void m24694F(Object obj, long j10, boolean z10) {
        f22266e.mo24737k(obj, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static void m24695G(Object obj, long j10, boolean z10) {
        m24697I(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static void m24696H(Object obj, long j10, boolean z10) {
        m24698J(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: I */
    private static void m24697I(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM24729x = m24729x(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        m24701M(obj, j11, ((255 & b10) << i10) | (iM24729x & (~(JfifUtil.MARKER_FIRST_BYTE << i10))));
    }

    /* JADX INFO: renamed from: J */
    private static void m24698J(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m24701M(obj, j11, ((255 & b10) << i10) | (m24729x(obj, j11) & (~(JfifUtil.MARKER_FIRST_BYTE << i10))));
    }

    /* JADX INFO: renamed from: K */
    static void m24699K(Object obj, long j10, double d10) {
        f22266e.mo24738l(obj, j10, d10);
    }

    /* JADX INFO: renamed from: L */
    static void m24700L(Object obj, long j10, float f10) {
        f22266e.mo24739m(obj, j10, f10);
    }

    /* JADX INFO: renamed from: M */
    static void m24701M(Object obj, long j10, int i10) {
        f22266e.m24748n(obj, j10, i10);
    }

    /* JADX INFO: renamed from: N */
    static void m24702N(Object obj, long j10, long j11) {
        f22266e.m24749o(obj, j10, j11);
    }

    /* JADX INFO: renamed from: O */
    static void m24703O(Object obj, long j10, Object obj2) {
        f22266e.m24750p(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: P */
    private static boolean m24704P() {
        e eVar = f22266e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo24741q();
    }

    /* JADX INFO: renamed from: Q */
    private static boolean m24705Q() {
        e eVar = f22266e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo24740r();
    }

    /* JADX INFO: renamed from: i */
    static Object m24714i(Class cls) {
        try {
            return f22262a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m24715j(Class cls) {
        if (f22268g) {
            return f22266e.m24742a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private static int m24716k(Class cls) {
        if (f22268g) {
            return f22266e.m24743b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static Field m24717l() {
        Field fieldM24719n;
        if (AbstractC5774d.m24753c() && (fieldM24719n = m24719n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM24719n;
        }
        Field fieldM24719n2 = m24719n(Buffer.class, "address");
        if (fieldM24719n2 == null || fieldM24719n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM24719n2;
    }

    /* JADX INFO: renamed from: m */
    static boolean m24718m(Class cls) {
        if (!AbstractC5774d.m24753c()) {
            return false;
        }
        try {
            Class cls2 = f22263b;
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
    private static Field m24719n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private static long m24720o(Field field) {
        e eVar;
        if (field == null || (eVar = f22266e) == null) {
            return -1L;
        }
        return eVar.m24747j(field);
    }

    /* JADX INFO: renamed from: p */
    static boolean m24721p(Object obj, long j10) {
        return f22266e.mo24733c(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static boolean m24722q(Object obj, long j10) {
        return m24725t(obj, j10) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static boolean m24723r(Object obj, long j10) {
        return m24726u(obj, j10) != 0;
    }

    /* JADX INFO: renamed from: s */
    static byte m24724s(byte[] bArr, long j10) {
        return f22266e.mo24734d(bArr, f22269h + j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static byte m24725t(Object obj, long j10) {
        return (byte) ((m24729x(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static byte m24726u(Object obj, long j10) {
        return (byte) ((m24729x(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: v */
    static double m24727v(Object obj, long j10) {
        return f22266e.mo24735e(obj, j10);
    }

    /* JADX INFO: renamed from: w */
    static float m24728w(Object obj, long j10) {
        return f22266e.mo24736f(obj, j10);
    }

    /* JADX INFO: renamed from: x */
    static int m24729x(Object obj, long j10) {
        return f22266e.m24744g(obj, j10);
    }

    /* JADX INFO: renamed from: y */
    static long m24730y(Object obj, long j10) {
        return f22266e.m24745h(obj, j10);
    }

    /* JADX INFO: renamed from: z */
    private static e m24731z() {
        Unsafe unsafe = f22262a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC5774d.m24753c()) {
            return new d(unsafe);
        }
        if (f22264c) {
            return new c(unsafe);
        }
        if (f22265d) {
            return new b(unsafe);
        }
        return null;
    }
}
