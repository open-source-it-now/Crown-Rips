package com.facebook.react;

import android.content.Context;
import com.facebook.react.defaults.C4549a;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.soloader.SoLoader;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.react.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4483J {
    /* JADX INFO: renamed from: a */
    public static void m20070a(Context context) {
        try {
            SoLoader.m22119l(context, OpenSourceMergedSoMapping.f19115a);
            C4549a.m20192c();
            WindowUtilKt.setEdgeToEdgeFeatureFlagOn();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
