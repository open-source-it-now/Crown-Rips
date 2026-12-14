package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p449k9.C7918b;
import p449k9.C7922f;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: R8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2183g extends AbstractC2197u implements InterfaceC4013a {

    /* JADX INFO: renamed from: a */
    private final Annotation f7372a;

    public C2183g(Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f7372a = annotation;
    }

    /* JADX INFO: renamed from: Q */
    public final Annotation m8284Q() {
        return this.f7372a;
    }

    @Override // p336b9.InterfaceC4013a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public C2193q mo8286b() {
        return new C2193q(AbstractC9303a.m39842b(AbstractC9303a.m39841a(this.f7372a)));
    }

    @Override // p336b9.InterfaceC4013a
    /* JADX INFO: renamed from: e */
    public Collection mo8287e() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = AbstractC9303a.m39842b(AbstractC9303a.m39841a(this.f7372a)).getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            AbstractC2184h.a aVar = AbstractC2184h.f7373b;
            Object objInvoke = method.invoke(this.f7372a, null);
            Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
            arrayList.add(aVar.m8291a(objInvoke, C7922f.m34180f(method.getName())));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2183g) && this.f7372a == ((C2183g) obj).f7372a;
    }

    @Override // p336b9.InterfaceC4013a
    /* JADX INFO: renamed from: g */
    public C7918b mo8288g() {
        return AbstractC2182f.m8276e(AbstractC9303a.m39842b(AbstractC9303a.m39841a(this.f7372a)));
    }

    public int hashCode() {
        return System.identityHashCode(this.f7372a);
    }

    @Override // p336b9.InterfaceC4013a
    /* JADX INFO: renamed from: i */
    public boolean mo8289i() {
        return false;
    }

    public String toString() {
        return C2183g.class.getName() + ": " + this.f7372a;
    }

    @Override // p336b9.InterfaceC4013a
    /* JADX INFO: renamed from: w */
    public boolean mo8290w() {
        return false;
    }
}
