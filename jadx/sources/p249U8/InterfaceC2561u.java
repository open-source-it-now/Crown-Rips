package p249U8;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4033u;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2561u {
    /* JADX INFO: renamed from: a */
    InterfaceC4019g mo8075a(a aVar);

    /* JADX INFO: renamed from: b */
    Set mo8076b(C7919c c7919c);

    /* JADX INFO: renamed from: c */
    InterfaceC4033u mo8077c(C7919c c7919c, boolean z10);

    /* JADX INFO: renamed from: U8.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C7918b f9123a;

        /* JADX INFO: renamed from: b */
        private final byte[] f9124b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC4019g f9125c;

        public a(C7918b classId, byte[] bArr, InterfaceC4019g interfaceC4019g) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f9123a = classId;
            this.f9124b = bArr;
            this.f9125c = interfaceC4019g;
        }

        /* JADX INFO: renamed from: a */
        public final C7918b m9970a() {
            return this.f9123a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f9123a, aVar.f9123a) && Intrinsics.m34617b(this.f9124b, aVar.f9124b) && Intrinsics.m34617b(this.f9125c, aVar.f9125c);
        }

        public int hashCode() {
            int iHashCode = this.f9123a.hashCode() * 31;
            byte[] bArr = this.f9124b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            InterfaceC4019g interfaceC4019g = this.f9125c;
            return iHashCode2 + (interfaceC4019g != null ? interfaceC4019g.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f9123a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f9124b) + ", outerClass=" + this.f9125c + ')';
        }

        public /* synthetic */ a(C7918b c7918b, byte[] bArr, InterfaceC4019g interfaceC4019g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(c7918b, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : interfaceC4019g);
        }
    }
}
