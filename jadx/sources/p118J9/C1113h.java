package p118J9;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p141L8.InterfaceC1434z;
import p449k9.C7922f;

/* JADX INFO: renamed from: J9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1113h {

    /* JADX INFO: renamed from: a */
    private final C7922f f3573a;

    /* JADX INFO: renamed from: b */
    private final Regex f3574b;

    /* JADX INFO: renamed from: c */
    private final Collection f3575c;

    /* JADX INFO: renamed from: d */
    private final Function1 f3576d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1111f[] f3577e;

    /* JADX INFO: renamed from: J9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f3578a = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1434z interfaceC1434z) {
            Intrinsics.checkNotNullParameter(interfaceC1434z, "<this>");
            return null;
        }
    }

    /* JADX INFO: renamed from: J9.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final b f3579a = new b();

        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1434z interfaceC1434z) {
            Intrinsics.checkNotNullParameter(interfaceC1434z, "<this>");
            return null;
        }
    }

    /* JADX INFO: renamed from: J9.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final c f3580a = new c();

        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(InterfaceC1434z interfaceC1434z) {
            Intrinsics.checkNotNullParameter(interfaceC1434z, "<this>");
            return null;
        }
    }

    private C1113h(C7922f c7922f, Regex regex, Collection collection, Function1 function1, InterfaceC1111f... interfaceC1111fArr) {
        this.f3573a = c7922f;
        this.f3574b = regex;
        this.f3575c = collection;
        this.f3576d = function1;
        this.f3577e = interfaceC1111fArr;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1112g m4226a(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        for (InterfaceC1111f interfaceC1111f : this.f3577e) {
            String strMo4210a = interfaceC1111f.mo4210a(functionDescriptor);
            if (strMo4210a != null) {
                return new AbstractC1112g.b(strMo4210a);
            }
        }
        String str = (String) this.f3576d.invoke(functionDescriptor);
        return str != null ? new AbstractC1112g.b(str) : AbstractC1112g.c.f3572b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4227b(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        if (this.f3573a != null && !Intrinsics.m34617b(functionDescriptor.getName(), this.f3573a)) {
            return false;
        }
        if (this.f3574b != null) {
            String strM34183b = functionDescriptor.getName().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            if (!this.f3574b.m34834d(strM34183b)) {
                return false;
            }
        }
        Collection collection = this.f3575c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ C1113h(C7922f c7922f, InterfaceC1111f[] interfaceC1111fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7922f, interfaceC1111fArr, (i10 & 4) != 0 ? a.f3578a : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1113h(C7922f name, InterfaceC1111f[] checks, Function1 additionalChecks) {
        this(name, (Regex) null, (Collection) null, additionalChecks, (InterfaceC1111f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C1113h(Regex regex, InterfaceC1111f[] interfaceC1111fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, interfaceC1111fArr, (i10 & 4) != 0 ? b.f3579a : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1113h(Regex regex, InterfaceC1111f[] checks, Function1 additionalChecks) {
        this((C7922f) null, regex, (Collection) null, additionalChecks, (InterfaceC1111f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C1113h(Collection collection, InterfaceC1111f[] interfaceC1111fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, interfaceC1111fArr, (i10 & 4) != 0 ? c.f3580a : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1113h(Collection nameList, InterfaceC1111f[] checks, Function1 additionalChecks) {
        this((C7922f) null, (Regex) null, nameList, additionalChecks, (InterfaceC1111f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.checkNotNullParameter(nameList, "nameList");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(additionalChecks, "additionalChecks");
    }
}
