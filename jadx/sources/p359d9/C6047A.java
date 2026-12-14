package p359d9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p462l8.C8206k;

/* JADX INFO: renamed from: d9.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6047A {

    /* JADX INFO: renamed from: b */
    public static final a f22906b = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f22907a;

    /* JADX INFO: renamed from: d9.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6047A m25619a(String name, String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new C6047A(name + '#' + desc, null);
        }

        /* JADX INFO: renamed from: b */
        public final C6047A m25620b(AbstractC7798d signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            if (signature instanceof AbstractC7798d.b) {
                AbstractC7798d.b bVar = (AbstractC7798d.b) signature;
                return m25622d(bVar.m33916e(), bVar.m33915d());
            }
            if (!(signature instanceof AbstractC7798d.a)) {
                throw new C8206k();
            }
            AbstractC7798d.a aVar = (AbstractC7798d.a) signature;
            return m25619a(aVar.m33912e(), aVar.m33911d());
        }

        /* JADX INFO: renamed from: c */
        public final C6047A m25621c(InterfaceC6769d nameResolver, AbstractC6878a.c signature) {
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return m25622d(nameResolver.getString(signature.m30016y()), nameResolver.getString(signature.m30015x()));
        }

        /* JADX INFO: renamed from: d */
        public final C6047A m25622d(String name, String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new C6047A(name + desc, null);
        }

        /* JADX INFO: renamed from: e */
        public final C6047A m25623e(C6047A signature, int i10) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new C6047A(signature.m25618a() + '@' + i10, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C6047A(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m25618a() {
        return this.f22907a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6047A) && Intrinsics.m34617b(this.f22907a, ((C6047A) obj).f22907a);
    }

    public int hashCode() {
        return this.f22907a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f22907a + ')';
    }

    private C6047A(String str) {
        this.f22907a = str;
    }
}
