package kotlin.reflect;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.C7972o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8079s implements ParameterizedType, Type {

    /* JADX INFO: renamed from: a */
    private final Class f30801a;

    /* JADX INFO: renamed from: b */
    private final Type f30802b;

    /* JADX INFO: renamed from: c */
    private final Type[] f30803c;

    /* JADX INFO: renamed from: kotlin.reflect.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final /* synthetic */ class a extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f30804a = new a();

        a() {
            super(1, AbstractC8081u.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(Type p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return AbstractC8081u.m34742h(p10);
        }
    }

    public C8079s(Class rawType, Type type, List typeArguments) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        this.f30801a = rawType;
        this.f30802b = type;
        this.f30803c = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return Intrinsics.m34617b(this.f30801a, parameterizedType.getRawType()) && Intrinsics.m34617b(this.f30802b, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f30803c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f30802b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f30801a;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f30802b;
        if (type != null) {
            sb2.append(AbstractC8081u.m34742h(type));
            sb2.append("$");
            sb2.append(this.f30801a.getSimpleName());
        } else {
            sb2.append(AbstractC8081u.m34742h(this.f30801a));
        }
        Type[] typeArr = this.f30803c;
        if (!(typeArr.length == 0)) {
            C7972o.m34478X(typeArr, sb2, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? "..." : null, (50 & 64) != 0 ? null : a.f30804a);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.f30801a.hashCode();
        Type type = this.f30802b;
        return Arrays.hashCode(getActualTypeArguments()) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public String toString() {
        return getTypeName();
    }
}
