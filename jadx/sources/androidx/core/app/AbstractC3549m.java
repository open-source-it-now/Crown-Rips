package androidx.core.app;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: androidx.core.app.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3549m {

    /* JADX INFO: renamed from: a */
    private static final Object f13982a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f13983b = new Object();

    /* JADX INFO: renamed from: a */
    static Bundle m14600a(AbstractC3547k.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM14508d = aVar.m14508d();
        bundle.putInt("icon", iconCompatM14508d != null ? iconCompatM14508d.m14626e() : 0);
        bundle.putCharSequence("title", aVar.m14512h());
        bundle.putParcelable("actionIntent", aVar.m14505a());
        Bundle bundle2 = aVar.m14507c() != null ? new Bundle(aVar.m14507c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.m14506b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m14602c(aVar.m14509e()));
        bundle.putBoolean("showsUserInterface", aVar.m14511g());
        bundle.putInt("semanticAction", aVar.m14510f());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m14601b(AbstractC3555s abstractC3555s) {
        new Bundle();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    private static Bundle[] m14602c(AbstractC3555s[] abstractC3555sArr) {
        if (abstractC3555sArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[abstractC3555sArr.length];
        for (int i10 = 0; i10 < abstractC3555sArr.length; i10++) {
            AbstractC3555s abstractC3555s = abstractC3555sArr[i10];
            bundleArr[i10] = m14601b(null);
        }
        return bundleArr;
    }
}
