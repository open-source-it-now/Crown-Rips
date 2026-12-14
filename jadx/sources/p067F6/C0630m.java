package p067F6;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: F6.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0630m extends AbstractC0618a {

    /* JADX INFO: renamed from: a */
    private final C0629l f2146a;

    public C0630m(String category, File filesDirectory) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        this.f2146a = new C0629l(category, filesDirectory);
    }

    @Override // p067F6.AbstractC0618a
    /* JADX INFO: renamed from: a */
    public void mo2538a(EnumC0620c type, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        C0629l.m2559e(this.f2146a, message, null, 2, null);
        if (th != null) {
            C0629l.m2559e(this.f2146a, AbstractC0623f.m2554a(th) + "\n" + AbstractC8196a.m35224b(th), null, 2, null);
        }
    }
}
