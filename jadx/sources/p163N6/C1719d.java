package p163N6;

import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: N6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1719d extends CodedException {
    /* JADX WARN: Code duplicated, block: B:5:0x001a  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1719d(Uri uri) {
        String str;
        if (uri != null) {
            str = "Directory '" + uri + "' could not be created or already exists";
            str = str == null ? "Unknown error" : str;
        }
        super(str, null, 2, null);
    }
}
