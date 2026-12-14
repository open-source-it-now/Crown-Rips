package p213R8;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p597w8.AbstractC9303a;
import p610x8.InterfaceC9337a;
import p610x8.InterfaceC9338b;
import p610x8.InterfaceC9339c;
import p610x8.InterfaceC9340d;
import p610x8.InterfaceC9341e;
import p610x8.InterfaceC9342f;
import p610x8.InterfaceC9343g;
import p610x8.InterfaceC9344h;
import p610x8.InterfaceC9345i;
import p610x8.InterfaceC9346j;
import p610x8.InterfaceC9347k;
import p610x8.InterfaceC9348l;
import p610x8.InterfaceC9349m;
import p610x8.InterfaceC9350n;
import p610x8.InterfaceC9351o;
import p610x8.InterfaceC9352p;
import p610x8.InterfaceC9353q;
import p610x8.InterfaceC9354r;
import p610x8.InterfaceC9355s;
import p610x8.InterfaceC9356t;

/* JADX INFO: renamed from: R8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2182f {

    /* JADX INFO: renamed from: a */
    private static final List f7368a;

    /* JADX INFO: renamed from: b */
    private static final Map f7369b;

    /* JADX INFO: renamed from: c */
    private static final Map f7370c;

    /* JADX INFO: renamed from: d */
    private static final Map f7371d;

    static {
        int i10 = 0;
        List<InterfaceC8064d> listP = CollectionsKt.m34530p(C8010F.m34599b(Boolean.TYPE), C8010F.m34599b(Byte.TYPE), C8010F.m34599b(Character.TYPE), C8010F.m34599b(Double.TYPE), C8010F.m34599b(Float.TYPE), C8010F.m34599b(Integer.TYPE), C8010F.m34599b(Long.TYPE), C8010F.m34599b(Short.TYPE));
        f7368a = listP;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listP, 10));
        for (InterfaceC8064d interfaceC8064d : listP) {
            arrayList.add(AbstractC8213r.m35247a(AbstractC9303a.m39843c(interfaceC8064d), AbstractC9303a.m39844d(interfaceC8064d)));
        }
        f7369b = AbstractC7944L.m34342r(arrayList);
        List<InterfaceC8064d> list = f7368a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(list, 10));
        for (InterfaceC8064d interfaceC8064d2 : list) {
            arrayList2.add(AbstractC8213r.m35247a(AbstractC9303a.m39844d(interfaceC8064d2), AbstractC9303a.m39843c(interfaceC8064d2)));
        }
        f7370c = AbstractC7944L.m34342r(arrayList2);
        List listP2 = CollectionsKt.m34530p(Function0.class, Function1.class, Function2.class, InterfaceC9350n.class, InterfaceC9351o.class, InterfaceC9352p.class, InterfaceC9353q.class, InterfaceC9354r.class, InterfaceC9355s.class, InterfaceC9356t.class, InterfaceC9337a.class, InterfaceC9338b.class, InterfaceC9339c.class, InterfaceC9340d.class, InterfaceC9341e.class, InterfaceC9342f.class, InterfaceC9343g.class, InterfaceC9344h.class, InterfaceC9345i.class, InterfaceC9346j.class, InterfaceC9347k.class, InterfaceC9348l.class, InterfaceC9349m.class);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(listP2, 10));
        for (Object obj : listP2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            arrayList3.add(AbstractC8213r.m35247a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f7371d = AbstractC7944L.m34342r(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final ParameterizedType m8272a(ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Sequence m8273b(ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC7967j.m34512z(actualTypeArguments);
    }

    /* JADX INFO: renamed from: e */
    public static final C7918b m8276e(Class cls) {
        C7918b c7918bM8276e;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (c7918bM8276e = m8276e(declaringClass)) != null) {
                    C7922f c7922fM34180f = C7922f.m34180f(cls.getSimpleName());
                    Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
                    C7918b c7918bM34137d = c7918bM8276e.m34137d(c7922fM34180f);
                    if (c7918bM34137d != null) {
                        return c7918bM34137d;
                    }
                }
                C7918b.a aVar = C7918b.f30495d;
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return aVar.m34146c(new C7919c(name));
            }
        }
        String name2 = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        C7919c c7919c = new C7919c(name2);
        return new C7918b(c7919c.m34150d(), C7919c.f30499c.m34156a(c7919c.m34152f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static final String m8277f(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return StringsKt.m35008D(name, '.', '/', false, 4, null);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('L');
            String name2 = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb2.append(StringsKt.m35008D(name2, '.', '/', false, 4, null));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    /* JADX INFO: renamed from: g */
    public static final Integer m8278g(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (Integer) f7371d.get(cls);
    }

    /* JADX INFO: renamed from: h */
    public static final List m8279h(Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return CollectionsKt.m34527m();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return AbstractC8092j.m34803Q(AbstractC8092j.m34789C(AbstractC8092j.m34781n(type, C2180d.f7366a), C2181e.f7367a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return AbstractC7967j.m34449I0(actualTypeArguments);
    }

    /* JADX INFO: renamed from: i */
    public static final Class m8280i(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (Class) f7369b.get(cls);
    }

    /* JADX INFO: renamed from: j */
    public static final ClassLoader m8281j(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.checkNotNullExpressionValue(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    /* JADX INFO: renamed from: k */
    public static final Class m8282k(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (Class) f7370c.get(cls);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m8283l(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
