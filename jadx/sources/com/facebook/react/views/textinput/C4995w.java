package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4995w implements InterfaceC4997y {

    /* JADX INFO: renamed from: a */
    private final C4982j f19964a;

    /* JADX INFO: renamed from: b */
    private final EventDispatcher f19965b;

    /* JADX INFO: renamed from: c */
    private final int f19966c;

    /* JADX INFO: renamed from: d */
    private int f19967d;

    /* JADX INFO: renamed from: e */
    private int f19968e;

    public C4995w(C4982j editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.f19964a = editText;
        ReactContext reactContextM21111d = C4837b0.m21111d(editText);
        this.f19965b = C4837b0.m21109b(reactContextM21111d);
        this.f19966c = C4837b0.m21112e(reactContextM21111d);
    }

    @Override // com.facebook.react.views.textinput.InterfaceC4997y
    /* JADX INFO: renamed from: a */
    public void mo21916a(int i10, int i11) {
        double d10 = i10;
        double d11 = i11;
        int iMin = (int) Math.min(d10, d11);
        int iMax = (int) Math.max(d10, d11);
        if (this.f19967d == iMin && this.f19968e == iMax) {
            return;
        }
        EventDispatcher eventDispatcher = this.f19965b;
        if (eventDispatcher != null) {
            eventDispatcher.mo21136b(new C4991s(this.f19966c, this.f19964a.getId(), iMin, iMax));
        }
        this.f19967d = iMin;
        this.f19968e = iMax;
    }
}
