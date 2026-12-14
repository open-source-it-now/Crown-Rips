package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.protobuf.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5788p extends AbstractC5768a {

    /* JADX INFO: renamed from: d */
    private static Map f22374d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private int f22375b = -1;

    /* JADX INFO: renamed from: c */
    protected C5767Z f22376c = C5767Z.m24651c();

    /* JADX INFO: renamed from: com.google.protobuf.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends AbstractC5768a.a {

        /* JADX INFO: renamed from: a */
        private final AbstractC5788p f22377a;

        /* JADX INFO: renamed from: b */
        protected AbstractC5788p f22378b;

        protected a(AbstractC5788p abstractC5788p) {
            this.f22377a = abstractC5788p;
            if (abstractC5788p.m24945u()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f22378b = m24950f();
        }

        /* JADX INFO: renamed from: f */
        private AbstractC5788p m24950f() {
            return this.f22377a.m24949z();
        }

        @Override // com.google.protobuf.InterfaceC5746D.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC5788p mo24494g() {
            if (!this.f22378b.m24945u()) {
                return this.f22378b;
            }
            this.f22378b.m24946v();
            return this.f22378b;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarMo24493b = mo24495a().mo24493b();
            aVarMo24493b.f22378b = mo24494g();
            return aVarMo24493b;
        }

        @Override // com.google.protobuf.InterfaceC5747E
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC5788p mo24495a() {
            return this.f22377a;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class b extends AbstractC5770b {

        /* JADX INFO: renamed from: b */
        private final AbstractC5788p f22379b;

        public b(AbstractC5788p abstractC5788p) {
            this.f22379b = abstractC5788p;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends AbstractC5780h {
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$d */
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

    /* JADX INFO: renamed from: A */
    protected static AbstractC5788p m24923A(AbstractC5788p abstractC5788p, InputStream inputStream) {
        return m24926e(m24924B(abstractC5788p, AbstractC5778f.m24826g(inputStream), C5782j.m24905b()));
    }

    /* JADX INFO: renamed from: B */
    static AbstractC5788p m24924B(AbstractC5788p abstractC5788p, AbstractC5778f abstractC5778f, C5782j c5782j) throws C5790r {
        AbstractC5788p abstractC5788pM24949z = abstractC5788p.m24949z();
        try {
            InterfaceC5760S interfaceC5760SM24567d = C5756N.m24564a().m24567d(abstractC5788pM24949z);
            interfaceC5760SM24567d.mo24556g(abstractC5788pM24949z, C5779g.m24890O(abstractC5778f), c5782j);
            interfaceC5760SM24567d.mo24552c(abstractC5788pM24949z);
            return abstractC5788pM24949z;
        } catch (C5765X e10) {
            throw e10.m24633a().m24976k(abstractC5788pM24949z);
        } catch (C5790r e11) {
            e = e11;
            if (e.m24974a()) {
                e = new C5790r(e);
            }
            throw e.m24976k(abstractC5788pM24949z);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C5790r) {
                throw ((C5790r) e12.getCause());
            }
            throw new C5790r(e12).m24976k(abstractC5788pM24949z);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C5790r) {
                throw ((C5790r) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: C */
    protected static void m24925C(Class cls, AbstractC5788p abstractC5788p) {
        abstractC5788p.m24947w();
        f22374d.put(cls, abstractC5788p);
    }

    /* JADX INFO: renamed from: e */
    private static AbstractC5788p m24926e(AbstractC5788p abstractC5788p) throws C5790r {
        if (abstractC5788p == null || abstractC5788p.m24944s()) {
            return abstractC5788p;
        }
        throw abstractC5788p.m24663c().m24633a().m24976k(abstractC5788p);
    }

    /* JADX INFO: renamed from: m */
    protected static AbstractC5789q.b m24927m() {
        return C5757O.m24569d();
    }

    /* JADX INFO: renamed from: n */
    static AbstractC5788p m24928n(Class cls) {
        AbstractC5788p abstractC5788p = (AbstractC5788p) f22374d.get(cls);
        if (abstractC5788p == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC5788p = (AbstractC5788p) f22374d.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC5788p != null) {
            return abstractC5788p;
        }
        AbstractC5788p abstractC5788pMo24495a = ((AbstractC5788p) AbstractC5773c0.m24714i(cls)).mo24495a();
        if (abstractC5788pMo24495a == null) {
            throw new IllegalStateException();
        }
        f22374d.put(cls, abstractC5788pMo24495a);
        return abstractC5788pMo24495a;
    }

    /* JADX INFO: renamed from: r */
    static Object m24929r(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: t */
    protected static final boolean m24930t(AbstractC5788p abstractC5788p, boolean z10) {
        byte bByteValue = ((Byte) abstractC5788p.m24938j(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo24553d = C5756N.m24564a().m24567d(abstractC5788p).mo24553d(abstractC5788p);
        if (z10) {
            abstractC5788p.m24939k(d.SET_MEMOIZED_IS_INITIALIZED, zMo24553d ? abstractC5788p : null);
        }
        return zMo24553d;
    }

    /* JADX INFO: renamed from: y */
    protected static Object m24931y(InterfaceC5746D interfaceC5746D, String str, Object[] objArr) {
        return new C5758P(interfaceC5746D, str, objArr);
    }

    /* JADX INFO: renamed from: D */
    void m24932D(int i10) {
        this.f22253a = i10;
    }

    /* JADX INFO: renamed from: E */
    void m24933E(int i10) {
        if (i10 >= 0) {
            this.f22375b = (i10 & Api.BaseClientBuilder.API_PRIORITY_OTHER) | (this.f22375b & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    /* JADX INFO: renamed from: d */
    Object m24934d() {
        return m24938j(d.BUILD_MESSAGE_INFO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C5756N.m24564a().m24567d(this).mo24554e(this, (AbstractC5788p) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    void m24935f() {
        this.f22253a = 0;
    }

    /* JADX INFO: renamed from: h */
    void m24936h() {
        m24933E(Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public int hashCode() {
        if (m24945u()) {
            return m24937i();
        }
        if (m24943q()) {
            m24932D(m24937i());
        }
        return m24942p();
    }

    /* JADX INFO: renamed from: i */
    int m24937i() {
        return C5756N.m24564a().m24567d(this).mo24555f(this);
    }

    /* JADX INFO: renamed from: j */
    protected Object m24938j(d dVar) {
        return mo24940l(dVar, null, null);
    }

    /* JADX INFO: renamed from: k */
    protected Object m24939k(d dVar, Object obj) {
        return mo24940l(dVar, obj, null);
    }

    /* JADX INFO: renamed from: l */
    protected abstract Object mo24940l(d dVar, Object obj, Object obj2);

    @Override // com.google.protobuf.InterfaceC5747E
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final AbstractC5788p mo24495a() {
        return (AbstractC5788p) m24938j(d.GET_DEFAULT_INSTANCE);
    }

    /* JADX INFO: renamed from: p */
    int m24942p() {
        return this.f22253a;
    }

    /* JADX INFO: renamed from: q */
    boolean m24943q() {
        return m24942p() == 0;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m24944s() {
        return m24930t(this, true);
    }

    public String toString() {
        return AbstractC5748F.m24501f(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    boolean m24945u() {
        return (this.f22375b & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: v */
    protected void m24946v() {
        C5756N.m24564a().m24567d(this).mo24552c(this);
        m24947w();
    }

    /* JADX INFO: renamed from: w */
    void m24947w() {
        this.f22375b &= Api.BaseClientBuilder.API_PRIORITY_OTHER;
    }

    @Override // com.google.protobuf.InterfaceC5746D
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final a mo24493b() {
        return (a) m24938j(d.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: z */
    AbstractC5788p m24949z() {
        return (AbstractC5788p) m24938j(d.NEW_MUTABLE_INSTANCE);
    }
}
