package io.sentry.android.replay;

import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7345y {
    /* JADX INFO: renamed from: a */
    public static final Window m31885a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        C7344x c7344x = C7344x.f28934a;
        View rootView = view.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        return c7344x.m31882d(rootView);
    }
}
