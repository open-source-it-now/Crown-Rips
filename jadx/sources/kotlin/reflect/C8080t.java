package kotlin.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8207l;

/* JADX INFO: renamed from: kotlin.reflect.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8080t implements TypeVariable, Type {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8076p f30805a;

    public C8080t(InterfaceC8076p typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.f30805a = typeParameter;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) obj;
        return Intrinsics.m34617b(getName(), typeVariable.getName()) && Intrinsics.m34617b(getGenericDeclaration(), typeVariable.getGenericDeclaration());
    }

    @Override // java.lang.reflect.TypeVariable
    public Type[] getBounds() {
        List upperBounds = this.f30805a.getUpperBounds();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC8081u.m34737c((InterfaceC8075o) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public GenericDeclaration getGenericDeclaration() {
        throw new C8207l("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f30805a));
    }

    @Override // java.lang.reflect.TypeVariable
    public String getName() {
        return this.f30805a.getName();
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getGenericDeclaration().hashCode() ^ getName().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
