package p436j9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7798d {

    /* JADX INFO: renamed from: j9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7798d {

        /* JADX INFO: renamed from: a */
        private final String f30155a;

        /* JADX INFO: renamed from: b */
        private final String f30156b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name, String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f30155a = name;
            this.f30156b = desc;
        }

        @Override // p436j9.AbstractC7798d
        /* JADX INFO: renamed from: a */
        public String mo33908a() {
            return m33912e() + ':' + m33911d();
        }

        /* JADX INFO: renamed from: b */
        public final String m33909b() {
            return this.f30155a;
        }

        /* JADX INFO: renamed from: c */
        public final String m33910c() {
            return this.f30156b;
        }

        /* JADX INFO: renamed from: d */
        public String m33911d() {
            return this.f30156b;
        }

        /* JADX INFO: renamed from: e */
        public String m33912e() {
            return this.f30155a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f30155a, aVar.f30155a) && Intrinsics.m34617b(this.f30156b, aVar.f30156b);
        }

        public int hashCode() {
            return (this.f30155a.hashCode() * 31) + this.f30156b.hashCode();
        }
    }

    /* JADX INFO: renamed from: j9.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC7798d {

        /* JADX INFO: renamed from: a */
        private final String f30157a;

        /* JADX INFO: renamed from: b */
        private final String f30158b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name, String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f30157a = name;
            this.f30158b = desc;
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ b m33913c(b bVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f30157a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f30158b;
            }
            return bVar.m33914b(str, str2);
        }

        @Override // p436j9.AbstractC7798d
        /* JADX INFO: renamed from: a */
        public String mo33908a() {
            return m33916e() + m33915d();
        }

        /* JADX INFO: renamed from: b */
        public final b m33914b(String name, String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new b(name, desc);
        }

        /* JADX INFO: renamed from: d */
        public String m33915d() {
            return this.f30158b;
        }

        /* JADX INFO: renamed from: e */
        public String m33916e() {
            return this.f30157a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(this.f30157a, bVar.f30157a) && Intrinsics.m34617b(this.f30158b, bVar.f30158b);
        }

        public int hashCode() {
            return (this.f30157a.hashCode() * 31) + this.f30158b.hashCode();
        }
    }

    public /* synthetic */ AbstractC7798d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo33908a();

    public final String toString() {
        return mo33908a();
    }

    private AbstractC7798d() {
    }
}
