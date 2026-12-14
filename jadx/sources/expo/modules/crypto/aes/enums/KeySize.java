package expo.modules.crypto.aes.enums;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import expo.modules.kotlin.types.Enumerable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p091H6.C0877e;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\tj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34231d2 = {"Lexpo/modules/crypto/aes/enums/KeySize;", "Lexpo/modules/kotlin/types/Enumerable;", "", "", "bitSize", "<init>", "(Ljava/lang/String;II)V", "I", "getBitSize", "()I", "getByteSize", "byteSize", "Companion", "a", "AES128", "AES192", "AES256", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public enum KeySize implements Enumerable {
    AES128(128),
    AES192(JfifUtil.MARKER_SOFn),
    AES256(UserVerificationMethods.USER_VERIFY_HANDPRINT);

    private final int bitSize;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: expo.modules.crypto.aes.enums.KeySize$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KeySize m26655a(int i10) throws C0877e {
            Object next;
            Iterator<E> it = KeySize.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((KeySize) next).getByteSize() != i10);
            KeySize keySize = (KeySize) next;
            if (keySize != null) {
                return keySize;
            }
            throw new C0877e(i10);
        }

        private Companion() {
        }
    }

    KeySize(int i10) {
        this.bitSize = i10;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getBitSize() {
        return this.bitSize;
    }

    public final int getByteSize() {
        return this.bitSize / 8;
    }
}
