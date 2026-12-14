package p637z9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p399g9.AbstractC6691b;
import p449k9.C7919c;
import p474m9.AbstractC8296i;
import p474m9.C8294g;
import p611x9.AbstractC9357a;

/* JADX INFO: renamed from: z9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9506a extends AbstractC9357a {

    /* JADX INFO: renamed from: r */
    public static final C9506a f35494r = new C9506a();

    /* JADX WARN: Illegal instructions before constructor call */
    private C9506a() {
        C8294g c8294gM35659d = C8294g.m35659d();
        AbstractC6691b.m29444a(c8294gM35659d);
        Intrinsics.checkNotNullExpressionValue(c8294gM35659d, "apply(...)");
        AbstractC8296i.f packageFqName = AbstractC6691b.f26183a;
        Intrinsics.checkNotNullExpressionValue(packageFqName, "packageFqName");
        AbstractC8296i.f constructorAnnotation = AbstractC6691b.f26185c;
        Intrinsics.checkNotNullExpressionValue(constructorAnnotation, "constructorAnnotation");
        AbstractC8296i.f classAnnotation = AbstractC6691b.f26184b;
        Intrinsics.checkNotNullExpressionValue(classAnnotation, "classAnnotation");
        AbstractC8296i.f functionAnnotation = AbstractC6691b.f26186d;
        Intrinsics.checkNotNullExpressionValue(functionAnnotation, "functionAnnotation");
        AbstractC8296i.f propertyAnnotation = AbstractC6691b.f26187e;
        Intrinsics.checkNotNullExpressionValue(propertyAnnotation, "propertyAnnotation");
        AbstractC8296i.f propertyGetterAnnotation = AbstractC6691b.f26188f;
        Intrinsics.checkNotNullExpressionValue(propertyGetterAnnotation, "propertyGetterAnnotation");
        AbstractC8296i.f propertySetterAnnotation = AbstractC6691b.f26189g;
        Intrinsics.checkNotNullExpressionValue(propertySetterAnnotation, "propertySetterAnnotation");
        AbstractC8296i.f enumEntryAnnotation = AbstractC6691b.f26191i;
        Intrinsics.checkNotNullExpressionValue(enumEntryAnnotation, "enumEntryAnnotation");
        AbstractC8296i.f compileTimeValue = AbstractC6691b.f26190h;
        Intrinsics.checkNotNullExpressionValue(compileTimeValue, "compileTimeValue");
        AbstractC8296i.f parameterAnnotation = AbstractC6691b.f26192j;
        Intrinsics.checkNotNullExpressionValue(parameterAnnotation, "parameterAnnotation");
        AbstractC8296i.f typeAnnotation = AbstractC6691b.f26193k;
        Intrinsics.checkNotNullExpressionValue(typeAnnotation, "typeAnnotation");
        AbstractC8296i.f typeParameterAnnotation = AbstractC6691b.f26194l;
        Intrinsics.checkNotNullExpressionValue(typeParameterAnnotation, "typeParameterAnnotation");
        super(c8294gM35659d, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: s */
    private final String m40373s(C7919c c7919c) {
        if (c7919c.m34149c()) {
            return "default-package";
        }
        String strM34183b = c7919c.m34152f().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    /* JADX INFO: renamed from: q */
    public final String m40374q(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return m40373s(fqName) + ".kotlin_builtins";
    }

    /* JADX INFO: renamed from: r */
    public final String m40375r(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return StringsKt.m35008D(fqName.m34147a(), '.', '/', false, 4, null) + '/' + m40374q(fqName);
    }
}
