package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8082v implements WildcardType, Type {

    /* JADX INFO: renamed from: c */
    public static final a f30808c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C8082v f30809d = new C8082v(null, null);

    /* JADX INFO: renamed from: a */
    private final Type f30810a;

    /* JADX INFO: renamed from: b */
    private final Type f30811b;

    /* JADX INFO: renamed from: kotlin.reflect.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8082v m34745a() {
            return C8082v.f30809d;
        }

        private a() {
        }
    }

    public C8082v(Type type, Type type2) {
        this.f30810a = type;
        this.f30811b = type2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f30811b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        if (this.f30811b != null) {
            return "? super " + AbstractC8081u.m34742h(this.f30811b);
        }
        Type type = this.f30810a;
        if (type == null || Intrinsics.m34617b(type, Object.class)) {
            return "?";
        }
        return "? extends " + AbstractC8081u.m34742h(this.f30810a);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        Type type = this.f30810a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public int hashCode() {
        return Arrays.hashCode(getLowerBounds()) ^ Arrays.hashCode(getUpperBounds());
    }

    public String toString() {
        return getTypeName();
    }
}
