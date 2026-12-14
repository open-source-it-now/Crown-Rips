package p597w8;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.InterfaceC8023e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;

/* JADX INFO: renamed from: w8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9303a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8064d m39841a(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        Intrinsics.checkNotNullExpressionValue(clsAnnotationType, "annotationType(...)");
        InterfaceC8064d interfaceC8064dM39845e = m39845e(clsAnnotationType);
        Intrinsics.m34620e(interfaceC8064dM39845e, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return interfaceC8064dM39845e;
    }

    /* JADX INFO: renamed from: b */
    public static final Class m39842b(InterfaceC8064d interfaceC8064d) {
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Class clsMo2717b = ((InterfaceC8023e) interfaceC8064d).mo2717b();
        Intrinsics.m34620e(clsMo2717b, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsMo2717b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public static final Class m39843c(InterfaceC8064d interfaceC8064d) {
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Class clsMo2717b = ((InterfaceC8023e) interfaceC8064d).mo2717b();
        if (!clsMo2717b.isPrimitive()) {
            Intrinsics.m34620e(clsMo2717b, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsMo2717b;
        }
        String name = clsMo2717b.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsMo2717b = Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsMo2717b = Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsMo2717b = Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsMo2717b = Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsMo2717b = Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsMo2717b = Void.class;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsMo2717b = Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsMo2717b = Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsMo2717b = Short.class;
                }
                break;
        }
        Intrinsics.m34620e(clsMo2717b, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsMo2717b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static final Class m39844d(InterfaceC8064d interfaceC8064d) {
        Intrinsics.checkNotNullParameter(interfaceC8064d, "<this>");
        Class clsMo2717b = ((InterfaceC8023e) interfaceC8064d).mo2717b();
        if (clsMo2717b.isPrimitive()) {
            Intrinsics.m34620e(clsMo2717b, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return clsMo2717b;
        }
        String name = clsMo2717b.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC8064d m39845e(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return C8010F.m34599b(cls);
    }
}
