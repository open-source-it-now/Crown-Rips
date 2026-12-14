package p163N6;

import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: N6.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1723h extends CodedException {
    public C1723h(Uri uri) {
        super("Uri '" + uri + "' doesn't exist or isn't a directory", null, 2, null);
    }
}
