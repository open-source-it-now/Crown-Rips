package p272W7;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: W7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2761b {
    None("None"),
    NoUpdatesAvailable("NoUpdatesAvailable"),
    UpdateAssetsNotAvailable("UpdateAssetsNotAvailable"),
    UpdateServerUnreachable("UpdateServerUnreachable"),
    UpdateHasInvalidSignature("UpdateHasInvalidSignature"),
    UpdateCodeSigningError("UpdateCodeSigningError"),
    UpdateFailedToLoad("UpdateFailedToLoad"),
    AssetsFailedToLoad("AssetsFailedToLoad"),
    JSRuntimeError("JSRuntimeError"),
    InitializationError("InitializationError"),
    Unknown("Unknown");


    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ EnumEntries f9816t = AbstractC8800a.m37687a(m10704a());

    /* JADX INFO: renamed from: a */
    private final String f9817a;

    EnumC2761b(String str) {
        this.f9817a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m10705b() {
        return this.f9817a;
    }
}
