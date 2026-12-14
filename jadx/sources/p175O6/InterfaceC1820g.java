package p175O6;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import p151M6.AbstractC1527a;
import p151M6.C1530d;
import p259V6.C2676d;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: O6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1820g {

    /* JADX INFO: renamed from: O6.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static Object m7061a(InterfaceC1820g interfaceC1820g, C1530d c1530d, InterfaceC8486c interfaceC8486c) {
            Object objM5790a = interfaceC1820g.mo7043K().m5790a(c1530d, interfaceC8486c);
            return objM5790a == AbstractC8638b.m37196e() ? objM5790a : Unit.f30640a;
        }

        /* JADX INFO: renamed from: b */
        public static Object m7062b(InterfaceC1820g interfaceC1820g, C1530d c1530d, InterfaceC8486c interfaceC8486c) {
            return interfaceC1820g.mo7043K().mo5792d(c1530d, interfaceC8486c);
        }

        /* JADX INFO: renamed from: c */
        public static ParcelFileDescriptor m7063c(InterfaceC1820g interfaceC1820g, String mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ OutputStream m7064d(InterfaceC1820g interfaceC1820g, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: outputStream");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return interfaceC1820g.mo7041I(z10);
        }
    }

    /* JADX INFO: renamed from: C */
    InputStream mo7035C();

    /* JADX INFO: renamed from: D */
    Object mo7036D(C1530d c1530d, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: E */
    ParcelFileDescriptor mo7037E(String str);

    /* JADX INFO: renamed from: F */
    Uri mo7038F(C2676d c2676d);

    /* JADX INFO: renamed from: G */
    InterfaceC1820g mo7039G(String str);

    /* JADX INFO: renamed from: H */
    Object mo7040H(C1530d c1530d, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: I */
    OutputStream mo7041I(boolean z10);

    /* JADX INFO: renamed from: J */
    List mo7042J();

    /* JADX INFO: renamed from: K */
    AbstractC1527a mo7043K();

    /* JADX INFO: renamed from: L */
    InterfaceC1820g mo7044L(String str, String str2);

    /* JADX INFO: renamed from: M */
    boolean mo7045M();

    /* JADX INFO: renamed from: N */
    Sequence mo7046N();

    /* JADX INFO: renamed from: O */
    Long mo7047O();

    /* JADX INFO: renamed from: P */
    Uri mo7048P();

    boolean delete();

    boolean exists();

    Long getCreationTime();

    String getFileName();

    String getType();

    boolean isDirectory();

    boolean isFile();

    long length();
}
