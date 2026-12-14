package p213R8;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4036x;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: R8.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2173E implements InterfaceC4036x {

    /* JADX INFO: renamed from: a */
    public static final a f7343a = new a(null);

    /* JADX INFO: renamed from: R8.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2173E m8243a(Type type) {
            Intrinsics.checkNotNullParameter(type, "type");
            boolean z10 = type instanceof Class;
            if (z10) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C2171C(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z10 && ((Class) type).isArray())) {
                return new C2189m(type);
            }
            return type instanceof WildcardType ? new C2176H((WildcardType) type) : new C2195s(type);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Q */
    protected abstract Type mo8239Q();

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public InterfaceC4013a mo8235c(C7919c fqName) {
        Object obj;
        Object next;
        C7918b c7918bMo8288g;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = getAnnotations().iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                c7918bMo8288g = ((InterfaceC4013a) next).mo8288g();
            }
            return (InterfaceC4013a) obj;
        } while (!Intrinsics.m34617b(c7918bMo8288g != null ? c7918bMo8288g.m34135a() : null, fqName));
        obj = next;
        return (InterfaceC4013a) obj;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AbstractC2173E) && Intrinsics.m34617b(mo8239Q(), ((AbstractC2173E) obj).mo8239Q());
    }

    public int hashCode() {
        return mo8239Q().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + mo8239Q();
    }
}
