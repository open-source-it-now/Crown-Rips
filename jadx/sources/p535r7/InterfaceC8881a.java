package p535r7;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6753k;

/* JADX INFO: renamed from: r7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8881a {

    /* JADX INFO: renamed from: r7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC8881a {

        /* JADX INFO: renamed from: a */
        private final Class f33249a;

        /* JADX INFO: renamed from: b */
        private final boolean f33250b;

        /* JADX INFO: renamed from: c */
        private final C6753k f33251c;

        /* JADX INFO: renamed from: d */
        private final List f33252d;

        public a(Class jClass, boolean z10, C6753k c6753k, List params) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            Intrinsics.checkNotNullParameter(params, "params");
            this.f33249a = jClass;
            this.f33250b = z10;
            this.f33251c = c6753k;
            this.f33252d = params;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: a */
        public boolean mo38002a() {
            return this.f33250b;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: b */
        public Class mo38003b() {
            return this.f33249a;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: c */
        public C6753k mo38004c() {
            return this.f33251c;
        }

        /* JADX INFO: renamed from: d */
        public final List m38005d() {
            return this.f33252d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f33249a, aVar.f33249a) && this.f33250b == aVar.f33250b && Intrinsics.m34617b(this.f33251c, aVar.f33251c) && Intrinsics.m34617b(this.f33252d, aVar.f33252d);
        }

        public int hashCode() {
            int iHashCode = ((this.f33249a.hashCode() * 31) + Boolean.hashCode(this.f33250b)) * 31;
            C6753k c6753k = this.f33251c;
            return ((iHashCode + (c6753k == null ? 0 : c6753k.hashCode())) * 31) + this.f33252d.hashCode();
        }

        public String toString() {
            return "Parameterized(jClass=" + this.f33249a + ", isNullable=" + this.f33250b + ", introspection=" + this.f33251c + ", params=" + this.f33252d + ")";
        }
    }

    /* JADX INFO: renamed from: r7.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC8881a {

        /* JADX INFO: renamed from: a */
        private final Class f33253a;

        /* JADX INFO: renamed from: b */
        private final boolean f33254b;

        /* JADX INFO: renamed from: c */
        private final C6753k f33255c;

        public b(Class jClass, boolean z10, C6753k c6753k) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            this.f33253a = jClass;
            this.f33254b = z10;
            this.f33255c = c6753k;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: a */
        public boolean mo38002a() {
            return this.f33254b;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: b */
        public Class mo38003b() {
            return this.f33253a;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: c */
        public C6753k mo38004c() {
            return this.f33255c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(this.f33253a, bVar.f33253a) && this.f33254b == bVar.f33254b && Intrinsics.m34617b(this.f33255c, bVar.f33255c);
        }

        public int hashCode() {
            int iHashCode = ((this.f33253a.hashCode() * 31) + Boolean.hashCode(this.f33254b)) * 31;
            C6753k c6753k = this.f33255c;
            return iHashCode + (c6753k == null ? 0 : c6753k.hashCode());
        }

        public String toString() {
            return "Simple(jClass=" + this.f33253a + ", isNullable=" + this.f33254b + ", introspection=" + this.f33255c + ")";
        }
    }

    /* JADX INFO: renamed from: r7.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC8881a {

        /* JADX INFO: renamed from: a */
        public static final c f33256a = new c();

        /* JADX INFO: renamed from: b */
        private static final Class f33257b = Object.class;

        /* JADX INFO: renamed from: c */
        private static final boolean f33258c = true;

        /* JADX INFO: renamed from: d */
        private static final C6753k f33259d = null;

        private c() {
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: a */
        public boolean mo38002a() {
            return f33258c;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: b */
        public Class mo38003b() {
            return f33257b;
        }

        @Override // p535r7.InterfaceC8881a
        /* JADX INFO: renamed from: c */
        public C6753k mo38004c() {
            return f33259d;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo38002a();

    /* JADX INFO: renamed from: b */
    Class mo38003b();

    /* JADX INFO: renamed from: c */
    C6753k mo38004c();
}
