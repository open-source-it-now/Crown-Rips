package p213R8;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4037y;
import p449k9.C7919c;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2174F extends AbstractC2197u implements InterfaceC2186j, InterfaceC4037y {

    /* JADX INFO: renamed from: a */
    private final TypeVariable f7344a;

    public C2174F(TypeVariable typeVariable) {
        Intrinsics.checkNotNullParameter(typeVariable, "typeVariable");
        this.f7344a = typeVariable;
    }

    @Override // p336b9.InterfaceC4037y
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public List getUpperBounds() {
        Type[] bounds = this.f7344a.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C2195s(type));
        }
        C2195s c2195s = (C2195s) CollectionsKt.m34250H0(arrayList);
        return Intrinsics.m34617b(c2195s != null ? c2195s.mo8239Q() : null, Object.class) ? CollectionsKt.m34527m() : arrayList;
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC4013a mo8235c(C7919c c7919c) {
        return mo8235c(c7919c);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2174F) && Intrinsics.m34617b(this.f7344a, ((C2174F) obj).f7344a);
    }

    @Override // p336b9.InterfaceC4016d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p336b9.InterfaceC4032t
    public C7922f getName() {
        C7922f c7922fM34180f = C7922f.m34180f(this.f7344a.getName());
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return c7922fM34180f;
    }

    public int hashCode() {
        return this.f7344a.hashCode();
    }

    @Override // p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: n */
    public boolean mo8237n() {
        return false;
    }

    public String toString() {
        return C2174F.class.getName() + ": " + this.f7344a;
    }

    @Override // p213R8.InterfaceC2186j
    /* JADX INFO: renamed from: x */
    public AnnotatedElement mo8245x() {
        TypeVariable typeVariable = this.f7344a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @Override // p213R8.InterfaceC2186j, p336b9.InterfaceC4016d
    /* JADX INFO: renamed from: c */
    public C2183g mo8235c(C7919c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        AnnotatedElement annotatedElementMo8245x = mo8245x();
        if (annotatedElementMo8245x == null || (declaredAnnotations = annotatedElementMo8245x.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC2187k.m8293a(declaredAnnotations, fqName);
    }

    @Override // p213R8.InterfaceC2186j, p336b9.InterfaceC4016d
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listM8294b;
        AnnotatedElement annotatedElementMo8245x = mo8245x();
        return (annotatedElementMo8245x == null || (declaredAnnotations = annotatedElementMo8245x.getDeclaredAnnotations()) == null || (listM8294b = AbstractC2187k.m8294b(declaredAnnotations)) == null) ? CollectionsKt.m34527m() : listM8294b;
    }
}
