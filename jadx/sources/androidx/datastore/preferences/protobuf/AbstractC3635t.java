package androidx.datastore.preferences.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3635t extends AbstractC3604a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC3635t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C3617g0 unknownFields = C3617g0.m15193c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends AbstractC3604a.a {

        /* JADX INFO: renamed from: a */
        private final AbstractC3635t f14361a;

        /* JADX INFO: renamed from: b */
        protected AbstractC3635t f14362b;

        protected a(AbstractC3635t abstractC3635t) {
            this.f14361a = abstractC3635t;
            if (abstractC3635t.m15554C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f14362b = m15573q();
        }

        /* JADX INFO: renamed from: p */
        private static void m15572p(Object obj, Object obj2) {
            C3598U.m14928a().m14931d(obj).mo14910a(obj, obj2);
        }

        /* JADX INFO: renamed from: q */
        private AbstractC3635t m15573q() {
            return this.f14361a.m15558I();
        }

        /* JADX INFO: renamed from: j */
        public final AbstractC3635t m15574j() {
            AbstractC3635t abstractC3635tMo14843g = mo14843g();
            if (abstractC3635tMo14843g.m15553A()) {
                return abstractC3635tMo14843g;
            }
            throw AbstractC3604a.a.m14986h(abstractC3635tMo14843g);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3588J.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC3635t mo14843g() {
            if (!this.f14362b.m15554C()) {
                return this.f14362b;
            }
            this.f14362b.m15555D();
            return this.f14362b;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarMo14840b = mo14844a().mo14840b();
            aVarMo14840b.f14362b = mo14843g();
            return aVarMo14840b;
        }

        /* JADX INFO: renamed from: m */
        protected final void m15577m() {
            if (this.f14362b.m15554C()) {
                return;
            }
            m15578n();
        }

        /* JADX INFO: renamed from: n */
        protected void m15578n() {
            AbstractC3635t abstractC3635tM15573q = m15573q();
            m15572p(abstractC3635tM15573q, this.f14362b);
            this.f14362b = abstractC3635tM15573q;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3589K
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public AbstractC3635t mo14844a() {
            return this.f14361a;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class b extends AbstractC3606b {

        /* JADX INFO: renamed from: b */
        private final AbstractC3635t f14363b;

        public b(AbstractC3635t abstractC3635t) {
            this.f14363b = abstractC3635t;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends AbstractC3624k {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: renamed from: B */
    protected static final boolean m15542B(AbstractC3635t abstractC3635t, boolean z10) {
        byte bByteValue = ((Byte) abstractC3635t.m15566q(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo14913d = C3598U.m14928a().m14931d(abstractC3635t).mo14913d(abstractC3635t);
        if (z10) {
            abstractC3635t.m15567r(d.SET_MEMOIZED_IS_INITIALIZED, zMo14913d ? abstractC3635t : null);
        }
        return zMo14913d;
    }

    /* JADX INFO: renamed from: F */
    protected static AbstractC3636u.b m15543F(AbstractC3636u.b bVar) {
        int size = bVar.size();
        return bVar.mo14937j(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: H */
    protected static Object m15544H(InterfaceC3588J interfaceC3588J, String str, Object[] objArr) {
        return new C3600W(interfaceC3588J, str, objArr);
    }

    /* JADX INFO: renamed from: J */
    protected static AbstractC3635t m15545J(AbstractC3635t abstractC3635t, InputStream inputStream) {
        return m15548k(m15546K(abstractC3635t, AbstractC3616g.m15128g(inputStream), C3628m.m15500b()));
    }

    /* JADX INFO: renamed from: K */
    static AbstractC3635t m15546K(AbstractC3635t abstractC3635t, AbstractC3616g abstractC3616g, C3628m c3628m) throws C3637v {
        AbstractC3635t abstractC3635tM15558I = abstractC3635t.m15558I();
        try {
            InterfaceC3602Y interfaceC3602YM14931d = C3598U.m14928a().m14931d(abstractC3635tM15558I);
            interfaceC3602YM14931d.mo14916g(abstractC3635tM15558I, C3618h.m15210O(abstractC3616g), c3628m);
            interfaceC3602YM14931d.mo14912c(abstractC3635tM15558I);
            return abstractC3635tM15558I;
        } catch (C3613e0 e10) {
            throw e10.m15080a().m15600k(abstractC3635tM15558I);
        } catch (C3637v e11) {
            e = e11;
            if (e.m15598a()) {
                e = new C3637v(e);
            }
            throw e.m15600k(abstractC3635tM15558I);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C3637v) {
                throw ((C3637v) e12.getCause());
            }
            throw new C3637v(e12).m15600k(abstractC3635tM15558I);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C3637v) {
                throw ((C3637v) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: L */
    protected static void m15547L(Class cls, AbstractC3635t abstractC3635t) {
        abstractC3635t.m15556E();
        defaultInstanceMap.put(cls, abstractC3635t);
    }

    /* JADX INFO: renamed from: k */
    private static AbstractC3635t m15548k(AbstractC3635t abstractC3635t) throws C3637v {
        if (abstractC3635t == null || abstractC3635t.m15553A()) {
            return abstractC3635t;
        }
        throw abstractC3635t.m14982h().m15080a().m15600k(abstractC3635t);
    }

    /* JADX INFO: renamed from: o */
    private int m15549o(InterfaceC3602Y interfaceC3602Y) {
        return interfaceC3602Y == null ? C3598U.m14928a().m14931d(this).mo14918i(this) : interfaceC3602Y.mo14918i(this);
    }

    /* JADX INFO: renamed from: t */
    protected static AbstractC3636u.b m15550t() {
        return C3599V.m14933d();
    }

    /* JADX INFO: renamed from: u */
    static AbstractC3635t m15551u(Class cls) {
        AbstractC3635t abstractC3635t = defaultInstanceMap.get(cls);
        if (abstractC3635t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC3635t = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC3635t != null) {
            return abstractC3635t;
        }
        AbstractC3635t abstractC3635tMo14844a = ((AbstractC3635t) AbstractC3621i0.m15369i(cls)).mo14844a();
        if (abstractC3635tMo14844a == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC3635tMo14844a);
        return abstractC3635tMo14844a;
    }

    /* JADX INFO: renamed from: z */
    static Object m15552z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m15553A() {
        return m15542B(this, true);
    }

    /* JADX INFO: renamed from: C */
    boolean m15554C() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: D */
    protected void m15555D() {
        C3598U.m14928a().m14931d(this).mo14912c(this);
        m15556E();
    }

    /* JADX INFO: renamed from: E */
    void m15556E() {
        this.memoizedSerializedSize &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3588J
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final a mo14840b() {
        return (a) m15566q(d.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: I */
    AbstractC3635t m15558I() {
        return (AbstractC3635t) m15566q(d.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: M */
    void m15559M(int i10) {
        this.memoizedHashCode = i10;
    }

    /* JADX INFO: renamed from: N */
    void m15560N(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Api.BaseClientBuilder.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3588J
    /* JADX INFO: renamed from: c */
    public int mo14841c() {
        return mo14981f(null);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3588J
    /* JADX INFO: renamed from: d */
    public void mo14842d(AbstractC3620i abstractC3620i) {
        C3598U.m14928a().m14931d(this).mo14917h(this, C3622j.m15406P(abstractC3620i));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C3598U.m14928a().m14931d(this).mo14914e(this, (AbstractC3635t) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3604a
    /* JADX INFO: renamed from: f */
    int mo14981f(InterfaceC3602Y interfaceC3602Y) {
        if (!m15554C()) {
            if (m15570x() != Integer.MAX_VALUE) {
                return m15570x();
            }
            int iM15549o = m15549o(interfaceC3602Y);
            m15560N(iM15549o);
            return iM15549o;
        }
        int iM15549o2 = m15549o(interfaceC3602Y);
        if (iM15549o2 >= 0) {
            return iM15549o2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM15549o2);
    }

    public int hashCode() {
        if (m15554C()) {
            return m15564n();
        }
        if (m15571y()) {
            m15559M(m15564n());
        }
        return m15569w();
    }

    /* JADX INFO: renamed from: j */
    Object m15561j() {
        return m15566q(d.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: l */
    void m15562l() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: m */
    void m15563m() {
        m15560N(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: n */
    int m15564n() {
        return C3598U.m14928a().m14931d(this).mo14915f(this);
    }

    /* JADX INFO: renamed from: p */
    protected final a m15565p() {
        return (a) m15566q(d.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: q */
    protected Object m15566q(d dVar) {
        return mo10846s(dVar, null, null);
    }

    /* JADX INFO: renamed from: r */
    protected Object m15567r(d dVar, Object obj) {
        return mo10846s(dVar, obj, null);
    }

    /* JADX INFO: renamed from: s */
    protected abstract Object mo10846s(d dVar, Object obj, Object obj2);

    public String toString() {
        return AbstractC3590L.m14850f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3589K
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final AbstractC3635t mo14844a() {
        return (AbstractC3635t) m15566q(d.GET_DEFAULT_INSTANCE);
    }

    /* JADX INFO: renamed from: w */
    int m15569w() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: x */
    int m15570x() {
        return this.memoizedSerializedSize & Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    /* JADX INFO: renamed from: y */
    boolean m15571y() {
        return m15569w() == 0;
    }
}
