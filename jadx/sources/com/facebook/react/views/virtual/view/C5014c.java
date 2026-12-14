package com.facebook.react.views.virtual.view;

import android.graphics.Rect;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;
import p508p4.C8593c;
import p508p4.EnumC8591a;
import p508p4.InterfaceC8592b;

/* JADX INFO: renamed from: com.facebook.react.views.virtual.view.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5014c implements InterfaceC8592b {

    /* JADX INFO: renamed from: a */
    private final int f20019a;

    /* JADX INFO: renamed from: b */
    private final int f20020b;

    /* JADX INFO: renamed from: c */
    private final EventDispatcher f20021c;

    public C5014c(int i10, int i11, EventDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f20019a = i10;
        this.f20020b = i11;
        this.f20021c = dispatcher;
    }

    @Override // p508p4.InterfaceC8592b
    /* JADX INFO: renamed from: a */
    public void mo21972a(EnumC8591a mode, Rect targetRect, Rect thresholdRect, boolean z10) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        Intrinsics.checkNotNullParameter(thresholdRect, "thresholdRect");
        this.f20021c.mo21136b(new C8593c(this.f20020b, this.f20019a, mode, targetRect, thresholdRect, z10));
    }
}
