package p163N6;

import android.net.Uri;
import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: N6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1720e extends CodedException {
    /* JADX WARN: Code duplicated, block: B:5:0x001a  */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1720e(Uri uri) {
        String str;
        if (uri != null) {
            str = "Provided uri '" + uri + "' is not pointing to a directory";
            str = str == null ? "Unknown error" : str;
        }
        super(str, null, 2, null);
    }
}
