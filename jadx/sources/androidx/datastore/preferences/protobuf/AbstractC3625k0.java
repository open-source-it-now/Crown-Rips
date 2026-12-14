package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3625k0 {

    /* JADX INFO: renamed from: a */
    static final int f14240a = m15494c(1, 3);

    /* JADX INFO: renamed from: b */
    static final int f14241b = m15494c(1, 4);

    /* JADX INFO: renamed from: c */
    static final int f14242c = m15494c(2, 0);

    /* JADX INFO: renamed from: d */
    static final int f14243d = m15494c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: A */
        private static final /* synthetic */ b[] f14244A;

        /* JADX INFO: renamed from: c */
        public static final b f14245c;

        /* JADX INFO: renamed from: d */
        public static final b f14246d;

        /* JADX INFO: renamed from: e */
        public static final b f14247e;

        /* JADX INFO: renamed from: f */
        public static final b f14248f;

        /* JADX INFO: renamed from: i */
        public static final b f14249i;

        /* JADX INFO: renamed from: n */
        public static final b f14250n;

        /* JADX INFO: renamed from: o */
        public static final b f14251o;

        /* JADX INFO: renamed from: p */
        public static final b f14252p;

        /* JADX INFO: renamed from: q */
        public static final b f14253q;

        /* JADX INFO: renamed from: r */
        public static final b f14254r;

        /* JADX INFO: renamed from: s */
        public static final b f14255s;

        /* JADX INFO: renamed from: t */
        public static final b f14256t;

        /* JADX INFO: renamed from: u */
        public static final b f14257u;

        /* JADX INFO: renamed from: v */
        public static final b f14258v;

        /* JADX INFO: renamed from: w */
        public static final b f14259w;

        /* JADX INFO: renamed from: x */
        public static final b f14260x;

        /* JADX INFO: renamed from: y */
        public static final b f14261y;

        /* JADX INFO: renamed from: z */
        public static final b f14262z;

        /* JADX INFO: renamed from: a */
        private final c f14263a;

        /* JADX INFO: renamed from: b */
        private final int f14264b;

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum a extends b {
            a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum C9553b extends b {
            C9553b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum c extends b {
            c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        final enum d extends b {
            d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f14245c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f14246d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f14247e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f14248f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f14249i = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f14250n = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f14251o = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f14252p = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f14253q = aVar;
            c cVar3 = c.MESSAGE;
            C9553b c9553b = new C9553b("GROUP", 9, cVar3, 3);
            f14254r = c9553b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f14255s = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f14256t = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f14257u = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f14258v = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f14259w = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f14260x = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f14261y = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f14262z = bVar14;
            f14244A = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c9553b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f14244A.clone();
        }

        /* JADX INFO: renamed from: a */
        public c m15495a() {
            return this.f14263a;
        }

        /* JADX INFO: renamed from: b */
        public int m15496b() {
            return this.f14264b;
        }

        private b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f14263a = cVar;
            this.f14264b = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC3614f.f14159b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a */
        private final Object f14275a;

        c(Object obj) {
            this.f14275a = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m15492a(int i10) {
        return i10 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public static int m15493b(int i10) {
        return i10 & 7;
    }

    /* JADX INFO: renamed from: c */
    static int m15494c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
