package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.EnumC0362N0;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p386f9.C6508c;
import p386f9.C6523r;
import p386f9.C6525t;
import p386f9.EnumC6517l;
import p386f9.EnumC6530y;
import p462l8.C8206k;

/* JADX INFO: renamed from: y9.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9429O {

    /* JADX INFO: renamed from: a */
    public static final C9429O f35324a = new C9429O();

    /* JADX INFO: renamed from: y9.O$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35325a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f35326b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f35327c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f35328d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f35329e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int[] f35330f;

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int[] f35331g;

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int[] f35332h;

        static {
            int[] iArr = new int[EnumC6517l.values().length];
            try {
                iArr[EnumC6517l.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6517l.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6517l.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6517l.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f35325a = iArr;
            int[] iArr2 = new int[EnumC1364E.values().length];
            try {
                iArr2[EnumC1364E.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1364E.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1364E.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1364E.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f35326b = iArr2;
            int[] iArr3 = new int[EnumC6530y.values().length];
            try {
                iArr3[EnumC6530y.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC6530y.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC6530y.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC6530y.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC6530y.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC6530y.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f35327c = iArr3;
            int[] iArr4 = new int[C6508c.c.values().length];
            try {
                iArr4[C6508c.c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C6508c.c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[C6508c.c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[C6508c.c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[C6508c.c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[C6508c.c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[C6508c.c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f35328d = iArr4;
            int[] iArr5 = new int[EnumC1395f.values().length];
            try {
                iArr5[EnumC1395f.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[EnumC1395f.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[EnumC1395f.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[EnumC1395f.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[EnumC1395f.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[EnumC1395f.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            f35329e = iArr5;
            int[] iArr6 = new int[C6525t.c.values().length];
            try {
                iArr6[C6525t.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C6525t.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C6525t.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f35330f = iArr6;
            int[] iArr7 = new int[C6523r.b.c.values().length];
            try {
                iArr7[C6523r.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[C6523r.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[C6523r.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[C6523r.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f35331g = iArr7;
            int[] iArr8 = new int[EnumC0362N0.values().length];
            try {
                iArr8[EnumC0362N0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[EnumC0362N0.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[EnumC0362N0.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            f35332h = iArr8;
        }
    }

    private C9429O() {
    }

    /* JADX INFO: renamed from: a */
    public final EnumC1395f m40117a(C6508c.c cVar) {
        switch (cVar == null ? -1 : a.f35328d[cVar.ordinal()]) {
            case 1:
                return EnumC1395f.CLASS;
            case 2:
                return EnumC1395f.INTERFACE;
            case 3:
                return EnumC1395f.ENUM_CLASS;
            case 4:
                return EnumC1395f.ENUM_ENTRY;
            case 5:
                return EnumC1395f.ANNOTATION_CLASS;
            case 6:
            case 7:
                return EnumC1395f.OBJECT;
            default:
                return EnumC1395f.CLASS;
        }
    }

    /* JADX INFO: renamed from: b */
    public final EnumC1364E m40118b(EnumC6517l enumC6517l) {
        int i10 = enumC6517l == null ? -1 : a.f35325a[enumC6517l.ordinal()];
        if (i10 == 1) {
            return EnumC1364E.FINAL;
        }
        if (i10 == 2) {
            return EnumC1364E.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? EnumC1364E.FINAL : EnumC1364E.SEALED;
        }
        return EnumC1364E.ABSTRACT;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC0362N0 m40119c(C6523r.b.c projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        int i10 = a.f35331g[projection.ordinal()];
        if (i10 == 1) {
            return EnumC0362N0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return EnumC0362N0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return EnumC0362N0.INVARIANT;
        }
        if (i10 != 4) {
            throw new C8206k();
        }
        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
    }

    /* JADX INFO: renamed from: d */
    public final EnumC0362N0 m40120d(C6525t.c variance) {
        Intrinsics.checkNotNullParameter(variance, "variance");
        int i10 = a.f35330f[variance.ordinal()];
        if (i10 == 1) {
            return EnumC0362N0.IN_VARIANCE;
        }
        if (i10 == 2) {
            return EnumC0362N0.OUT_VARIANCE;
        }
        if (i10 == 3) {
            return EnumC0362N0.INVARIANT;
        }
        throw new C8206k();
    }
}
