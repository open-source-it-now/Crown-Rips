package p213R8;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4021i;
import p336b9.InterfaceC4022j;
import p449k9.C7919c;

/* JADX INFO: renamed from: R8.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2195s extends AbstractC2173E implements InterfaceC4022j {

    /* JADX INFO: renamed from: b */
    private final Type f7391b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4021i f7392c;

    public C2195s(Type reflectType) {
        InterfaceC4021i c2193q;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f7391b = reflectType;
        Type typeMo8239Q = mo8239Q();
        if (typeMo8239Q instanceof Class) {
            c2193q = new C2193q((Class) typeMo8239Q);
        } else if (typeMo8239Q instanceof TypeVariable) {
            c2193q = new C2174F((TypeVariable) typeMo8239Q);
        } else {
            if (!(typeMo8239Q instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo8239Q.getClass() + "): " + typeMo8239Q);
            }
            Type rawType = ((ParameterizedType) typeMo8239Q).getRawType();
            Intrinsics.m34620e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            c2193q = new C2193q((Class) rawType);
        }
        this.f7392c = c2193q;
    }

    @Override // p336b9.InterfaceC4022j
    /* JADX INFO: renamed from: F */
    public List mo8334F() {
        List listM8279h = AbstractC2182f.m8279h(mo8239Q());
        AbstractC2173E.a aVar = AbstractC2173E.f7343a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM8279h, 10));
        Iterator it = listM8279h.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.m8243a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p213R8.AbstractC2173E
    /* JADX INFO: renamed from: Q */
    public Type mo8239Q() {
        return this.f7391b;
    }

    @Override // p213R8.AbstractC2173E, p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public InterfaceC4013a mo8235c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // p336b9.InterfaceC4016d
    public Collection getAnnotations() {
        return CollectionsKt.m34527m();
    }

    @Override // p336b9.InterfaceC4022j
    /* JADX INFO: renamed from: j */
    public InterfaceC4021i mo8335j() {
        return this.f7392c;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    @Override // p336b9.InterfaceC4022j
    /* JADX INFO: renamed from: q */
    public String mo8336q() {
        return mo8239Q().toString();
    }

    @Override // p336b9.InterfaceC4022j
    /* JADX INFO: renamed from: y */
    public boolean mo8337y() {
        Type typeMo8239Q = mo8239Q();
        if (typeMo8239Q instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeMo8239Q).getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p336b9.InterfaceC4022j
    /* JADX INFO: renamed from: z */
    public String mo8338z() {
        throw new UnsupportedOperationException("Type not found: " + mo8239Q());
    }
}
