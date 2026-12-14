package p445k5;

import android.content.Context;
import p459l5.AbstractC8165C;

/* JADX INFO: renamed from: k5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7880h {

    /* JADX INFO: renamed from: a */
    private static InterfaceC7877e f30422a;

    /* JADX INFO: renamed from: a */
    static synchronized InterfaceC7877e m34084a(Context context) {
        try {
            if (f30422a == null) {
                C7879g c7879g = new C7879g(null);
                c7879g.m34083b(new C7886n(AbstractC8165C.m35195a(context)));
                f30422a = c7879g.m34082a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f30422a;
    }
}
