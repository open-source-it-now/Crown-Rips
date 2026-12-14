package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.InterfaceC8032n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import p462l8.C8206k;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: kotlin.reflect.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8081u {

    /* JADX INFO: renamed from: kotlin.reflect.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30806a;

        static {
            int[] iArr = new int[EnumC8077q.values().length];
            try {
                iArr[EnumC8077q.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8077q.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8077q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30806a = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final /* synthetic */ class b extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final b f30807a = new b();

        b() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Class invoke(Class p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return p10.getComponentType();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Type m34737c(InterfaceC8075o interfaceC8075o, boolean z10) {
        InterfaceC8065e interfaceC8065eMo2694j = interfaceC8075o.mo2694j();
        if (interfaceC8065eMo2694j instanceof InterfaceC8076p) {
            return new C8080t((InterfaceC8076p) interfaceC8065eMo2694j);
        }
        if (!(interfaceC8065eMo2694j instanceof InterfaceC8064d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC8075o);
        }
        InterfaceC8064d interfaceC8064d = (InterfaceC8064d) interfaceC8065eMo2694j;
        Class clsM39843c = z10 ? AbstractC9303a.m39843c(interfaceC8064d) : AbstractC9303a.m39842b(interfaceC8064d);
        List listMo2693e = interfaceC8075o.mo2693e();
        if (listMo2693e.isEmpty()) {
            return clsM39843c;
        }
        if (!clsM39843c.isArray()) {
            return m34739e(clsM39843c, listMo2693e);
        }
        if (clsM39843c.getComponentType().isPrimitive()) {
            return clsM39843c;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) CollectionsKt.m34250H0(listMo2693e);
        if (kTypeProjection == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC8075o);
        }
        EnumC8077q variance = kTypeProjection.getVariance();
        InterfaceC8075o type = kTypeProjection.getType();
        int i10 = variance == null ? -1 : a.f30806a[variance.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsM39843c;
        }
        if (i10 != 2 && i10 != 3) {
            throw new C8206k();
        }
        Intrinsics.m34619d(type);
        Type typeM34738d = m34738d(type, false, 1, null);
        return typeM34738d instanceof Class ? clsM39843c : new C8061a(typeM34738d);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ Type m34738d(InterfaceC8075o interfaceC8075o, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m34737c(interfaceC8075o, z10);
    }

    /* JADX INFO: renamed from: e */
    private static final Type m34739e(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m34741g((KTypeProjection) it.next()));
            }
            return new C8079s(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m34741g((KTypeProjection) it2.next()));
            }
            return new C8079s(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM34739e = m34739e(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m34741g((KTypeProjection) it3.next()));
        }
        return new C8079s(cls, typeM34739e, arrayList3);
    }

    /* JADX INFO: renamed from: f */
    public static final Type m34740f(InterfaceC8075o interfaceC8075o) {
        Type typeMo2695p;
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        return (!(interfaceC8075o instanceof InterfaceC8032n) || (typeMo2695p = ((InterfaceC8032n) interfaceC8075o).mo2695p()) == null) ? m34738d(interfaceC8075o, false, 1, null) : typeMo2695p;
    }

    /* JADX INFO: renamed from: g */
    private static final Type m34741g(KTypeProjection kTypeProjection) {
        EnumC8077q enumC8077qM34726d = kTypeProjection.m34726d();
        if (enumC8077qM34726d == null) {
            return C8082v.f30808c.m34745a();
        }
        InterfaceC8075o interfaceC8075oM34725c = kTypeProjection.m34725c();
        Intrinsics.m34619d(interfaceC8075oM34725c);
        int i10 = a.f30806a[enumC8077qM34726d.ordinal()];
        if (i10 == 1) {
            return new C8082v(null, m34737c(interfaceC8075oM34725c, true));
        }
        if (i10 == 2) {
            return m34737c(interfaceC8075oM34725c, true);
        }
        if (i10 == 3) {
            return new C8082v(m34737c(interfaceC8075oM34725c, true), null);
        }
        throw new C8206k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final String m34742h(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
        Sequence sequenceN = AbstractC8092j.m34781n(type, b.f30807a);
        return ((Class) AbstractC8092j.m34794H(sequenceN)).getName() + StringsKt.m35005A(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, AbstractC8092j.m34807v(sequenceN));
    }
}
