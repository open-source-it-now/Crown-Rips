package p409h8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6758p {

    /* JADX INFO: renamed from: h8.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a implements InterfaceC6758p {

        /* JADX INFO: renamed from: a */
        private final C6757o f26757a;

        /* JADX INFO: renamed from: b */
        private final boolean f26758b;

        /* JADX INFO: renamed from: c */
        private final C6753k f26759c;

        /* JADX INFO: renamed from: h8.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9611a extends a {

            /* JADX INFO: renamed from: d */
            private final List f26760d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9611a(C6757o pType, boolean z10, List parameters, C6753k c6753k) {
                super(pType, z10, c6753k);
                Intrinsics.checkNotNullParameter(pType, "pType");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                this.f26760d = parameters;
            }

            /* JADX INFO: renamed from: d */
            public final List m29604d() {
                return this.f26760d;
            }
        }

        public a(C6757o pType, boolean z10, C6753k c6753k) {
            Intrinsics.checkNotNullParameter(pType, "pType");
            this.f26757a = pType;
            this.f26758b = z10;
            this.f26759c = c6753k;
        }

        /* JADX INFO: renamed from: a */
        public final C6753k m29601a() {
            return this.f26759c;
        }

        /* JADX INFO: renamed from: b */
        public final C6757o m29602b() {
            return this.f26757a;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m29603c() {
            return this.f26758b;
        }
    }

    /* JADX INFO: renamed from: h8.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC6758p {

        /* JADX INFO: renamed from: a */
        public static final b f26761a = new b();

        private b() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1822121781;
        }

        public String toString() {
            return "Star";
        }
    }
}
