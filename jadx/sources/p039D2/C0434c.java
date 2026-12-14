package p039D2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0434c {

    /* JADX INFO: renamed from: c */
    public static final a f1510c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C0434c f1511d = new C0434c("UNKNOWN", null);

    /* JADX INFO: renamed from: a */
    private final String f1512a;

    /* JADX INFO: renamed from: b */
    private final String f1513b;

    /* JADX INFO: renamed from: D2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: D2.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        int mo1657a();

        /* JADX INFO: renamed from: b */
        C0434c mo1658b(byte[] bArr, int i10);
    }

    public C0434c(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1512a = name;
        this.f1513b = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m1682a() {
        return this.f1512a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0434c)) {
            return false;
        }
        C0434c c0434c = (C0434c) obj;
        return Intrinsics.m34617b(this.f1512a, c0434c.f1512a) && Intrinsics.m34617b(this.f1513b, c0434c.f1513b);
    }

    public int hashCode() {
        int iHashCode = this.f1512a.hashCode() * 31;
        String str = this.f1513b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f1512a;
    }
}
