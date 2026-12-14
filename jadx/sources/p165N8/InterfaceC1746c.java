package p165N8;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;

/* JADX INFO: renamed from: N8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1746c {

    /* JADX INFO: renamed from: N8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC1746c {

        /* JADX INFO: renamed from: a */
        public static final a f5762a = new a();

        private a() {
        }

        @Override // p165N8.InterfaceC1746c
        /* JADX INFO: renamed from: a */
        public boolean mo4753a(InterfaceC1393e classDescriptor, InterfaceC1398g0 functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: renamed from: N8.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC1746c {

        /* JADX INFO: renamed from: a */
        public static final b f5763a = new b();

        private b() {
        }

        @Override // p165N8.InterfaceC1746c
        /* JADX INFO: renamed from: a */
        public boolean mo4753a(InterfaceC1393e classDescriptor, InterfaceC1398g0 functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().mo188C0(AbstractC1747d.m6828a());
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo4753a(InterfaceC1393e interfaceC1393e, InterfaceC1398g0 interfaceC1398g0);
}
