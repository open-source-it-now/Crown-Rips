package p410h9;

import p386f9.C6508c;
import p386f9.EnumC6516k;
import p386f9.EnumC6517l;
import p386f9.EnumC6530y;
import p474m9.AbstractC8297j;

/* JADX INFO: renamed from: h9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6767b {

    /* JADX INFO: renamed from: A */
    public static final b f26798A;

    /* JADX INFO: renamed from: B */
    public static final b f26799B;

    /* JADX INFO: renamed from: C */
    public static final b f26800C;

    /* JADX INFO: renamed from: D */
    public static final b f26801D;

    /* JADX INFO: renamed from: E */
    public static final b f26802E;

    /* JADX INFO: renamed from: F */
    public static final b f26803F;

    /* JADX INFO: renamed from: G */
    public static final b f26804G;

    /* JADX INFO: renamed from: H */
    public static final b f26805H;

    /* JADX INFO: renamed from: I */
    public static final b f26806I;

    /* JADX INFO: renamed from: J */
    public static final b f26807J;

    /* JADX INFO: renamed from: K */
    public static final b f26808K;

    /* JADX INFO: renamed from: L */
    public static final b f26809L;

    /* JADX INFO: renamed from: M */
    public static final b f26810M;

    /* JADX INFO: renamed from: N */
    public static final b f26811N;

    /* JADX INFO: renamed from: O */
    public static final b f26812O;

    /* JADX INFO: renamed from: P */
    public static final b f26813P;

    /* JADX INFO: renamed from: a */
    public static final b f26814a;

    /* JADX INFO: renamed from: b */
    public static final b f26815b;

    /* JADX INFO: renamed from: c */
    public static final b f26816c;

    /* JADX INFO: renamed from: d */
    public static final d f26817d;

    /* JADX INFO: renamed from: e */
    public static final d f26818e;

    /* JADX INFO: renamed from: f */
    public static final d f26819f;

    /* JADX INFO: renamed from: g */
    public static final b f26820g;

    /* JADX INFO: renamed from: h */
    public static final b f26821h;

    /* JADX INFO: renamed from: i */
    public static final b f26822i;

    /* JADX INFO: renamed from: j */
    public static final b f26823j;

    /* JADX INFO: renamed from: k */
    public static final b f26824k;

    /* JADX INFO: renamed from: l */
    public static final b f26825l;

    /* JADX INFO: renamed from: m */
    public static final b f26826m;

    /* JADX INFO: renamed from: n */
    public static final b f26827n;

    /* JADX INFO: renamed from: o */
    public static final b f26828o;

    /* JADX INFO: renamed from: p */
    public static final d f26829p;

    /* JADX INFO: renamed from: q */
    public static final b f26830q;

    /* JADX INFO: renamed from: r */
    public static final b f26831r;

    /* JADX INFO: renamed from: s */
    public static final b f26832s;

    /* JADX INFO: renamed from: t */
    public static final b f26833t;

    /* JADX INFO: renamed from: u */
    public static final b f26834u;

    /* JADX INFO: renamed from: v */
    public static final b f26835v;

    /* JADX INFO: renamed from: w */
    public static final b f26836w;

    /* JADX INFO: renamed from: x */
    public static final b f26837x;

    /* JADX INFO: renamed from: y */
    public static final b f26838y;

    /* JADX INFO: renamed from: z */
    public static final b f26839z;

    /* JADX INFO: renamed from: h9.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends d {
        public b(int i10) {
            super(i10, 1);
        }

        @Override // p410h9.AbstractC6767b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean mo29626d(int i10) {
            return Boolean.valueOf(((1 << this.f26841a) & i10) != 0);
        }

        @Override // p410h9.AbstractC6767b.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int mo29627e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f26841a;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: h9.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends d {

        /* JADX INFO: renamed from: c */
        private final AbstractC8297j.a[] f26840c;

        public c(int i10, AbstractC8297j.a[] aVarArr) {
            super(i10, m29631g(aVarArr));
            this.f26840c = aVarArr;
        }

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m29630f(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* JADX INFO: renamed from: g */
        private static int m29631g(Object[] objArr) {
            if (objArr == null) {
                m29630f(0);
            }
            int length = objArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i10 = 31; i10 >= 0; i10--) {
                if (((1 << i10) & length) != 0) {
                    return i10 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + objArr.getClass());
        }

        @Override // p410h9.AbstractC6767b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC8297j.a mo29626d(int i10) {
            int i11 = (1 << this.f26842b) - 1;
            int i12 = this.f26841a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (AbstractC8297j.a aVar : this.f26840c) {
                if (aVar.getNumber() == i13) {
                    return aVar;
                }
            }
            return null;
        }

        @Override // p410h9.AbstractC6767b.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo29627e(AbstractC8297j.a aVar) {
            return aVar.getNumber() << this.f26841a;
        }
    }

    /* JADX INFO: renamed from: h9.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class d {

        /* JADX INFO: renamed from: a */
        public final int f26841a;

        /* JADX INFO: renamed from: b */
        public final int f26842b;

        /* JADX INFO: renamed from: a */
        public static d m29634a(d dVar, AbstractC8297j.a[] aVarArr) {
            return new c(dVar.f26841a + dVar.f26842b, aVarArr);
        }

        /* JADX INFO: renamed from: b */
        public static b m29635b(d dVar) {
            return new b(dVar.f26841a + dVar.f26842b);
        }

        /* JADX INFO: renamed from: c */
        public static b m29636c() {
            return new b(0);
        }

        /* JADX INFO: renamed from: d */
        public abstract Object mo29626d(int i10);

        /* JADX INFO: renamed from: e */
        public abstract int mo29627e(Object obj);

        private d(int i10, int i11) {
            this.f26841a = i10;
            this.f26842b = i11;
        }
    }

    static {
        b bVarM29636c = d.m29636c();
        f26814a = bVarM29636c;
        f26815b = d.m29635b(bVarM29636c);
        b bVarM29636c2 = d.m29636c();
        f26816c = bVarM29636c2;
        d dVarM29634a = d.m29634a(bVarM29636c2, EnumC6530y.values());
        f26817d = dVarM29634a;
        d dVarM29634a2 = d.m29634a(dVarM29634a, EnumC6517l.values());
        f26818e = dVarM29634a2;
        d dVarM29634a3 = d.m29634a(dVarM29634a2, C6508c.c.values());
        f26819f = dVarM29634a3;
        b bVarM29635b = d.m29635b(dVarM29634a3);
        f26820g = bVarM29635b;
        b bVarM29635b2 = d.m29635b(bVarM29635b);
        f26821h = bVarM29635b2;
        b bVarM29635b3 = d.m29635b(bVarM29635b2);
        f26822i = bVarM29635b3;
        b bVarM29635b4 = d.m29635b(bVarM29635b3);
        f26823j = bVarM29635b4;
        b bVarM29635b5 = d.m29635b(bVarM29635b4);
        f26824k = bVarM29635b5;
        b bVarM29635b6 = d.m29635b(bVarM29635b5);
        f26825l = bVarM29635b6;
        f26826m = d.m29635b(bVarM29635b6);
        b bVarM29635b7 = d.m29635b(dVarM29634a);
        f26827n = bVarM29635b7;
        f26828o = d.m29635b(bVarM29635b7);
        d dVarM29634a4 = d.m29634a(dVarM29634a2, EnumC6516k.values());
        f26829p = dVarM29634a4;
        b bVarM29635b8 = d.m29635b(dVarM29634a4);
        f26830q = bVarM29635b8;
        b bVarM29635b9 = d.m29635b(bVarM29635b8);
        f26831r = bVarM29635b9;
        b bVarM29635b10 = d.m29635b(bVarM29635b9);
        f26832s = bVarM29635b10;
        b bVarM29635b11 = d.m29635b(bVarM29635b10);
        f26833t = bVarM29635b11;
        b bVarM29635b12 = d.m29635b(bVarM29635b11);
        f26834u = bVarM29635b12;
        b bVarM29635b13 = d.m29635b(bVarM29635b12);
        f26835v = bVarM29635b13;
        b bVarM29635b14 = d.m29635b(bVarM29635b13);
        f26836w = bVarM29635b14;
        f26837x = d.m29635b(bVarM29635b14);
        b bVarM29635b15 = d.m29635b(dVarM29634a4);
        f26838y = bVarM29635b15;
        b bVarM29635b16 = d.m29635b(bVarM29635b15);
        f26839z = bVarM29635b16;
        b bVarM29635b17 = d.m29635b(bVarM29635b16);
        f26798A = bVarM29635b17;
        b bVarM29635b18 = d.m29635b(bVarM29635b17);
        f26799B = bVarM29635b18;
        b bVarM29635b19 = d.m29635b(bVarM29635b18);
        f26800C = bVarM29635b19;
        b bVarM29635b20 = d.m29635b(bVarM29635b19);
        f26801D = bVarM29635b20;
        b bVarM29635b21 = d.m29635b(bVarM29635b20);
        f26802E = bVarM29635b21;
        b bVarM29635b22 = d.m29635b(bVarM29635b21);
        f26803F = bVarM29635b22;
        f26804G = d.m29635b(bVarM29635b22);
        b bVarM29635b23 = d.m29635b(bVarM29636c2);
        f26805H = bVarM29635b23;
        b bVarM29635b24 = d.m29635b(bVarM29635b23);
        f26806I = bVarM29635b24;
        f26807J = d.m29635b(bVarM29635b24);
        b bVarM29635b25 = d.m29635b(dVarM29634a2);
        f26808K = bVarM29635b25;
        b bVarM29635b26 = d.m29635b(bVarM29635b25);
        f26809L = bVarM29635b26;
        f26810M = d.m29635b(bVarM29635b26);
        b bVarM29636c3 = d.m29636c();
        f26811N = bVarM29636c3;
        f26812O = d.m29635b(bVarM29636c3);
        f26813P = d.m29636c();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m29624a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static int m29625b(boolean z10, EnumC6530y enumC6530y, EnumC6517l enumC6517l, boolean z11, boolean z12, boolean z13) {
        if (enumC6530y == null) {
            m29624a(10);
        }
        if (enumC6517l == null) {
            m29624a(11);
        }
        return f26816c.mo29627e(Boolean.valueOf(z10)) | f26818e.mo29627e(enumC6517l) | f26817d.mo29627e(enumC6530y) | f26808K.mo29627e(Boolean.valueOf(z11)) | f26809L.mo29627e(Boolean.valueOf(z12)) | f26810M.mo29627e(Boolean.valueOf(z13));
    }
}
