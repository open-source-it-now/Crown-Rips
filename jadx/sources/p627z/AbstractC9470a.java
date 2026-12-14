package p627z;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import p096I.C0899d;
import p096I.C0906k;

/* JADX INFO: renamed from: z.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9470a {
    /* JADX INFO: renamed from: a */
    public static Cursor m40250a(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, C0899d c0899d) {
        return m40251b(contentResolver, uri, strArr, str, strArr2, str2, c0899d != null ? (CancellationSignal) c0899d.m3442b() : null);
    }

    /* JADX INFO: renamed from: b */
    public static Cursor m40251b(ContentResolver contentResolver, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) throws Exception {
        try {
            return contentResolver.query(uri, strArr, str, strArr2, str2, cancellationSignal);
        } catch (Exception e10) {
            if (e10 instanceof OperationCanceledException) {
                throw new C0906k();
            }
            throw e10;
        }
    }
}
