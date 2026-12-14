package p030C5;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: C5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0313b {

    /* JADX INFO: renamed from: a */
    static final Type[] f1203a = new Type[0];

    /* JADX INFO: renamed from: C5.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final Type f1204a;

        public a(Type type) {
            this.f1204a = AbstractC0313b.m1171b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && AbstractC0313b.m1175f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f1204a;
        }

        public int hashCode() {
            return this.f1204a.hashCode();
        }

        public String toString() {
            return AbstractC0313b.m1190u(this.f1204a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: renamed from: C5.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final Type f1205a;

        /* JADX INFO: renamed from: b */
        private final Type f1206b;

        /* JADX INFO: renamed from: c */
        private final Type[] f1207c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z10 = true;
                boolean z11 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z11) {
                    z10 = false;
                }
                AbstractC0312a.m1168a(z10);
            }
            this.f1205a = type == null ? null : AbstractC0313b.m1171b(type);
            this.f1206b = AbstractC0313b.m1171b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f1207c = typeArr2;
            int length = typeArr2.length;
            for (int i10 = 0; i10 < length; i10++) {
                AbstractC0312a.m1169b(this.f1207c[i10]);
                AbstractC0313b.m1172c(this.f1207c[i10]);
                Type[] typeArr3 = this.f1207c;
                typeArr3[i10] = AbstractC0313b.m1171b(typeArr3[i10]);
            }
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && AbstractC0313b.m1175f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f1207c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f1205a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f1206b;
        }

        public int hashCode() {
            return AbstractC0313b.m1182m(this.f1205a) ^ (Arrays.hashCode(this.f1207c) ^ this.f1206b.hashCode());
        }

        public String toString() {
            int length = this.f1207c.length;
            if (length == 0) {
                return AbstractC0313b.m1190u(this.f1206b);
            }
            StringBuilder sb2 = new StringBuilder((length + 1) * 30);
            sb2.append(AbstractC0313b.m1190u(this.f1206b));
            sb2.append("<");
            sb2.append(AbstractC0313b.m1190u(this.f1207c[0]));
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(", ");
                sb2.append(AbstractC0313b.m1190u(this.f1207c[i10]));
            }
            sb2.append(">");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: C5.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        private final Type f1208a;

        /* JADX INFO: renamed from: b */
        private final Type f1209b;

        public c(Type[] typeArr, Type[] typeArr2) {
            AbstractC0312a.m1168a(typeArr2.length <= 1);
            AbstractC0312a.m1168a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                AbstractC0312a.m1169b(typeArr[0]);
                AbstractC0313b.m1172c(typeArr[0]);
                this.f1209b = null;
                this.f1208a = AbstractC0313b.m1171b(typeArr[0]);
                return;
            }
            AbstractC0312a.m1169b(typeArr2[0]);
            AbstractC0313b.m1172c(typeArr2[0]);
            AbstractC0312a.m1168a(typeArr[0] == Object.class);
            this.f1209b = AbstractC0313b.m1171b(typeArr2[0]);
            this.f1208a = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && AbstractC0313b.m1175f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f1209b;
            return type != null ? new Type[]{type} : AbstractC0313b.f1203a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f1208a};
        }

        public int hashCode() {
            Type type = this.f1209b;
            return (this.f1208a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
        }

        public String toString() {
            if (this.f1209b != null) {
                return "? super " + AbstractC0313b.m1190u(this.f1209b);
            }
            if (this.f1208a == Object.class) {
                return "?";
            }
            return "? extends " + AbstractC0313b.m1190u(this.f1208a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static GenericArrayType m1170a(Type type) {
        return new a(type);
    }

    /* JADX INFO: renamed from: b */
    public static Type m1171b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(m1171b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: c */
    static void m1172c(Type type) {
        AbstractC0312a.m1168a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* JADX INFO: renamed from: d */
    private static Class m1173d(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static boolean m1174e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m1175f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m1174e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m1175f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: g */
    public static Type m1176g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: h */
    public static Type m1177h(Type type, Class cls) {
        Type typeM1181l = m1181l(type, cls, Collection.class);
        if (typeM1181l instanceof WildcardType) {
            typeM1181l = ((WildcardType) typeM1181l).getUpperBounds()[0];
        }
        return typeM1181l instanceof ParameterizedType ? ((ParameterizedType) typeM1181l).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX INFO: renamed from: i */
    static Type m1178i(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                Class<?> cls3 = interfaces[i10];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i10];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m1178i(cls.getGenericInterfaces()[i10], interfaces[i10], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m1178i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: j */
    public static Type[] m1179j(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM1181l = m1181l(type, cls, Map.class);
        return typeM1181l instanceof ParameterizedType ? ((ParameterizedType) typeM1181l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: k */
    public static Class m1180k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            AbstractC0312a.m1168a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m1180k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m1180k(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: l */
    static Type m1181l(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        AbstractC0312a.m1168a(cls2.isAssignableFrom(cls));
        return m1185p(type, cls, m1178i(type, cls, cls2));
    }

    /* JADX INFO: renamed from: m */
    static int m1182m(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    private static int m1183n(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: o */
    public static ParameterizedType m1184o(Type type, Type type2, Type... typeArr) {
        return new b(type, type2, typeArr);
    }

    /* JADX INFO: renamed from: p */
    public static Type m1185p(Type type, Class cls, Type type2) {
        return m1186q(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3 A[EDGE_INSN: B:49:0x00c3->B:55:0x00d9 BREAK  A[LOOP:0: B:3:0x0001->B:61:?]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x009a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX INFO: renamed from: q */
    private static Type m1186q(Type type, Class cls, Type type2, Map map) {
        int i10;
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM1186q;
        Type typeM1186q2;
        Type typeM1186q3;
        boolean z10;
        Type[] actualTypeArguments;
        int length;
        Type typeM1184o;
        Type typeM1186q4;
        Type genericComponentType;
        Type typeM1186q5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                type2 = m1188s(typeM1186q);
                                break;
                            }
                            typeM1186q2 = m1186q(type, cls, lowerBounds[0], map);
                            if (typeM1186q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m1189t(typeM1186q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeM1186q3 = m1186q(type, cls, ownerType, map);
                        z10 = !m1174e(typeM1186q3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        for (i10 = 0; i10 < length; i10++) {
                            typeM1186q4 = m1186q(type, cls, actualTypeArguments[i10], map);
                            if (m1174e(typeM1186q4, actualTypeArguments[i10])) {
                                if (!z10) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z10 = true;
                                }
                                actualTypeArguments[i10] = typeM1186q4;
                            }
                        }
                        if (z10) {
                            break;
                        }
                        typeM1184o = m1184o(typeM1186q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM1184o;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM1186q5 = m1186q(type, cls, genericComponentType, map);
                    if (m1174e(genericComponentType, typeM1186q5)) {
                        typeM1184o = m1170a(typeM1186q5);
                        type2 = typeM1184o;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeM1186q = m1186q(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    type2 = m1188s(typeM1186q);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeM1186q2 = m1186q(type, cls, lowerBounds[0], map);
                            if (typeM1186q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m1189t(typeM1186q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeM1186q3 = m1186q(type, cls, ownerType2, map);
                        z10 = !m1174e(typeM1186q3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i10 < length) {
                            typeM1186q4 = m1186q(type, cls, actualTypeArguments[i10], map);
                            if (m1174e(typeM1186q4, actualTypeArguments[i10])) {
                                if (!z10) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z10 = true;
                                }
                                actualTypeArguments[i10] = typeM1186q4;
                            }
                        }
                        if (z10) {
                            break;
                        }
                        typeM1184o = m1184o(typeM1186q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM1184o;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM1186q5 = m1186q(type, cls, genericComponentType, map);
                    if (m1174e(genericComponentType, typeM1186q5)) {
                        break;
                    }
                    typeM1184o = m1170a(typeM1186q5);
                    type2 = typeM1184o;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM1186q6 = m1186q(type, cls, componentType, map);
                if (!m1174e(componentType, typeM1186q6)) {
                    typeM1184o = m1170a(typeM1186q6);
                    type2 = typeM1184o;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = m1187r(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    /* JADX INFO: renamed from: r */
    static Type m1187r(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM1173d = m1173d(typeVariable);
        if (clsM1173d != null) {
            Type typeM1178i = m1178i(type, cls, clsM1173d);
            if (typeM1178i instanceof ParameterizedType) {
                return ((ParameterizedType) typeM1178i).getActualTypeArguments()[m1183n(clsM1173d.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: s */
    public static WildcardType m1188s(Type type) {
        return new c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f1203a);
    }

    /* JADX INFO: renamed from: t */
    public static WildcardType m1189t(Type type) {
        return new c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* JADX INFO: renamed from: u */
    public static String m1190u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
