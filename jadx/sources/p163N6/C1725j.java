package p163N6;

import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: N6.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1725j extends CodedException {
    public C1725j(Uri uri) {
        super("File '" + uri + "' could not be deleted because it could not be found", null, 2, null);
    }
}
