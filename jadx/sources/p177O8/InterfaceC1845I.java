package p177O8;

import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.C1366G;
import p141L8.InterfaceC1380V;
import p449k9.C7919c;

/* JADX INFO: renamed from: O8.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1845I {

    /* JADX INFO: renamed from: a */
    public static final a f6555a = a.f6556a;

    /* JADX INFO: renamed from: O8.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f6556a = new a();

        /* JADX INFO: renamed from: b */
        private static final C1366G f6557b = new C1366G("PackageViewDescriptorFactory");

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C1366G m7118a() {
            return f6557b;
        }
    }

    /* JADX INFO: renamed from: O8.I$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC1845I {

        /* JADX INFO: renamed from: b */
        public static final b f6558b = new b();

        private b() {
        }

        @Override // p177O8.InterfaceC1845I
        /* JADX INFO: renamed from: a */
        public InterfaceC1380V mo7117a(C1842F module, C7919c fqName, InterfaceC0205n storageManager) {
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            return new C1884x(module, fqName, storageManager);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1380V mo7117a(C1842F c1842f, C7919c c7919c, InterfaceC0205n interfaceC0205n);
}
