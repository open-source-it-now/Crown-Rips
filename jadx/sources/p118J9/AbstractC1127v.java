package p118J9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1434z;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: J9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1127v implements InterfaceC1111f {

    /* JADX INFO: renamed from: a */
    private final String f3659a;

    /* JADX INFO: renamed from: b */
    private final Function1 f3660b;

    /* JADX INFO: renamed from: c */
    private final String f3661c;

    /* JADX INFO: renamed from: J9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1127v {

        /* JADX INFO: renamed from: d */
        public static final a f3662d = new a();

        private a() {
            super("Boolean", C1126u.f3658a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final AbstractC0367S m4246c(AbstractC0989i abstractC0989i) {
            Intrinsics.checkNotNullParameter(abstractC0989i, "<this>");
            AbstractC0382d0 abstractC0382d0M3787o = abstractC0989i.m3787o();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3787o, "getBooleanType(...)");
            return abstractC0382d0M3787o;
        }
    }

    /* JADX INFO: renamed from: J9.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1127v {

        /* JADX INFO: renamed from: d */
        public static final b f3663d = new b();

        private b() {
            super("Int", C1128w.f3665a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final AbstractC0367S m4248c(AbstractC0989i abstractC0989i) {
            Intrinsics.checkNotNullParameter(abstractC0989i, "<this>");
            AbstractC0382d0 abstractC0382d0M3758E = abstractC0989i.m3758E();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3758E, "getIntType(...)");
            return abstractC0382d0M3758E;
        }
    }

    /* JADX INFO: renamed from: J9.v$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1127v {

        /* JADX INFO: renamed from: d */
        public static final c f3664d = new c();

        private c() {
            super("Unit", C1129x.f3666a, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final AbstractC0367S m4250c(AbstractC0989i abstractC0989i) {
            Intrinsics.checkNotNullParameter(abstractC0989i, "<this>");
            AbstractC0382d0 abstractC0382d0M3777a0 = abstractC0989i.m3777a0();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3777a0, "getUnitType(...)");
            return abstractC0382d0M3777a0;
        }
    }

    public /* synthetic */ AbstractC1127v(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: a */
    public String mo4210a(InterfaceC1434z interfaceC1434z) {
        return InterfaceC1111f.a.m4224a(this, interfaceC1434z);
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: b */
    public boolean mo4211b(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Intrinsics.m34617b(functionDescriptor.getReturnType(), this.f3660b.invoke(AbstractC9005e.m38595m(functionDescriptor)));
    }

    @Override // p118J9.InterfaceC1111f
    public String getDescription() {
        return this.f3661c;
    }

    private AbstractC1127v(String str, Function1 function1) {
        this.f3659a = str;
        this.f3660b = function1;
        this.f3661c = "must return " + str;
    }
}
