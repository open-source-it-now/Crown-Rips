package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1387b;
import p386f9.EnumC6516k;
import p386f9.EnumC6530y;

/* JADX INFO: renamed from: y9.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9430P {

    /* JADX INFO: renamed from: y9.P$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35333a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f35334b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f35335c;

        static {
            int[] iArr = new int[EnumC6516k.values().length];
            try {
                iArr[EnumC6516k.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6516k.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6516k.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6516k.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f35333a = iArr;
            int[] iArr2 = new int[InterfaceC1387b.a.values().length];
            try {
                iArr2[InterfaceC1387b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC1387b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC1387b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InterfaceC1387b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f35334b = iArr2;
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
            f35335c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC1425u m40121a(C9429O c9429o, EnumC6530y enumC6530y) {
        Intrinsics.checkNotNullParameter(c9429o, "<this>");
        switch (enumC6530y == null ? -1 : a.f35335c[enumC6530y.ordinal()]) {
            case 1:
                AbstractC1425u INTERNAL = AbstractC1423t.f4622d;
                Intrinsics.checkNotNullExpressionValue(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                AbstractC1425u PRIVATE = AbstractC1423t.f4619a;
                Intrinsics.checkNotNullExpressionValue(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                AbstractC1425u PRIVATE_TO_THIS = AbstractC1423t.f4620b;
                Intrinsics.checkNotNullExpressionValue(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                AbstractC1425u PROTECTED = AbstractC1423t.f4621c;
                Intrinsics.checkNotNullExpressionValue(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                AbstractC1425u PUBLIC = AbstractC1423t.f4623e;
                Intrinsics.checkNotNullExpressionValue(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                AbstractC1425u LOCAL = AbstractC1423t.f4624f;
                Intrinsics.checkNotNullExpressionValue(LOCAL, "LOCAL");
                return LOCAL;
            default:
                AbstractC1425u PRIVATE2 = AbstractC1423t.f4619a;
                Intrinsics.checkNotNullExpressionValue(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1387b.a m40122b(C9429O c9429o, EnumC6516k enumC6516k) {
        Intrinsics.checkNotNullParameter(c9429o, "<this>");
        int i10 = enumC6516k == null ? -1 : a.f35333a[enumC6516k.ordinal()];
        if (i10 == 1) {
            return InterfaceC1387b.a.DECLARATION;
        }
        if (i10 == 2) {
            return InterfaceC1387b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? InterfaceC1387b.a.DECLARATION : InterfaceC1387b.a.SYNTHESIZED;
        }
        return InterfaceC1387b.a.DELEGATION;
    }
}
