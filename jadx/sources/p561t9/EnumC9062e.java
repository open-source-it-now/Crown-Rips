package p561t9;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p105I8.EnumC0992l;
import p449k9.C7919c;

/* JADX INFO: renamed from: t9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9062e {
    BOOLEAN(EnumC0992l.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(EnumC0992l.CHAR, "char", "C", "java.lang.Character"),
    BYTE(EnumC0992l.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(EnumC0992l.SHORT, "short", "S", "java.lang.Short"),
    INT(EnumC0992l.INT, "int", "I", "java.lang.Integer"),
    FLOAT(EnumC0992l.FLOAT, "float", "F", "java.lang.Float"),
    LONG(EnumC0992l.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(EnumC0992l.DOUBLE, "double", "D", "java.lang.Double");


    /* JADX INFO: renamed from: s */
    private static final Map f33938s = new HashMap();

    /* JADX INFO: renamed from: t */
    private static final Map f33939t = new EnumMap(EnumC0992l.class);

    /* JADX INFO: renamed from: u */
    private static final Map f33940u = new HashMap();

    /* JADX INFO: renamed from: v */
    private static final Set f33941v = new HashSet();

    /* JADX INFO: renamed from: w */
    private static final Map f33942w = new HashMap();

    /* JADX INFO: renamed from: a */
    private final EnumC0992l f33944a;

    /* JADX INFO: renamed from: b */
    private final String f33945b;

    /* JADX INFO: renamed from: c */
    private final String f33946c;

    /* JADX INFO: renamed from: d */
    private final C7919c f33947d;

    static {
        for (EnumC9062e enumC9062e : values()) {
            f33938s.put(enumC9062e.m38826e(), enumC9062e);
            f33939t.put(enumC9062e.m38827f(), enumC9062e);
            f33940u.put(enumC9062e.m38825d(), enumC9062e);
            String strReplace = enumC9062e.f33947d.m34147a().replace('.', '/');
            f33941v.add(strReplace);
            f33942w.put(strReplace, "(" + enumC9062e.f33946c + ")L" + strReplace + ";");
        }
    }

    EnumC9062e(EnumC0992l enumC0992l, String str, String str2, String str3) {
        if (enumC0992l == null) {
            m38822a(8);
        }
        if (str == null) {
            m38822a(9);
        }
        if (str2 == null) {
            m38822a(10);
        }
        if (str3 == null) {
            m38822a(11);
        }
        this.f33944a = enumC0992l;
        this.f33945b = str;
        this.f33946c = str2;
        this.f33947d = new C7919c(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m38822a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 5:
                objArr[0] = "type";
                break;
            case 7:
            case 10:
                objArr[0] = "desc";
                break;
            case 8:
                objArr[0] = "primitiveType";
                break;
            case 11:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case 5:
                objArr[2] = "get";
                break;
            case 4:
            case 6:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "getByDesc";
                break;
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC9062e m38823b(EnumC0992l enumC0992l) {
        if (enumC0992l == null) {
            m38822a(5);
        }
        EnumC9062e enumC9062e = (EnumC9062e) f33939t.get(enumC0992l);
        if (enumC9062e == null) {
            m38822a(6);
        }
        return enumC9062e;
    }

    /* JADX INFO: renamed from: c */
    public static EnumC9062e m38824c(String str) {
        if (str == null) {
            m38822a(3);
        }
        EnumC9062e enumC9062e = (EnumC9062e) f33938s.get(str);
        if (enumC9062e != null) {
            return enumC9062e;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    /* JADX INFO: renamed from: d */
    public String m38825d() {
        String str = this.f33946c;
        if (str == null) {
            m38822a(14);
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public String m38826e() {
        String str = this.f33945b;
        if (str == null) {
            m38822a(13);
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public EnumC0992l m38827f() {
        EnumC0992l enumC0992l = this.f33944a;
        if (enumC0992l == null) {
            m38822a(12);
        }
        return enumC0992l;
    }

    /* JADX INFO: renamed from: h */
    public C7919c m38828h() {
        C7919c c7919c = this.f33947d;
        if (c7919c == null) {
            m38822a(15);
        }
        return c7919c;
    }
}
