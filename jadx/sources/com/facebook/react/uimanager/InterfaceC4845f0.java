package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4845f0 {
    /* JADX INFO: renamed from: a */
    void mo21116a(View view, String str, ReadableArray readableArray);

    /* JADX INFO: renamed from: b */
    /* synthetic */ void mo21117b(View view, String str, ReadableArray readableArray);

    /* JADX INFO: renamed from: c */
    /* synthetic */ default void m21139c(View view, String commandName, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(commandName, "commandName");
        if (readableArray == null) {
            throw new IllegalStateException("Required value was null.");
        }
        mo21117b(view, commandName, readableArray);
    }

    /* JADX INFO: renamed from: d */
    void mo21118d(View view, String str, Object obj);
}
