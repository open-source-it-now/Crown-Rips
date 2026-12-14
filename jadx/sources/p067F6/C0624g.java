package p067F6;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: F6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0624g extends AbstractC0618a {

    /* JADX INFO: renamed from: a */
    private final String f2135a;

    public C0624g(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.f2135a = category;
    }

    @Override // p067F6.AbstractC0618a
    /* JADX INFO: renamed from: a */
    public void mo2538a(EnumC0620c type, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        if (AbstractC0625h.f2136a) {
            int iM2543a = EnumC0620c.f2117b.m2543a(type);
            if (iM2543a == 3) {
                Log.d(this.f2135a, message, th);
                return;
            }
            if (iM2543a == 4) {
                Log.i(this.f2135a, message, th);
                return;
            }
            if (iM2543a == 5) {
                Log.w(this.f2135a, message, th);
                return;
            } else if (iM2543a == 6) {
                Log.e(this.f2135a, message, th);
                return;
            } else {
                if (iM2543a != 7) {
                    return;
                }
                Log.e(this.f2135a, message, th);
                return;
            }
        }
        System.out.println((Object) ("[" + type.m2542b() + "] " + this.f2135a + "\t" + message));
        if (th != null) {
            System.out.println((Object) (AbstractC0623f.m2554a(th) + "\n" + AbstractC8196a.m35224b(th)));
        }
    }
}
