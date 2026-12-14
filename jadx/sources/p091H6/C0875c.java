package p091H6;

import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;

/* JADX INFO: renamed from: H6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0875c extends AbstractC0324a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0875c(Throwable cause) {
        super("AES decryption failed: " + cause.getMessage(), cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
