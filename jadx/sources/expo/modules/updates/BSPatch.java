package expo.modules.updates;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0087 ¨\u0006\n"}, m34231d2 = {"Lexpo/modules/updates/BSPatch;", "", "<init>", "()V", "applyPatch", "", "oldFilePath", "", "newFilePath", "patchFilePath", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class BSPatch {

    /* JADX INFO: renamed from: a */
    public static final BSPatch f24017a = new BSPatch();

    static {
        System.loadLibrary("expo-updates");
    }

    private BSPatch() {
    }

    public static final native int applyPatch(String oldFilePath, String newFilePath, String patchFilePath);
}
