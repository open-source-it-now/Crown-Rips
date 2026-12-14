package p586v9;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;

/* JADX INFO: renamed from: v9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9262k extends InterfaceC9265n {

    /* JADX INFO: renamed from: a */
    public static final a f34823a = a.f34824a;

    /* JADX INFO: renamed from: v9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f34824a = new a();

        /* JADX INFO: renamed from: b */
        private static final Function1 f34825b = C9261j.f34822a;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final boolean m39733a(C7922f it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return true;
        }

        /* JADX INFO: renamed from: c */
        public final Function1 m39735c() {
            return f34825b;
        }
    }

    /* JADX INFO: renamed from: v9.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC9263l {

        /* JADX INFO: renamed from: b */
        public static final b f34826b = new b();

        private b() {
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: b */
        public Set mo292b() {
            return AbstractC7953V.m34364e();
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: d */
        public Set mo293d() {
            return AbstractC7953V.m34364e();
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: g */
        public Set mo294g() {
            return AbstractC7953V.m34364e();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection mo256a(C7922f c7922f, InterfaceC2378b interfaceC2378b);

    /* JADX INFO: renamed from: b */
    Set mo292b();

    /* JADX INFO: renamed from: c */
    Collection mo257c(C7922f c7922f, InterfaceC2378b interfaceC2378b);

    /* JADX INFO: renamed from: d */
    Set mo293d();

    /* JADX INFO: renamed from: g */
    Set mo294g();
}
