package p359d9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4019g;
import p410h9.C6768c;
import p449k9.C7918b;
import p624y9.InterfaceC9415A;

/* JADX INFO: renamed from: d9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6078v extends InterfaceC9415A {

    /* JADX INFO: renamed from: d9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: d9.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9593a extends a {

            /* JADX INFO: renamed from: a */
            private final InterfaceC6080x f23019a;

            /* JADX INFO: renamed from: b */
            private final byte[] f23020b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9593a(InterfaceC6080x kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f23019a = kotlinJvmBinaryClass;
                this.f23020b = bArr;
            }

            /* JADX INFO: renamed from: b */
            public final InterfaceC6080x m25802b() {
                return this.f23019a;
            }

            public /* synthetic */ C9593a(InterfaceC6080x interfaceC6080x, byte[] bArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(interfaceC6080x, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC6080x m25801a() {
            C9593a c9593a = this instanceof C9593a ? (C9593a) this : null;
            if (c9593a != null) {
                return c9593a.m25802b();
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    a mo8087a(C7918b c7918b, C6768c c6768c);

    /* JADX INFO: renamed from: b */
    a mo8088b(InterfaceC4019g interfaceC4019g, C6768c c6768c);
}
