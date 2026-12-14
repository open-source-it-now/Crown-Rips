package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.AbstractC5732a;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p030C5.AbstractC0321j;
import p030C5.AbstractC0322k;
import p030C5.C0314c;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.C0802d;
import p078G5.EnumC0800b;

/* JADX INFO: renamed from: com.google.gson.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5671d {

    /* JADX INFO: renamed from: x */
    private static final C0617a f22004x = C0617a.m2534a(Object.class);

    /* JADX INFO: renamed from: a */
    private final ThreadLocal f22005a;

    /* JADX INFO: renamed from: b */
    private final Map f22006b;

    /* JADX INFO: renamed from: c */
    private final C0314c f22007c;

    /* JADX INFO: renamed from: d */
    private final JsonAdapterAnnotationTypeAdapterFactory f22008d;

    /* JADX INFO: renamed from: e */
    final List f22009e;

    /* JADX INFO: renamed from: f */
    final Excluder f22010f;

    /* JADX INFO: renamed from: g */
    final InterfaceC5670c f22011g;

    /* JADX INFO: renamed from: h */
    final Map f22012h;

    /* JADX INFO: renamed from: i */
    final boolean f22013i;

    /* JADX INFO: renamed from: j */
    final boolean f22014j;

    /* JADX INFO: renamed from: k */
    final boolean f22015k;

    /* JADX INFO: renamed from: l */
    final boolean f22016l;

    /* JADX INFO: renamed from: m */
    final boolean f22017m;

    /* JADX INFO: renamed from: n */
    final boolean f22018n;

    /* JADX INFO: renamed from: o */
    final boolean f22019o;

    /* JADX INFO: renamed from: p */
    final String f22020p;

    /* JADX INFO: renamed from: q */
    final int f22021q;

    /* JADX INFO: renamed from: r */
    final int f22022r;

    /* JADX INFO: renamed from: s */
    final EnumC5738o f22023s;

    /* JADX INFO: renamed from: t */
    final List f22024t;

    /* JADX INFO: renamed from: u */
    final List f22025u;

    /* JADX INFO: renamed from: v */
    final InterfaceC5740q f22026v;

    /* JADX INFO: renamed from: w */
    final InterfaceC5740q f22027w;

    /* JADX INFO: renamed from: com.google.gson.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5741r {
        a() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Double.valueOf(c0799a.nextDouble());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            if (number == null) {
                c0801c.mo3204x0();
            } else {
                C5671d.m24321d(number.doubleValue());
                c0801c.mo3192J1(number);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC5741r {
        b() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Float.valueOf((float) c0799a.nextDouble());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            if (number == null) {
                c0801c.mo3204x0();
            } else {
                C5671d.m24321d(number.floatValue());
                c0801c.mo3192J1(number);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC5741r {
        c() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Long.valueOf(c0799a.nextLong());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            if (number == null) {
                c0801c.mo3204x0();
            } else {
                c0801c.mo3193K1(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC5741r f22030a;

        d(AbstractC5741r abstractC5741r) {
            this.f22030a = abstractC5741r;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong mo24341b(C0799a c0799a) {
            return new AtomicLong(((Number) this.f22030a.mo24341b(c0799a)).longValue());
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AtomicLong atomicLong) {
            this.f22030a.mo24342d(c0801c, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC5741r f22031a;

        e(AbstractC5741r abstractC5741r) {
            this.f22031a = abstractC5741r;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray mo24341b(C0799a c0799a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c0799a.m3175z();
            while (c0799a.hasNext()) {
                arrayList.add(Long.valueOf(((Number) this.f22031a.mo24341b(c0799a)).longValue()));
            }
            c0799a.m3173w();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AtomicLongArray atomicLongArray) throws IOException {
            c0801c.mo3195h();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f22031a.mo24342d(c0801c, Long.valueOf(atomicLongArray.get(i10)));
            }
            c0801c.mo3200o();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private AbstractC5741r f22032a;

        f() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: b */
        public Object mo24341b(C0799a c0799a) {
            AbstractC5741r abstractC5741r = this.f22032a;
            if (abstractC5741r != null) {
                return abstractC5741r.mo24341b(c0799a);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: d */
        public void mo24342d(C0801c c0801c, Object obj) {
            AbstractC5741r abstractC5741r = this.f22032a;
            if (abstractC5741r == null) {
                throw new IllegalStateException();
            }
            abstractC5741r.mo24342d(c0801c, obj);
        }

        /* JADX INFO: renamed from: e */
        public void m24353e(AbstractC5741r abstractC5741r) {
            if (this.f22032a != null) {
                throw new AssertionError();
            }
            this.f22032a = abstractC5741r;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5671d() {
        Excluder excluder = Excluder.f22035i;
        EnumC5669b enumC5669b = EnumC5669b.f21997a;
        Map map = Collections.EMPTY_MAP;
        EnumC5738o enumC5738o = EnumC5738o.f22190a;
        List list = Collections.EMPTY_LIST;
        this(excluder, enumC5669b, map, false, false, false, true, false, false, false, enumC5738o, null, 2, 2, list, list, list, EnumC5739p.f22193a, EnumC5739p.f22194b);
    }

    /* JADX INFO: renamed from: a */
    private static void m24318a(Object obj, C0799a c0799a) {
        if (obj != null) {
            try {
                if (c0799a.m3174x0() == EnumC0800b.END_DOCUMENT) {
                } else {
                    throw new C5675h("JSON document was not fully consumed.");
                }
            } catch (C0802d e10) {
                throw new C5737n(e10);
            } catch (IOException e11) {
                throw new C5675h(e11);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC5741r m24319b(AbstractC5741r abstractC5741r) {
        return new d(abstractC5741r).m24483a();
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5741r m24320c(AbstractC5741r abstractC5741r) {
        return new e(abstractC5741r).m24483a();
    }

    /* JADX INFO: renamed from: d */
    static void m24321d(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: e */
    private AbstractC5741r m24322e(boolean z10) {
        return z10 ? TypeAdapters.f22142v : new a();
    }

    /* JADX INFO: renamed from: f */
    private AbstractC5741r m24323f(boolean z10) {
        return z10 ? TypeAdapters.f22141u : new b();
    }

    /* JADX INFO: renamed from: n */
    private static AbstractC5741r m24324n(EnumC5738o enumC5738o) {
        return enumC5738o == EnumC5738o.f22190a ? TypeAdapters.f22140t : new c();
    }

    /* JADX INFO: renamed from: g */
    public Object m24325g(C0799a c0799a, Type type) {
        boolean zM3166j = c0799a.m3166j();
        boolean z10 = true;
        c0799a.m3167m(true);
        try {
            try {
                try {
                    c0799a.m3174x0();
                    z10 = false;
                    Object objMo24341b = m24329k(C0617a.m2535b(type)).mo24341b(c0799a);
                    c0799a.m3167m(zM3166j);
                    return objMo24341b;
                } catch (EOFException e10) {
                    if (!z10) {
                        throw new C5737n(e10);
                    }
                    c0799a.m3167m(zM3166j);
                    return null;
                } catch (IllegalStateException e11) {
                    throw new C5737n(e11);
                }
            } catch (IOException e12) {
                throw new C5737n(e12);
            } catch (AssertionError e13) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e13.getMessage());
                assertionError.initCause(e13);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0799a.m3167m(zM3166j);
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public Object m24326h(Reader reader, Type type) {
        C0799a c0799aM24332o = m24332o(reader);
        Object objM24325g = m24325g(c0799aM24332o, type);
        m24318a(objM24325g, c0799aM24332o);
        return objM24325g;
    }

    /* JADX INFO: renamed from: i */
    public Object m24327i(String str, Class cls) {
        return AbstractC0321j.m1222b(cls).cast(m24328j(str, cls));
    }

    /* JADX INFO: renamed from: j */
    public Object m24328j(String str, Type type) {
        if (str == null) {
            return null;
        }
        return m24326h(new StringReader(str), type);
    }

    /* JADX INFO: renamed from: k */
    public AbstractC5741r m24329k(C0617a c0617a) {
        boolean z10;
        AbstractC5741r abstractC5741r = (AbstractC5741r) this.f22006b.get(c0617a == null ? f22004x : c0617a);
        if (abstractC5741r != null) {
            return abstractC5741r;
        }
        Map map = (Map) this.f22005a.get();
        if (map == null) {
            map = new HashMap();
            this.f22005a.set(map);
            z10 = true;
        } else {
            z10 = false;
        }
        f fVar = (f) map.get(c0617a);
        if (fVar != null) {
            return fVar;
        }
        try {
            f fVar2 = new f();
            map.put(c0617a, fVar2);
            Iterator it = this.f22009e.iterator();
            while (it.hasNext()) {
                AbstractC5741r abstractC5741rMo24370a = ((InterfaceC5742s) it.next()).mo24370a(this, c0617a);
                if (abstractC5741rMo24370a != null) {
                    fVar2.m24353e(abstractC5741rMo24370a);
                    this.f22006b.put(c0617a, abstractC5741rMo24370a);
                    map.remove(c0617a);
                    if (z10) {
                        this.f22005a.remove();
                    }
                    return abstractC5741rMo24370a;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.9) cannot handle " + c0617a);
        } catch (Throwable th) {
            map.remove(c0617a);
            if (z10) {
                this.f22005a.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public AbstractC5741r m24330l(Class cls) {
        return m24329k(C0617a.m2534a(cls));
    }

    /* JADX INFO: renamed from: m */
    public AbstractC5741r m24331m(InterfaceC5742s interfaceC5742s, C0617a c0617a) {
        if (!this.f22009e.contains(interfaceC5742s)) {
            interfaceC5742s = this.f22008d;
        }
        boolean z10 = false;
        for (InterfaceC5742s interfaceC5742s2 : this.f22009e) {
            if (z10) {
                AbstractC5741r abstractC5741rMo24370a = interfaceC5742s2.mo24370a(this, c0617a);
                if (abstractC5741rMo24370a != null) {
                    return abstractC5741rMo24370a;
                }
            } else if (interfaceC5742s2 == interfaceC5742s) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c0617a);
    }

    /* JADX INFO: renamed from: o */
    public C0799a m24332o(Reader reader) {
        C0799a c0799a = new C0799a(reader);
        c0799a.m3167m(this.f22018n);
        return c0799a;
    }

    /* JADX INFO: renamed from: p */
    public C0801c m24333p(Writer writer) throws IOException {
        if (this.f22015k) {
            writer.write(")]}'\n");
        }
        C0801c c0801c = new C0801c(writer);
        if (this.f22017m) {
            c0801c.m3199m1("  ");
        }
        c0801c.m3202q1(this.f22013i);
        return c0801c;
    }

    /* JADX INFO: renamed from: q */
    public String m24334q(AbstractC5674g abstractC5674g) {
        StringWriter stringWriter = new StringWriter();
        m24338u(abstractC5674g, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: r */
    public String m24335r(Object obj) {
        return obj == null ? m24334q(C5676i.f22034a) : m24336s(obj, obj.getClass());
    }

    /* JADX INFO: renamed from: s */
    public String m24336s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m24340w(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: t */
    public void m24337t(AbstractC5674g abstractC5674g, C0801c c0801c) {
        boolean zM3188B = c0801c.m3188B();
        c0801c.m3198m(true);
        boolean zM3187A = c0801c.m3187A();
        c0801c.m3197k1(this.f22016l);
        boolean zM3203v = c0801c.m3203v();
        c0801c.m3202q1(this.f22013i);
        try {
            try {
                AbstractC0322k.m1223a(abstractC5674g, c0801c);
                c0801c.m3198m(zM3188B);
                c0801c.m3197k1(zM3187A);
                c0801c.m3202q1(zM3203v);
            } catch (IOException e10) {
                throw new C5675h(e10);
            } catch (AssertionError e11) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e11.getMessage());
                assertionError.initCause(e11);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0801c.m3198m(zM3188B);
            c0801c.m3197k1(zM3187A);
            c0801c.m3202q1(zM3203v);
            throw th;
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f22013i + ",factories:" + this.f22009e + ",instanceCreators:" + this.f22007c + "}";
    }

    /* JADX INFO: renamed from: u */
    public void m24338u(AbstractC5674g abstractC5674g, Appendable appendable) {
        try {
            m24337t(abstractC5674g, m24333p(AbstractC0322k.m1224b(appendable)));
        } catch (IOException e10) {
            throw new C5675h(e10);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m24339v(Object obj, Type type, C0801c c0801c) {
        AbstractC5741r abstractC5741rM24329k = m24329k(C0617a.m2535b(type));
        boolean zM3188B = c0801c.m3188B();
        c0801c.m3198m(true);
        boolean zM3187A = c0801c.m3187A();
        c0801c.m3197k1(this.f22016l);
        boolean zM3203v = c0801c.m3203v();
        c0801c.m3202q1(this.f22013i);
        try {
            try {
                abstractC5741rM24329k.mo24342d(c0801c, obj);
                c0801c.m3198m(zM3188B);
                c0801c.m3197k1(zM3187A);
                c0801c.m3202q1(zM3203v);
            } catch (IOException e10) {
                throw new C5675h(e10);
            } catch (AssertionError e11) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e11.getMessage());
                assertionError.initCause(e11);
                throw assertionError;
            }
        } catch (Throwable th) {
            c0801c.m3198m(zM3188B);
            c0801c.m3197k1(zM3187A);
            c0801c.m3202q1(zM3203v);
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m24340w(Object obj, Type type, Appendable appendable) {
        try {
            m24339v(obj, type, m24333p(AbstractC0322k.m1224b(appendable)));
        } catch (IOException e10) {
            throw new C5675h(e10);
        }
    }

    C5671d(Excluder excluder, InterfaceC5670c interfaceC5670c, Map map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, EnumC5738o enumC5738o, String str, int i10, int i11, List list, List list2, List list3, InterfaceC5740q interfaceC5740q, InterfaceC5740q interfaceC5740q2) {
        this.f22005a = new ThreadLocal();
        this.f22006b = new ConcurrentHashMap();
        this.f22010f = excluder;
        this.f22011g = interfaceC5670c;
        this.f22012h = map;
        C0314c c0314c = new C0314c(map);
        this.f22007c = c0314c;
        this.f22013i = z10;
        this.f22014j = z11;
        this.f22015k = z12;
        this.f22016l = z13;
        this.f22017m = z14;
        this.f22018n = z15;
        this.f22019o = z16;
        this.f22023s = enumC5738o;
        this.f22020p = str;
        this.f22021q = i10;
        this.f22022r = i11;
        this.f22024t = list;
        this.f22025u = list2;
        this.f22026v = interfaceC5740q;
        this.f22027w = interfaceC5740q2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f22119V);
        arrayList.add(ObjectTypeAdapter.m24389e(interfaceC5740q));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f22099B);
        arrayList.add(TypeAdapters.f22133m);
        arrayList.add(TypeAdapters.f22127g);
        arrayList.add(TypeAdapters.f22129i);
        arrayList.add(TypeAdapters.f22131k);
        AbstractC5741r abstractC5741rM24324n = m24324n(enumC5738o);
        arrayList.add(TypeAdapters.m24401b(Long.TYPE, Long.class, abstractC5741rM24324n));
        arrayList.add(TypeAdapters.m24401b(Double.TYPE, Double.class, m24322e(z16)));
        arrayList.add(TypeAdapters.m24401b(Float.TYPE, Float.class, m24323f(z16)));
        arrayList.add(NumberTypeAdapter.m24385e(interfaceC5740q2));
        arrayList.add(TypeAdapters.f22135o);
        arrayList.add(TypeAdapters.f22137q);
        arrayList.add(TypeAdapters.m24400a(AtomicLong.class, m24319b(abstractC5741rM24324n)));
        arrayList.add(TypeAdapters.m24400a(AtomicLongArray.class, m24320c(abstractC5741rM24324n)));
        arrayList.add(TypeAdapters.f22139s);
        arrayList.add(TypeAdapters.f22144x);
        arrayList.add(TypeAdapters.f22101D);
        arrayList.add(TypeAdapters.f22103F);
        arrayList.add(TypeAdapters.m24400a(BigDecimal.class, TypeAdapters.f22146z));
        arrayList.add(TypeAdapters.m24400a(BigInteger.class, TypeAdapters.f22098A));
        arrayList.add(TypeAdapters.f22105H);
        arrayList.add(TypeAdapters.f22107J);
        arrayList.add(TypeAdapters.f22111N);
        arrayList.add(TypeAdapters.f22113P);
        arrayList.add(TypeAdapters.f22117T);
        arrayList.add(TypeAdapters.f22109L);
        arrayList.add(TypeAdapters.f22124d);
        arrayList.add(DateTypeAdapter.f22054b);
        arrayList.add(TypeAdapters.f22115R);
        if (AbstractC5732a.f22182a) {
            arrayList.add(AbstractC5732a.f22186e);
            arrayList.add(AbstractC5732a.f22185d);
            arrayList.add(AbstractC5732a.f22187f);
        }
        arrayList.add(ArrayTypeAdapter.f22048c);
        arrayList.add(TypeAdapters.f22122b);
        arrayList.add(new CollectionTypeAdapterFactory(c0314c));
        arrayList.add(new MapTypeAdapterFactory(c0314c, z11));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(c0314c);
        this.f22008d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.f22120W);
        arrayList.add(new ReflectiveTypeAdapterFactory(c0314c, interfaceC5670c, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.f22009e = Collections.unmodifiableList(arrayList);
    }
}
