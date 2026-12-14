package p118J9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: J9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1116k implements InterfaceC1111f {

    /* JADX INFO: renamed from: a */
    private final String f3584a;

    /* JADX INFO: renamed from: J9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1116k {

        /* JADX INFO: renamed from: b */
        public static final a f3585b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo2274b0() != null;
        }
    }

    /* JADX INFO: renamed from: J9.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1116k {

        /* JADX INFO: renamed from: b */
        public static final b f3586b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo2274b0() == null && functionDescriptor.mo2279h0() == null) ? false : true;
        }
    }

    public /* synthetic */ AbstractC1116k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: a */
    public String mo4210a(InterfaceC1434z interfaceC1434z) {
        return InterfaceC1111f.a.m4224a(this, interfaceC1434z);
    }

    @Override // p118J9.InterfaceC1111f
    public String getDescription() {
        return this.f3584a;
    }

    private AbstractC1116k(String str) {
        this.f3584a = str;
    }
}
