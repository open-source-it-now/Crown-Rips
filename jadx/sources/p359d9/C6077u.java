package p359d9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p105I8.EnumC0992l;
import p462l8.C8206k;
import p561t9.C9061d;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: d9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6077u implements InterfaceC6076t {

    /* JADX INFO: renamed from: a */
    public static final C6077u f23017a = new C6077u();

    /* JADX INFO: renamed from: d9.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23018a;

        static {
            int[] iArr = new int[EnumC0992l.values().length];
            try {
                iArr[EnumC0992l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0992l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0992l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0992l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0992l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0992l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC0992l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC0992l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f23018a = iArr;
        }
    }

    private C6077u() {
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s mo25792d(AbstractC6075s possiblyPrimitiveType) {
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (possiblyPrimitiveType instanceof AbstractC6075s.d) {
            AbstractC6075s.d dVar = (AbstractC6075s.d) possiblyPrimitiveType;
            if (dVar.m25788i() != null) {
                String strM38820f = C9061d.m38816c(dVar.m25788i().m38828h()).m38820f();
                Intrinsics.checkNotNullExpressionValue(strM38820f, "getInternalName(...)");
                return mo25791c(strM38820f);
            }
        }
        return possiblyPrimitiveType;
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s mo25790b(String representation) {
        EnumC9062e enumC9062e;
        Intrinsics.checkNotNullParameter(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        EnumC9062e[] enumC9062eArrValues = EnumC9062e.values();
        int length = enumC9062eArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                enumC9062e = null;
                break;
            }
            enumC9062e = enumC9062eArrValues[i10];
            if (enumC9062e.m38825d().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (enumC9062e != null) {
            return new AbstractC6075s.d(enumC9062e);
        }
        if (cCharAt == 'V') {
            return new AbstractC6075s.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new AbstractC6075s.a(mo25790b(strSubstring));
        }
        if (cCharAt == 'L') {
            StringsKt.m34870T(representation, ';', false, 2, null);
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new AbstractC6075s.c(strSubstring2);
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s.c mo25791c(String internalName) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        return new AbstractC6075s.c(internalName);
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s mo25793e(EnumC0992l primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        switch (a.f23018a[primitiveType.ordinal()]) {
            case 1:
                return AbstractC6075s.f23005a.m25779a();
            case 2:
                return AbstractC6075s.f23005a.m25781c();
            case 3:
                return AbstractC6075s.f23005a.m25780b();
            case 4:
                return AbstractC6075s.f23005a.m25786h();
            case 5:
                return AbstractC6075s.f23005a.m25784f();
            case 6:
                return AbstractC6075s.f23005a.m25783e();
            case 7:
                return AbstractC6075s.f23005a.m25785g();
            case 8:
                return AbstractC6075s.f23005a.m25782d();
            default:
                throw new C8206k();
        }
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s mo25794f() {
        return mo25791c("java/lang/Class");
    }

    @Override // p359d9.InterfaceC6076t
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo25789a(AbstractC6075s type) {
        String strM38825d;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof AbstractC6075s.a) {
            return '[' + mo25789a(((AbstractC6075s.a) type).m25778i());
        }
        if (type instanceof AbstractC6075s.d) {
            EnumC9062e enumC9062eM25788i = ((AbstractC6075s.d) type).m25788i();
            return (enumC9062eM25788i == null || (strM38825d = enumC9062eM25788i.m38825d()) == null) ? "V" : strM38825d;
        }
        if (!(type instanceof AbstractC6075s.c)) {
            throw new C8206k();
        }
        return 'L' + ((AbstractC6075s.c) type).m25787i() + ';';
    }
}
