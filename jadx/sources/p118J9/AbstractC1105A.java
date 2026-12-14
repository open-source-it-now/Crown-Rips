package p118J9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1434z;

/* JADX INFO: renamed from: J9.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1105A implements InterfaceC1111f {

    /* JADX INFO: renamed from: a */
    private final String f3557a;

    /* JADX INFO: renamed from: J9.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1105A {

        /* JADX INFO: renamed from: b */
        private final int f3558b;

        public a(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i10);
            sb2.append(" value parameter");
            sb2.append(i10 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f3558b = i10;
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo2278h().size() >= this.f3558b;
        }
    }

    /* JADX INFO: renamed from: J9.A$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1105A {

        /* JADX INFO: renamed from: b */
        private final int f3559b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f3559b = i10;
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo2278h().size() == this.f3559b;
        }
    }

    /* JADX INFO: renamed from: J9.A$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1105A {

        /* JADX INFO: renamed from: b */
        public static final c f3560b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo2278h().isEmpty();
        }
    }

    /* JADX INFO: renamed from: J9.A$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1105A {

        /* JADX INFO: renamed from: b */
        public static final d f3561b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // p118J9.InterfaceC1111f
        /* JADX INFO: renamed from: b */
        public boolean mo4211b(InterfaceC1434z functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo2278h().size() == 1;
        }
    }

    public /* synthetic */ AbstractC1105A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p118J9.InterfaceC1111f
    /* JADX INFO: renamed from: a */
    public String mo4210a(InterfaceC1434z interfaceC1434z) {
        return InterfaceC1111f.a.m4224a(this, interfaceC1434z);
    }

    @Override // p118J9.InterfaceC1111f
    public String getDescription() {
        return this.f3557a;
    }

    private AbstractC1105A(String str) {
        this.f3557a = str;
    }
}
