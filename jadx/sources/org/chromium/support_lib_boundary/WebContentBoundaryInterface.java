package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface WebContentBoundaryInterface {
    void destroy();

    <T extends WebView> T executeViewFactory(Context context, Function<Context, T> function);
}
