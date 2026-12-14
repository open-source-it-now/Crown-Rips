package com.google.gson.internal.bind;

import com.google.gson.AbstractC5674g;
import com.google.gson.AbstractC5741r;
import com.google.gson.C5671d;
import com.google.gson.C5672e;
import com.google.gson.C5675h;
import com.google.gson.C5676i;
import com.google.gson.C5733j;
import com.google.gson.C5735l;
import com.google.gson.C5737n;
import com.google.gson.InterfaceC5742s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p018B5.InterfaceC0175c;
import p030C5.C0317f;
import p066F5.C0617a;
import p078G5.C0799a;
import p078G5.C0801c;
import p078G5.EnumC0800b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeAdapters {

    /* JADX INFO: renamed from: A */
    public static final AbstractC5741r f22098A;

    /* JADX INFO: renamed from: B */
    public static final InterfaceC5742s f22099B;

    /* JADX INFO: renamed from: C */
    public static final AbstractC5741r f22100C;

    /* JADX INFO: renamed from: D */
    public static final InterfaceC5742s f22101D;

    /* JADX INFO: renamed from: E */
    public static final AbstractC5741r f22102E;

    /* JADX INFO: renamed from: F */
    public static final InterfaceC5742s f22103F;

    /* JADX INFO: renamed from: G */
    public static final AbstractC5741r f22104G;

    /* JADX INFO: renamed from: H */
    public static final InterfaceC5742s f22105H;

    /* JADX INFO: renamed from: I */
    public static final AbstractC5741r f22106I;

    /* JADX INFO: renamed from: J */
    public static final InterfaceC5742s f22107J;

    /* JADX INFO: renamed from: K */
    public static final AbstractC5741r f22108K;

    /* JADX INFO: renamed from: L */
    public static final InterfaceC5742s f22109L;

    /* JADX INFO: renamed from: M */
    public static final AbstractC5741r f22110M;

    /* JADX INFO: renamed from: N */
    public static final InterfaceC5742s f22111N;

    /* JADX INFO: renamed from: O */
    public static final AbstractC5741r f22112O;

    /* JADX INFO: renamed from: P */
    public static final InterfaceC5742s f22113P;

    /* JADX INFO: renamed from: Q */
    public static final AbstractC5741r f22114Q;

    /* JADX INFO: renamed from: R */
    public static final InterfaceC5742s f22115R;

    /* JADX INFO: renamed from: S */
    public static final AbstractC5741r f22116S;

    /* JADX INFO: renamed from: T */
    public static final InterfaceC5742s f22117T;

    /* JADX INFO: renamed from: U */
    public static final AbstractC5741r f22118U;

    /* JADX INFO: renamed from: V */
    public static final InterfaceC5742s f22119V;

    /* JADX INFO: renamed from: W */
    public static final InterfaceC5742s f22120W;

    /* JADX INFO: renamed from: a */
    public static final AbstractC5741r f22121a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5742s f22122b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC5741r f22123c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5742s f22124d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC5741r f22125e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC5741r f22126f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC5742s f22127g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC5741r f22128h;

    /* JADX INFO: renamed from: i */
    public static final InterfaceC5742s f22129i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC5741r f22130j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC5742s f22131k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC5741r f22132l;

    /* JADX INFO: renamed from: m */
    public static final InterfaceC5742s f22133m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC5741r f22134n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC5742s f22135o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC5741r f22136p;

    /* JADX INFO: renamed from: q */
    public static final InterfaceC5742s f22137q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC5741r f22138r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC5742s f22139s;

    /* JADX INFO: renamed from: t */
    public static final AbstractC5741r f22140t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC5741r f22141u;

    /* JADX INFO: renamed from: v */
    public static final AbstractC5741r f22142v;

    /* JADX INFO: renamed from: w */
    public static final AbstractC5741r f22143w;

    /* JADX INFO: renamed from: x */
    public static final InterfaceC5742s f22144x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC5741r f22145y;

    /* JADX INFO: renamed from: z */
    public static final AbstractC5741r f22146z;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$29 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C569229 implements InterfaceC5742s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C0617a f22147a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC5741r f22148b;

        @Override // com.google.gson.InterfaceC5742s
        /* JADX INFO: renamed from: a */
        public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
            if (c0617a.equals(this.f22147a)) {
                return this.f22148b;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5697A extends AbstractC5741r {
        C5697A() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger mo24341b(C0799a c0799a) {
            try {
                return new AtomicInteger(c0799a.nextInt());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AtomicInteger atomicInteger) throws IOException {
            c0801c.mo3190H1(atomicInteger.get());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5698B extends AbstractC5741r {
        C5698B() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean mo24341b(C0799a c0799a) {
            return new AtomicBoolean(c0799a.m3172v());
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AtomicBoolean atomicBoolean) throws IOException {
            c0801c.mo3194L1(atomicBoolean.get());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C5699C extends AbstractC5741r {

        /* JADX INFO: renamed from: a */
        private final Map f22161a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final Map f22162b = new HashMap();

        /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$C$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements PrivilegedAction {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Field f22163a;

            a(Field field) {
                this.f22163a = field;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void run() {
                this.f22163a.setAccessible(true);
                return null;
            }
        }

        public C5699C(Class cls) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isEnumConstant()) {
                        AccessController.doPrivileged(new a(field));
                        Enum r10 = (Enum) field.get(null);
                        String strName = r10.name();
                        InterfaceC0175c interfaceC0175c = (InterfaceC0175c) field.getAnnotation(InterfaceC0175c.class);
                        if (interfaceC0175c != null) {
                            strName = interfaceC0175c.value();
                            for (String str : interfaceC0175c.alternate()) {
                                this.f22161a.put(str, r10);
                            }
                        }
                        this.f22161a.put(strName, r10);
                        this.f22162b.put(r10, strName);
                    }
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return (Enum) this.f22161a.get(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Enum r10) throws IOException {
            c0801c.mo3193K1(r10 == null ? null : (String) this.f22162b.get(r10));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5700a extends AbstractC5741r {
        C5700a() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray mo24341b(C0799a c0799a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c0799a.m3175z();
            while (c0799a.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(c0799a.nextInt()));
                } catch (NumberFormatException e10) {
                    throw new C5737n(e10);
                }
            }
            c0799a.m3173w();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AtomicIntegerArray atomicIntegerArray) throws IOException {
            c0801c.mo3195h();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                c0801c.mo3190H1(atomicIntegerArray.get(i10));
            }
            c0801c.mo3200o();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5701b extends AbstractC5741r {
        C5701b() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return Long.valueOf(c0799a.nextLong());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5702c extends AbstractC5741r {
        C5702c() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Float.valueOf((float) c0799a.nextDouble());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5703d extends AbstractC5741r {
        C5703d() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Double.valueOf(c0799a.nextDouble());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5704e extends AbstractC5741r {
        C5704e() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            String strM3163I = c0799a.m3163I();
            if (strM3163I.length() == 1) {
                return Character.valueOf(strM3163I.charAt(0));
            }
            throw new C5737n("Expecting character, got: " + strM3163I);
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Character ch) throws IOException {
            c0801c.mo3193K1(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5705f extends AbstractC5741r {
        C5705f() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo24341b(C0799a c0799a) throws IOException {
            EnumC0800b enumC0800bM3174x0 = c0799a.m3174x0();
            if (enumC0800bM3174x0 != EnumC0800b.NULL) {
                return enumC0800bM3174x0 == EnumC0800b.BOOLEAN ? Boolean.toString(c0799a.m3172v()) : c0799a.m3163I();
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, String str) throws IOException {
            c0801c.mo3193K1(str);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5706g extends AbstractC5741r {
        C5706g() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return new BigDecimal(c0799a.m3163I());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, BigDecimal bigDecimal) throws IOException {
            c0801c.mo3192J1(bigDecimal);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5707h extends AbstractC5741r {
        C5707h() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return new BigInteger(c0799a.m3163I());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, BigInteger bigInteger) throws IOException {
            c0801c.mo3192J1(bigInteger);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5708i extends AbstractC5741r {
        C5708i() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return new StringBuilder(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, StringBuilder sb2) throws IOException {
            c0801c.mo3193K1(sb2 == null ? null : sb2.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5709j extends AbstractC5741r {
        C5709j() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return new StringBuffer(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, StringBuffer stringBuffer) throws IOException {
            c0801c.mo3193K1(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5710k extends AbstractC5741r {
        C5710k() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class mo24341b(C0799a c0799a) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5711l extends AbstractC5741r {
        C5711l() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            String strM3163I = c0799a.m3163I();
            if ("null".equals(strM3163I)) {
                return null;
            }
            return new URL(strM3163I);
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, URL url) throws IOException {
            c0801c.mo3193K1(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5712m extends AbstractC5741r {
        C5712m() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                String strM3163I = c0799a.m3163I();
                if ("null".equals(strM3163I)) {
                    return null;
                }
                return new URI(strM3163I);
            } catch (URISyntaxException e10) {
                throw new C5675h(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, URI uri) throws IOException {
            c0801c.mo3193K1(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5713n extends AbstractC5741r {
        C5713n() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return InetAddress.getByName(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, InetAddress inetAddress) throws IOException {
            c0801c.mo3193K1(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5714o extends AbstractC5741r {
        C5714o() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return UUID.fromString(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, UUID uuid) throws IOException {
            c0801c.mo3193K1(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5715p extends AbstractC5741r {
        C5715p() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency mo24341b(C0799a c0799a) {
            return Currency.getInstance(c0799a.m3163I());
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Currency currency) throws IOException {
            c0801c.mo3193K1(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5716q extends AbstractC5741r {
        C5716q() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            c0799a.m3171u();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (c0799a.m3174x0() != EnumC0800b.END_OBJECT) {
                String strM3176z0 = c0799a.m3176z0();
                int iNextInt = c0799a.nextInt();
                if ("year".equals(strM3176z0)) {
                    i10 = iNextInt;
                } else if ("month".equals(strM3176z0)) {
                    i11 = iNextInt;
                } else if ("dayOfMonth".equals(strM3176z0)) {
                    i12 = iNextInt;
                } else if ("hourOfDay".equals(strM3176z0)) {
                    i13 = iNextInt;
                } else if ("minute".equals(strM3176z0)) {
                    i14 = iNextInt;
                } else if ("second".equals(strM3176z0)) {
                    i15 = iNextInt;
                }
            }
            c0799a.m3169q();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Calendar calendar) throws IOException {
            if (calendar == null) {
                c0801c.mo3204x0();
                return;
            }
            c0801c.mo3196i();
            c0801c.mo3189F("year");
            c0801c.mo3190H1(calendar.get(1));
            c0801c.mo3189F("month");
            c0801c.mo3190H1(calendar.get(2));
            c0801c.mo3189F("dayOfMonth");
            c0801c.mo3190H1(calendar.get(5));
            c0801c.mo3189F("hourOfDay");
            c0801c.mo3190H1(calendar.get(11));
            c0801c.mo3189F("minute");
            c0801c.mo3190H1(calendar.get(12));
            c0801c.mo3189F("second");
            c0801c.mo3190H1(calendar.get(13));
            c0801c.mo3201p();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5717r extends AbstractC5741r {
        C5717r() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c0799a.m3163I(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Locale locale) throws IOException {
            c0801c.mo3193K1(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5718s extends AbstractC5741r {
        C5718s() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC5674g mo24341b(C0799a c0799a) throws IOException {
            switch (C5720u.f22165a[c0799a.m3174x0().ordinal()]) {
                case 1:
                    return new C5735l(new C0317f(c0799a.m3163I()));
                case 2:
                    return new C5735l(Boolean.valueOf(c0799a.m3172v()));
                case 3:
                    return new C5735l(c0799a.m3163I());
                case 4:
                    c0799a.m3162B();
                    return C5676i.f22034a;
                case 5:
                    C5672e c5672e = new C5672e();
                    c0799a.m3175z();
                    while (c0799a.hasNext()) {
                        c5672e.m24354k(mo24341b(c0799a));
                    }
                    c0799a.m3173w();
                    return c5672e;
                case 6:
                    C5733j c5733j = new C5733j();
                    c0799a.m3171u();
                    while (c0799a.hasNext()) {
                        c5733j.m24471k(c0799a.m3176z0(), mo24341b(c0799a));
                    }
                    c0799a.m3169q();
                    return c5733j;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, AbstractC5674g abstractC5674g) throws IOException {
            if (abstractC5674g == null || abstractC5674g.m24359f()) {
                c0801c.mo3204x0();
                return;
            }
            if (abstractC5674g.m24361i()) {
                C5735l c5735lM24357d = abstractC5674g.m24357d();
                if (c5735lM24357d.m24478r()) {
                    c0801c.mo3192J1(c5735lM24357d.m24475l());
                    return;
                } else if (c5735lM24357d.m24477n()) {
                    c0801c.mo3194L1(c5735lM24357d.m24474k());
                    return;
                } else {
                    c0801c.mo3193K1(c5735lM24357d.m24476m());
                    return;
                }
            }
            if (abstractC5674g.m24358e()) {
                c0801c.mo3195h();
                Iterator it = abstractC5674g.m24355a().iterator();
                while (it.hasNext()) {
                    mo24342d(c0801c, (AbstractC5674g) it.next());
                }
                c0801c.mo3200o();
                return;
            }
            if (!abstractC5674g.m24360g()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC5674g.getClass());
            }
            c0801c.mo3196i();
            for (Map.Entry entry : abstractC5674g.m24356b().m24472l()) {
                c0801c.mo3189F((String) entry.getKey());
                mo24342d(c0801c, (AbstractC5674g) entry.getValue());
            }
            c0801c.mo3201p();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5719t extends AbstractC5741r {
        C5719t() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002e  */
        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet mo24341b(C0799a c0799a) throws IOException {
            BitSet bitSet = new BitSet();
            c0799a.m3175z();
            EnumC0800b enumC0800bM3174x0 = c0799a.m3174x0();
            int i10 = 0;
            while (enumC0800bM3174x0 != EnumC0800b.END_ARRAY) {
                int i11 = C5720u.f22165a[enumC0800bM3174x0.ordinal()];
                boolean zM3172v = true;
                if (i11 != 1) {
                    if (i11 == 2) {
                        zM3172v = c0799a.m3172v();
                    } else {
                        if (i11 != 3) {
                            throw new C5737n("Invalid bitset value type: " + enumC0800bM3174x0);
                        }
                        String strM3163I = c0799a.m3163I();
                        try {
                            if (Integer.parseInt(strM3163I) == 0) {
                                zM3172v = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new C5737n("Error: Expecting: bitset number value (1, 0), Found: " + strM3163I);
                        }
                    }
                } else if (c0799a.nextInt() == 0) {
                    zM3172v = false;
                }
                if (zM3172v) {
                    bitSet.set(i10);
                }
                i10++;
                enumC0800bM3174x0 = c0799a.m3174x0();
            }
            c0799a.m3173w();
            return bitSet;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, BitSet bitSet) throws IOException {
            c0801c.mo3195h();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                c0801c.mo3190H1(bitSet.get(i10) ? 1L : 0L);
            }
            c0801c.mo3200o();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C5720u {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22165a;

        static {
            int[] iArr = new int[EnumC0800b.values().length];
            f22165a = iArr;
            try {
                iArr[EnumC0800b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22165a[EnumC0800b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22165a[EnumC0800b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22165a[EnumC0800b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22165a[EnumC0800b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22165a[EnumC0800b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22165a[EnumC0800b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22165a[EnumC0800b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22165a[EnumC0800b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22165a[EnumC0800b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5721v extends AbstractC5741r {
        C5721v() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo24341b(C0799a c0799a) throws IOException {
            EnumC0800b enumC0800bM3174x0 = c0799a.m3174x0();
            if (enumC0800bM3174x0 != EnumC0800b.NULL) {
                return enumC0800bM3174x0 == EnumC0800b.STRING ? Boolean.valueOf(Boolean.parseBoolean(c0799a.m3163I())) : Boolean.valueOf(c0799a.m3172v());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Boolean bool) throws IOException {
            c0801c.mo3191I1(bool);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5722w extends AbstractC5741r {
        C5722w() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() != EnumC0800b.NULL) {
                return Boolean.valueOf(c0799a.m3163I());
            }
            c0799a.m3162B();
            return null;
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Boolean bool) throws IOException {
            c0801c.mo3193K1(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5723x extends AbstractC5741r {
        C5723x() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return Byte.valueOf((byte) c0799a.nextInt());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5724y extends AbstractC5741r {
        C5724y() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return Short.valueOf((short) c0799a.nextInt());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5725z extends AbstractC5741r {
        C5725z() {
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo24341b(C0799a c0799a) throws IOException {
            if (c0799a.m3174x0() == EnumC0800b.NULL) {
                c0799a.m3162B();
                return null;
            }
            try {
                return Integer.valueOf(c0799a.nextInt());
            } catch (NumberFormatException e10) {
                throw new C5737n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5741r
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo24342d(C0801c c0801c, Number number) throws IOException {
            c0801c.mo3192J1(number);
        }
    }

    static {
        AbstractC5741r abstractC5741rM24483a = new C5710k().m24483a();
        f22121a = abstractC5741rM24483a;
        f22122b = m24400a(Class.class, abstractC5741rM24483a);
        AbstractC5741r abstractC5741rM24483a2 = new C5719t().m24483a();
        f22123c = abstractC5741rM24483a2;
        f22124d = m24400a(BitSet.class, abstractC5741rM24483a2);
        C5721v c5721v = new C5721v();
        f22125e = c5721v;
        f22126f = new C5722w();
        f22127g = m24401b(Boolean.TYPE, Boolean.class, c5721v);
        C5723x c5723x = new C5723x();
        f22128h = c5723x;
        f22129i = m24401b(Byte.TYPE, Byte.class, c5723x);
        C5724y c5724y = new C5724y();
        f22130j = c5724y;
        f22131k = m24401b(Short.TYPE, Short.class, c5724y);
        C5725z c5725z = new C5725z();
        f22132l = c5725z;
        f22133m = m24401b(Integer.TYPE, Integer.class, c5725z);
        AbstractC5741r abstractC5741rM24483a3 = new C5697A().m24483a();
        f22134n = abstractC5741rM24483a3;
        f22135o = m24400a(AtomicInteger.class, abstractC5741rM24483a3);
        AbstractC5741r abstractC5741rM24483a4 = new C5698B().m24483a();
        f22136p = abstractC5741rM24483a4;
        f22137q = m24400a(AtomicBoolean.class, abstractC5741rM24483a4);
        AbstractC5741r abstractC5741rM24483a5 = new C5700a().m24483a();
        f22138r = abstractC5741rM24483a5;
        f22139s = m24400a(AtomicIntegerArray.class, abstractC5741rM24483a5);
        f22140t = new C5701b();
        f22141u = new C5702c();
        f22142v = new C5703d();
        C5704e c5704e = new C5704e();
        f22143w = c5704e;
        f22144x = m24401b(Character.TYPE, Character.class, c5704e);
        C5705f c5705f = new C5705f();
        f22145y = c5705f;
        f22146z = new C5706g();
        f22098A = new C5707h();
        f22099B = m24400a(String.class, c5705f);
        C5708i c5708i = new C5708i();
        f22100C = c5708i;
        f22101D = m24400a(StringBuilder.class, c5708i);
        C5709j c5709j = new C5709j();
        f22102E = c5709j;
        f22103F = m24400a(StringBuffer.class, c5709j);
        C5711l c5711l = new C5711l();
        f22104G = c5711l;
        f22105H = m24400a(URL.class, c5711l);
        C5712m c5712m = new C5712m();
        f22106I = c5712m;
        f22107J = m24400a(URI.class, c5712m);
        C5713n c5713n = new C5713n();
        f22108K = c5713n;
        f22109L = m24403d(InetAddress.class, c5713n);
        C5714o c5714o = new C5714o();
        f22110M = c5714o;
        f22111N = m24400a(UUID.class, c5714o);
        AbstractC5741r abstractC5741rM24483a6 = new C5715p().m24483a();
        f22112O = abstractC5741rM24483a6;
        f22113P = m24400a(Currency.class, abstractC5741rM24483a6);
        C5716q c5716q = new C5716q();
        f22114Q = c5716q;
        f22115R = m24402c(Calendar.class, GregorianCalendar.class, c5716q);
        C5717r c5717r = new C5717r();
        f22116S = c5717r;
        f22117T = m24400a(Locale.class, c5717r);
        C5718s c5718s = new C5718s();
        f22118U = c5718s;
        f22119V = m24403d(AbstractC5674g.class, c5718s);
        f22120W = new InterfaceC5742s() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                Class clsM2536c = c0617a.m2536c();
                if (!Enum.class.isAssignableFrom(clsM2536c) || clsM2536c == Enum.class) {
                    return null;
                }
                if (!clsM2536c.isEnum()) {
                    clsM2536c = clsM2536c.getSuperclass();
                }
                return new C5699C(clsM2536c);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5742s m24400a(final Class cls, final AbstractC5741r abstractC5741r) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                if (c0617a.m2536c() == cls) {
                    return abstractC5741r;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + abstractC5741r + "]";
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5742s m24401b(final Class cls, final Class cls2, final AbstractC5741r abstractC5741r) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                Class clsM2536c = c0617a.m2536c();
                if (clsM2536c == cls || clsM2536c == cls2) {
                    return abstractC5741r;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + abstractC5741r + "]";
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5742s m24402c(final Class cls, final Class cls2, final AbstractC5741r abstractC5741r) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                Class clsM2536c = c0617a.m2536c();
                if (clsM2536c == cls || clsM2536c == cls2) {
                    return abstractC5741r;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + abstractC5741r + "]";
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC5742s m24403d(final Class cls, final AbstractC5741r abstractC5741r) {
        return new InterfaceC5742s() { // from class: com.google.gson.internal.bind.TypeAdapters.33

            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$33$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            class a extends AbstractC5741r {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ Class f22159a;

                a(Class cls) {
                    this.f22159a = cls;
                }

                @Override // com.google.gson.AbstractC5741r
                /* JADX INFO: renamed from: b */
                public Object mo24341b(C0799a c0799a) {
                    Object objMo24341b = abstractC5741r.mo24341b(c0799a);
                    if (objMo24341b == null || this.f22159a.isInstance(objMo24341b)) {
                        return objMo24341b;
                    }
                    throw new C5737n("Expected a " + this.f22159a.getName() + " but was " + objMo24341b.getClass().getName());
                }

                @Override // com.google.gson.AbstractC5741r
                /* JADX INFO: renamed from: d */
                public void mo24342d(C0801c c0801c, Object obj) {
                    abstractC5741r.mo24342d(c0801c, obj);
                }
            }

            @Override // com.google.gson.InterfaceC5742s
            /* JADX INFO: renamed from: a */
            public AbstractC5741r mo24370a(C5671d c5671d, C0617a c0617a) {
                Class<?> clsM2536c = c0617a.m2536c();
                if (cls.isAssignableFrom(clsM2536c)) {
                    return new a(clsM2536c);
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + abstractC5741r + "]";
            }
        };
    }
}
