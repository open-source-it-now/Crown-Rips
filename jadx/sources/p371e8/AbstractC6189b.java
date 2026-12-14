package p371e8;

import android.content.Intent;
import android.net.Uri;
import androidx.browser.customtabs.C3478d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6189b {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final C3478d m26507c() {
        C3478d c3478dM14072a = new C3478d.b().m14072a();
        Intrinsics.checkNotNullExpressionValue(c3478dM14072a, "build(...)");
        c3478dM14072a.f12952a.setData(Uri.parse("https://expo.dev"));
        return c3478dM14072a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Intent m26508d() {
        Intent intent = new Intent();
        intent.setAction("android.support.customtabs.action.CustomTabsService");
        return intent;
    }
}
