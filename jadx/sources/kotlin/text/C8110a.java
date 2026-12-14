package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.text.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8110a extends CharsKt__CharJVMKt {
    /* JADX INFO: renamed from: c */
    public static int m34916c(char c10) {
        int iM34820a = CharsKt__CharJVMKt.m34820a(c10, 10);
        if (iM34820a >= 0) {
            return iM34820a;
        }
        throw new IllegalArgumentException("Char " + c10 + " is not a decimal digit");
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m34917d(char c10, char c11, boolean z10) {
        if (c10 == c11) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
