package p058E9;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'v' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: E9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC0563k {

    /* JADX INFO: renamed from: B0 */
    public static final EnumC0563k f1868B0;

    /* JADX INFO: renamed from: D */
    public static final EnumC0563k f1871D;

    /* JADX INFO: renamed from: J0 */
    public static final EnumC0563k f1884J0;

    /* JADX INFO: renamed from: L */
    public static final EnumC0563k f1887L;

    /* JADX INFO: renamed from: N0 */
    private static final /* synthetic */ EnumC0563k[] f1892N0;

    /* JADX INFO: renamed from: O0 */
    private static final /* synthetic */ EnumEntries f1894O0;

    /* JADX INFO: renamed from: T */
    public static final EnumC0563k f1899T;

    /* JADX INFO: renamed from: b0 */
    public static final EnumC0563k f1907b0;

    /* JADX INFO: renamed from: l0 */
    public static final EnumC0563k f1922l0;

    /* JADX INFO: renamed from: t0 */
    public static final EnumC0563k f1937t0;

    /* JADX INFO: renamed from: v */
    public static final EnumC0563k f1940v;

    /* JADX INFO: renamed from: a */
    private final String f1950a;

    /* JADX INFO: renamed from: b */
    private final boolean f1951b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0563k f1908c = new EnumC0563k("UNRESOLVED_TYPE", 0, "Unresolved type for %s", true);

    /* JADX INFO: renamed from: d */
    public static final EnumC0563k f1910d = new EnumC0563k("UNRESOLVED_TYPE_PARAMETER_TYPE", 1, "Unresolved type parameter type", true);

    /* JADX INFO: renamed from: e */
    public static final EnumC0563k f1912e = new EnumC0563k("UNRESOLVED_CLASS_TYPE", 2, "Unresolved class %s", true);

    /* JADX INFO: renamed from: f */
    public static final EnumC0563k f1914f = new EnumC0563k("UNRESOLVED_JAVA_CLASS", 3, "Unresolved java class %s", true);

    /* JADX INFO: renamed from: i */
    public static final EnumC0563k f1918i = new EnumC0563k("UNRESOLVED_DECLARATION", 4, "Unresolved declaration %s", true);

    /* JADX INFO: renamed from: n */
    public static final EnumC0563k f1924n = new EnumC0563k("UNRESOLVED_KCLASS_CONSTANT_VALUE", 5, "Unresolved type for %s (arrayDimensions=%s)", true);

    /* JADX INFO: renamed from: o */
    public static final EnumC0563k f1926o = new EnumC0563k("UNRESOLVED_TYPE_ALIAS", 6, "Unresolved type alias %s", false, 2, null);

    /* JADX INFO: renamed from: p */
    public static final EnumC0563k f1928p = new EnumC0563k("RETURN_TYPE", 7, "Return type for %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: q */
    public static final EnumC0563k f1930q = new EnumC0563k("RETURN_TYPE_FOR_FUNCTION", 8, "Return type for function cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: r */
    public static final EnumC0563k f1932r = new EnumC0563k("RETURN_TYPE_FOR_PROPERTY", 9, "Return type for property %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: s */
    public static final EnumC0563k f1934s = new EnumC0563k("RETURN_TYPE_FOR_CONSTRUCTOR", 10, "Return type for constructor %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: t */
    public static final EnumC0563k f1936t = new EnumC0563k("IMPLICIT_RETURN_TYPE_FOR_FUNCTION", 11, "Implicit return type for function %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: u */
    public static final EnumC0563k f1938u = new EnumC0563k("IMPLICIT_RETURN_TYPE_FOR_PROPERTY", 12, "Implicit return type for property %s cannot be resolved", false, 2, null);

    /* JADX INFO: renamed from: w */
    public static final EnumC0563k f1942w = new EnumC0563k("ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT", 14, "%s() return type", false, 2, null);

    /* JADX INFO: renamed from: x */
    public static final EnumC0563k f1944x = new EnumC0563k("RECURSIVE_TYPE", 15, "Recursive type", false, 2, null);

    /* JADX INFO: renamed from: y */
    public static final EnumC0563k f1946y = new EnumC0563k("RECURSIVE_TYPE_ALIAS", 16, "Recursive type alias %s", false, 2, null);

    /* JADX INFO: renamed from: z */
    public static final EnumC0563k f1948z = new EnumC0563k("RECURSIVE_ANNOTATION_TYPE", 17, "Recursive annotation's type", false, 2, null);

    /* JADX INFO: renamed from: A */
    public static final EnumC0563k f1865A = new EnumC0563k("CYCLIC_UPPER_BOUNDS", 18, "Cyclic upper bounds", false, 2, null);

    /* JADX INFO: renamed from: B */
    public static final EnumC0563k f1867B = new EnumC0563k("CYCLIC_SUPERTYPES", 19, "Cyclic supertypes", false, 2, null);

    /* JADX INFO: renamed from: C */
    public static final EnumC0563k f1869C = new EnumC0563k("UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE", 20, "Cannot infer a lambda context receiver type", false, 2, null);

    /* JADX INFO: renamed from: E */
    public static final EnumC0563k f1873E = new EnumC0563k("UNINFERRED_TYPE_VARIABLE", 22, "Cannot infer a type variable %s", false, 2, null);

    /* JADX INFO: renamed from: F */
    public static final EnumC0563k f1875F = new EnumC0563k("RESOLUTION_ERROR_TYPE", 23, "Resolution error type (%s)", false, 2, null);

    /* JADX INFO: renamed from: G */
    public static final EnumC0563k f1877G = new EnumC0563k("ERROR_EXPECTED_TYPE", 24, "Error expected type", false, 2, null);

    /* JADX INFO: renamed from: H */
    public static final EnumC0563k f1879H = new EnumC0563k("ERROR_DATA_FLOW_TYPE", 25, "Error type for data flow", false, 2, null);

    /* JADX INFO: renamed from: I */
    public static final EnumC0563k f1881I = new EnumC0563k("ERROR_WHILE_RECONSTRUCTING_BARE_TYPE", 26, "Failed to reconstruct type %s", false, 2, null);

    /* JADX INFO: renamed from: J */
    public static final EnumC0563k f1883J = new EnumC0563k("UNABLE_TO_SUBSTITUTE_TYPE", 27, "Unable to substitute type (%s)", false, 2, null);

    /* JADX INFO: renamed from: K */
    public static final EnumC0563k f1885K = new EnumC0563k("DONT_CARE", 28, "Special DONT_CARE type", false, 2, null);

    /* JADX INFO: renamed from: M */
    public static final EnumC0563k f1889M = new EnumC0563k("FUNCTION_PLACEHOLDER_TYPE", 30, "Function placeholder type (arguments: %s)", false, 2, null);

    /* JADX INFO: renamed from: N */
    public static final EnumC0563k f1891N = new EnumC0563k("TYPE_FOR_COMPILER_EXCEPTION", 31, "Error type for a compiler exception while analyzing %s", false, 2, null);

    /* JADX INFO: renamed from: O */
    public static final EnumC0563k f1893O = new EnumC0563k("ERROR_FLEXIBLE_TYPE", 32, "Error java flexible type with id %s. (%s..%s)", false, 2, null);

    /* JADX INFO: renamed from: P */
    public static final EnumC0563k f1895P = new EnumC0563k("ERROR_RAW_TYPE", 33, "Error raw type %s", false, 2, null);

    /* JADX INFO: renamed from: Q */
    public static final EnumC0563k f1896Q = new EnumC0563k("TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS", 34, "Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false, 2, null);

    /* JADX INFO: renamed from: R */
    public static final EnumC0563k f1897R = new EnumC0563k("ILLEGAL_TYPE_RANGE_FOR_DYNAMIC", 35, "Illegal type range for dynamic type %s..%s", false, 2, null);

    /* JADX INFO: renamed from: S */
    public static final EnumC0563k f1898S = new EnumC0563k("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER", 36, "Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, null);

    /* JADX INFO: renamed from: U */
    public static final EnumC0563k f1900U = new EnumC0563k("INCONSISTENT_SUSPEND_FUNCTION", 38, "Inconsistent suspend function type in metadata with constructor %s", false, 2, null);

    /* JADX INFO: renamed from: V */
    public static final EnumC0563k f1901V = new EnumC0563k("UNEXPECTED_FLEXIBLE_TYPE_ID", 39, "Unexpected id of a flexible type %s. (%s..%s)", false, 2, null);

    /* JADX INFO: renamed from: W */
    public static final EnumC0563k f1902W = new EnumC0563k("UNKNOWN_TYPE", 40, "Unknown type", false, 2, null);

    /* JADX INFO: renamed from: X */
    public static final EnumC0563k f1903X = new EnumC0563k("NO_TYPE_SPECIFIED", 41, "No type specified for %s", false, 2, null);

    /* JADX INFO: renamed from: Y */
    public static final EnumC0563k f1904Y = new EnumC0563k("NO_TYPE_FOR_LOOP_RANGE", 42, "Loop range has no type", false, 2, null);

    /* JADX INFO: renamed from: Z */
    public static final EnumC0563k f1905Z = new EnumC0563k("NO_TYPE_FOR_LOOP_PARAMETER", 43, "Loop parameter has no type", false, 2, null);

    /* JADX INFO: renamed from: a0 */
    public static final EnumC0563k f1906a0 = new EnumC0563k("MISSED_TYPE_FOR_PARAMETER", 44, "Missed a type for a value parameter %s", false, 2, null);

    /* JADX INFO: renamed from: c0 */
    public static final EnumC0563k f1909c0 = new EnumC0563k("PARSE_ERROR_ARGUMENT", 46, "Error type for parse error argument %s", false, 2, null);

    /* JADX INFO: renamed from: d0 */
    public static final EnumC0563k f1911d0 = new EnumC0563k("STAR_PROJECTION_IN_CALL", 47, "Error type for star projection directly passing as a call type argument", false, 2, null);

    /* JADX INFO: renamed from: e0 */
    public static final EnumC0563k f1913e0 = new EnumC0563k("PROHIBITED_DYNAMIC_TYPE", 48, "Dynamic type in a not allowed context", false, 2, null);

    /* JADX INFO: renamed from: f0 */
    public static final EnumC0563k f1915f0 = new EnumC0563k("NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT", 49, "Not an annotation type %s in the annotation context", false, 2, null);

    /* JADX INFO: renamed from: g0 */
    public static final EnumC0563k f1916g0 = new EnumC0563k("UNIT_RETURN_TYPE_FOR_INC_DEC", 50, "Unit type returned by inc or dec", false, 2, null);

    /* JADX INFO: renamed from: h0 */
    public static final EnumC0563k f1917h0 = new EnumC0563k("RETURN_NOT_ALLOWED", 51, "Return not allowed", false, 2, null);

    /* JADX INFO: renamed from: i0 */
    public static final EnumC0563k f1919i0 = new EnumC0563k("UNRESOLVED_PARCEL_TYPE", 52, "Unresolved 'Parcel' type", true);

    /* JADX INFO: renamed from: j0 */
    public static final EnumC0563k f1920j0 = new EnumC0563k("KAPT_ERROR_TYPE", 53, "Kapt error type", false, 2, null);

    /* JADX INFO: renamed from: k0 */
    public static final EnumC0563k f1921k0 = new EnumC0563k("SYNTHETIC_ELEMENT_ERROR_TYPE", 54, "Error type for synthetic element", false, 2, null);

    /* JADX INFO: renamed from: m0 */
    public static final EnumC0563k f1923m0 = new EnumC0563k("ERROR_EXPRESSION_TYPE", 56, "Error expression type", false, 2, null);

    /* JADX INFO: renamed from: n0 */
    public static final EnumC0563k f1925n0 = new EnumC0563k("ERROR_RECEIVER_TYPE", 57, "Error receiver type for %s", false, 2, null);

    /* JADX INFO: renamed from: o0 */
    public static final EnumC0563k f1927o0 = new EnumC0563k("ERROR_CONSTANT_VALUE", 58, "Error constant value %s", false, 2, null);

    /* JADX INFO: renamed from: p0 */
    public static final EnumC0563k f1929p0 = new EnumC0563k("EMPTY_CALLABLE_REFERENCE", 59, "Empty callable reference", false, 2, null);

    /* JADX INFO: renamed from: q0 */
    public static final EnumC0563k f1931q0 = new EnumC0563k("UNSUPPORTED_CALLABLE_REFERENCE_TYPE", 60, "Unsupported callable reference type %s", false, 2, null);

    /* JADX INFO: renamed from: r0 */
    public static final EnumC0563k f1933r0 = new EnumC0563k("TYPE_FOR_DELEGATION", 61, "Error delegation type for %s", false, 2, null);

    /* JADX INFO: renamed from: s0 */
    public static final EnumC0563k f1935s0 = new EnumC0563k("UNAVAILABLE_TYPE_FOR_DECLARATION", 62, "Type is unavailable for declaration %s", false, 2, null);

    /* JADX INFO: renamed from: u0 */
    public static final EnumC0563k f1939u0 = new EnumC0563k("ERROR_TYPE_PROJECTION", 64, "Error type projection", false, 2, null);

    /* JADX INFO: renamed from: v0 */
    public static final EnumC0563k f1941v0 = new EnumC0563k("ERROR_SUPER_TYPE", 65, "Error super type", false, 2, null);

    /* JADX INFO: renamed from: w0 */
    public static final EnumC0563k f1943w0 = new EnumC0563k("SUPER_TYPE_FOR_ERROR_TYPE", 66, "Supertype of error type %s", false, 2, null);

    /* JADX INFO: renamed from: x0 */
    public static final EnumC0563k f1945x0 = new EnumC0563k("ERROR_PROPERTY_TYPE", 67, "Error property type", false, 2, null);

    /* JADX INFO: renamed from: y0 */
    public static final EnumC0563k f1947y0 = new EnumC0563k("ERROR_CLASS", 68, "Error class", false, 2, null);

    /* JADX INFO: renamed from: z0 */
    public static final EnumC0563k f1949z0 = new EnumC0563k("TYPE_FOR_ERROR_TYPE_CONSTRUCTOR", 69, "Type for error type constructor (%s)", false, 2, null);

    /* JADX INFO: renamed from: A0 */
    public static final EnumC0563k f1866A0 = new EnumC0563k("INTERSECTION_OF_ERROR_TYPES", 70, "Intersection of error types %s", false, 2, null);

    /* JADX INFO: renamed from: C0 */
    public static final EnumC0563k f1870C0 = new EnumC0563k("NOT_FOUND_UNSIGNED_TYPE", 72, "Unsigned type %s not found", false, 2, null);

    /* JADX INFO: renamed from: D0 */
    public static final EnumC0563k f1872D0 = new EnumC0563k("ERROR_ENUM_TYPE", 73, "Not found the corresponding enum class for given enum entry %s.%s", false, 2, null);

    /* JADX INFO: renamed from: E0 */
    public static final EnumC0563k f1874E0 = new EnumC0563k("NO_RECORDED_TYPE", 74, "Not found recorded type for %s", false, 2, null);

    /* JADX INFO: renamed from: F0 */
    public static final EnumC0563k f1876F0 = new EnumC0563k("NOT_FOUND_DESCRIPTOR_FOR_FUNCTION", 75, "Descriptor not found for function %s", false, 2, null);

    /* JADX INFO: renamed from: G0 */
    public static final EnumC0563k f1878G0 = new EnumC0563k("NOT_FOUND_DESCRIPTOR_FOR_CLASS", 76, "Cannot build class type, descriptor not found for builder %s", false, 2, null);

    /* JADX INFO: renamed from: H0 */
    public static final EnumC0563k f1880H0 = new EnumC0563k("NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER", 77, "Cannot build type parameter type, descriptor not found for builder %s", false, 2, null);

    /* JADX INFO: renamed from: I0 */
    public static final EnumC0563k f1882I0 = new EnumC0563k("UNMAPPED_ANNOTATION_TARGET_TYPE", 78, "Type for unmapped Java annotation target to Kotlin one", false, 2, null);

    /* JADX INFO: renamed from: K0 */
    public static final EnumC0563k f1886K0 = new EnumC0563k("NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION", 80, "No fqName for annotation %s", false, 2, null);

    /* JADX INFO: renamed from: L0 */
    public static final EnumC0563k f1888L0 = new EnumC0563k("NOT_FOUND_FQNAME", 81, "No fqName for %s", false, 2, null);

    /* JADX INFO: renamed from: M0 */
    public static final EnumC0563k f1890M0 = new EnumC0563k("TYPE_FOR_GENERATED_ERROR_EXPRESSION", 82, "Type for generated error expression", false, 2, null);

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f1940v = new EnumC0563k("IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR", 13, "Implicit return type for property accessor %s cannot be resolved", false, 2, defaultConstructorMarker);
        f1871D = new EnumC0563k("UNINFERRED_LAMBDA_PARAMETER_TYPE", 21, "Cannot infer a lambda parameter type", false, 2, defaultConstructorMarker);
        f1887L = new EnumC0563k("STUB_TYPE", 29, "Stub type %s", false, 2, defaultConstructorMarker);
        f1899T = new EnumC0563k("CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME", 37, "Couldn't deserialize type parameter %s in %s", false, 2, defaultConstructorMarker);
        f1907b0 = new EnumC0563k("MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER", 45, "Missed a type argument for a type parameter %s", false, 2, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        f1922l0 = new EnumC0563k("AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE", 55, "Error type in ad hoc resolve for lighter classes", false, 2, defaultConstructorMarker2);
        f1937t0 = new EnumC0563k("ERROR_TYPE_PARAMETER", 63, "Error type parameter", false, 2, defaultConstructorMarker2);
        f1868B0 = new EnumC0563k("CANNOT_COMPUTE_ERASED_BOUND", 71, "Cannot compute erased upper bound of a type parameter %s", false, 2, defaultConstructorMarker2);
        f1884J0 = new EnumC0563k("UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT", 79, "Unknown type for an array element of a java annotation argument", false, 2, defaultConstructorMarker2);
        EnumC0563k[] enumC0563kArrM2297a = m2297a();
        f1892N0 = enumC0563kArrM2297a;
        f1894O0 = AbstractC8800a.m37687a(enumC0563kArrM2297a);
    }

    private EnumC0563k(String str, int i10, String str2, boolean z10) {
        super(str, i10);
        this.f1950a = str2;
        this.f1951b = z10;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ EnumC0563k[] m2297a() {
        return new EnumC0563k[]{f1908c, f1910d, f1912e, f1914f, f1918i, f1924n, f1926o, f1928p, f1930q, f1932r, f1934s, f1936t, f1938u, f1940v, f1942w, f1944x, f1946y, f1948z, f1865A, f1867B, f1869C, f1871D, f1873E, f1875F, f1877G, f1879H, f1881I, f1883J, f1885K, f1887L, f1889M, f1891N, f1893O, f1895P, f1896Q, f1897R, f1898S, f1899T, f1900U, f1901V, f1902W, f1903X, f1904Y, f1905Z, f1906a0, f1907b0, f1909c0, f1911d0, f1913e0, f1915f0, f1916g0, f1917h0, f1919i0, f1920j0, f1921k0, f1922l0, f1923m0, f1925n0, f1927o0, f1929p0, f1931q0, f1933r0, f1935s0, f1937t0, f1939u0, f1941v0, f1943w0, f1945x0, f1947y0, f1949z0, f1866A0, f1868B0, f1870C0, f1872D0, f1874E0, f1876F0, f1878G0, f1880H0, f1882I0, f1884J0, f1886K0, f1888L0, f1890M0};
    }

    public static EnumC0563k valueOf(String str) {
        return (EnumC0563k) Enum.valueOf(EnumC0563k.class, str);
    }

    public static EnumC0563k[] values() {
        return (EnumC0563k[]) f1892N0.clone();
    }

    /* JADX INFO: renamed from: b */
    public final String m2298b() {
        return this.f1950a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2299c() {
        return this.f1951b;
    }

    /* synthetic */ EnumC0563k(String str, int i10, String str2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, str2, (i11 & 2) != 0 ? false : z10);
    }
}
