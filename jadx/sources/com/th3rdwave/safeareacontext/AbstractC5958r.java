package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5958r {
    /* JADX INFO: renamed from: a */
    public static final ReactContext m25403a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return C4837b0.m21111d(view);
    }

    /* JADX INFO: renamed from: b */
    public static final int m25404b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C4837b0.m21112e(context);
    }
}
