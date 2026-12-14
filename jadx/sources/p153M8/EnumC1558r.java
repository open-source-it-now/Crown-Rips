package p153M8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p462l8.AbstractC8213r;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: M8.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1558r {
    CLASS("class", false, 2, null),
    ANNOTATION_CLASS("annotation class", false, 2, null),
    TYPE_PARAMETER("type parameter", false),
    PROPERTY("property", false, 2, null),
    FIELD("field", false, 2, null),
    LOCAL_VARIABLE("local variable", false, 2, null),
    VALUE_PARAMETER("value parameter", false, 2, null),
    CONSTRUCTOR("constructor", false, 2, null),
    FUNCTION("function", false, 2, null),
    PROPERTY_GETTER("getter", false, 2, null),
    PROPERTY_SETTER("setter", false, 2, null),
    TYPE("type usage", false),
    EXPRESSION("expression", false),
    FILE("file", false),
    TYPEALIAS("typealias", false),
    TYPE_PROJECTION("type projection", false),
    STAR_PROJECTION("star projection", false),
    PROPERTY_PARAMETER("property constructor parameter", false),
    CLASS_ONLY("class", false),
    OBJECT("object", false),
    STANDALONE_OBJECT("standalone object", false),
    COMPANION_OBJECT("companion object", false),
    INTERFACE("interface", false),
    ENUM_CLASS("enum class", false),
    ENUM_ENTRY("enum entry", false),
    LOCAL_CLASS("local class", false),
    LOCAL_FUNCTION("local function", false),
    MEMBER_FUNCTION("member function", false),
    TOP_LEVEL_FUNCTION("top level function", false),
    MEMBER_PROPERTY("member property", false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
    MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
    TOP_LEVEL_PROPERTY("top level property", false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
    BACKING_FIELD("backing field", false, 2, null),
    INITIALIZER("initializer", false),
    DESTRUCTURING_DECLARATION("destructuring declaration", false),
    LAMBDA_EXPRESSION("lambda expression", false),
    ANONYMOUS_FUNCTION("anonymous function", false),
    OBJECT_LITERAL("object literal", false);


    /* JADX INFO: renamed from: e */
    private static final Set f5203e;

    /* JADX INFO: renamed from: f */
    private static final Set f5205f;

    /* JADX INFO: renamed from: i */
    private static final List f5209i;

    /* JADX INFO: renamed from: n */
    private static final List f5215n;

    /* JADX INFO: renamed from: o */
    private static final List f5217o;

    /* JADX INFO: renamed from: p */
    private static final List f5219p;

    /* JADX INFO: renamed from: q */
    private static final List f5221q;

    /* JADX INFO: renamed from: r */
    private static final List f5223r;

    /* JADX INFO: renamed from: s */
    private static final List f5225s;

    /* JADX INFO: renamed from: t */
    private static final List f5226t;

    /* JADX INFO: renamed from: u */
    private static final List f5227u;

    /* JADX INFO: renamed from: v */
    private static final List f5228v;

    /* JADX INFO: renamed from: w */
    private static final List f5229w;

    /* JADX INFO: renamed from: x */
    private static final List f5230x;

    /* JADX INFO: renamed from: y */
    private static final Map f5231y;

    /* JADX INFO: renamed from: a */
    private final String f5233a;

    /* JADX INFO: renamed from: b */
    private final boolean f5234b;

    /* JADX INFO: renamed from: r0 */
    private static final /* synthetic */ EnumEntries f5224r0 = AbstractC8800a.m37687a(m5849a());

    /* JADX INFO: renamed from: c */
    public static final a f5199c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final HashMap f5201d = new HashMap();

    /* JADX INFO: renamed from: M8.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        for (EnumC1558r enumC1558r : m5850b()) {
            f5201d.put(enumC1558r.name(), enumC1558r);
        }
        EnumEntries enumEntriesM5850b = m5850b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumEntriesM5850b) {
            if (((EnumC1558r) obj).f5234b) {
                arrayList.add(obj);
            }
        }
        f5203e = CollectionsKt.m34272Y0(arrayList);
        f5205f = CollectionsKt.m34272Y0(m5850b());
        EnumC1558r enumC1558r2 = ANNOTATION_CLASS;
        EnumC1558r enumC1558r3 = CLASS;
        f5209i = CollectionsKt.m34530p(enumC1558r2, enumC1558r3);
        f5215n = CollectionsKt.m34530p(LOCAL_CLASS, enumC1558r3);
        f5217o = CollectionsKt.m34530p(CLASS_ONLY, enumC1558r3);
        EnumC1558r enumC1558r4 = COMPANION_OBJECT;
        EnumC1558r enumC1558r5 = OBJECT;
        f5219p = CollectionsKt.m34530p(enumC1558r4, enumC1558r5, enumC1558r3);
        f5221q = CollectionsKt.m34530p(STANDALONE_OBJECT, enumC1558r5, enumC1558r3);
        f5223r = CollectionsKt.m34530p(INTERFACE, enumC1558r3);
        f5225s = CollectionsKt.m34530p(ENUM_CLASS, enumC1558r3);
        EnumC1558r enumC1558r6 = ENUM_ENTRY;
        EnumC1558r enumC1558r7 = PROPERTY;
        EnumC1558r enumC1558r8 = FIELD;
        f5226t = CollectionsKt.m34530p(enumC1558r6, enumC1558r7, enumC1558r8);
        EnumC1558r enumC1558r9 = PROPERTY_SETTER;
        f5227u = CollectionsKt.m34519e(enumC1558r9);
        EnumC1558r enumC1558r10 = PROPERTY_GETTER;
        f5228v = CollectionsKt.m34519e(enumC1558r10);
        f5229w = CollectionsKt.m34519e(FUNCTION);
        EnumC1558r enumC1558r11 = FILE;
        f5230x = CollectionsKt.m34519e(enumC1558r11);
        EnumC1545e enumC1545e = EnumC1545e.CONSTRUCTOR_PARAMETER;
        EnumC1558r enumC1558r12 = VALUE_PARAMETER;
        f5231y = AbstractC7944L.m34336l(AbstractC8213r.m35247a(enumC1545e, enumC1558r12), AbstractC8213r.m35247a(EnumC1545e.FIELD, enumC1558r8), AbstractC8213r.m35247a(EnumC1545e.PROPERTY, enumC1558r7), AbstractC8213r.m35247a(EnumC1545e.FILE, enumC1558r11), AbstractC8213r.m35247a(EnumC1545e.PROPERTY_GETTER, enumC1558r10), AbstractC8213r.m35247a(EnumC1545e.PROPERTY_SETTER, enumC1558r9), AbstractC8213r.m35247a(EnumC1545e.RECEIVER, enumC1558r12), AbstractC8213r.m35247a(EnumC1545e.SETTER_PARAMETER, enumC1558r12), AbstractC8213r.m35247a(EnumC1545e.PROPERTY_DELEGATE_FIELD, enumC1558r8));
    }

    EnumC1558r(String str, boolean z10) {
        this.f5233a = str;
        this.f5234b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m5850b() {
        return f5224r0;
    }

    /* synthetic */ EnumC1558r(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
