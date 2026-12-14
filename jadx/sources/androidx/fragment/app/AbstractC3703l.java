package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3703l {
    /* JADX INFO: renamed from: b */
    public Fragment m15964b(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo15833c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo15834d();
}
