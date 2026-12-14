package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4985m implements InterfaceC4973a {

    /* JADX INFO: renamed from: a */
    private final C4982j f19930a;

    /* JADX INFO: renamed from: b */
    private final EventDispatcher f19931b;

    /* JADX INFO: renamed from: c */
    private final int f19932c;

    /* JADX INFO: renamed from: d */
    private int f19933d;

    /* JADX INFO: renamed from: e */
    private int f19934e;

    public C4985m(C4982j editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.f19930a = editText;
        ReactContext reactContextM21111d = C4837b0.m21111d(editText);
        this.f19931b = C4837b0.m21109b(reactContextM21111d);
        this.f19932c = C4837b0.m21112e(reactContextM21111d);
    }

    @Override // com.facebook.react.views.textinput.InterfaceC4973a
    /* JADX INFO: renamed from: a */
    public void mo21855a() {
        int width = this.f19930a.getWidth();
        int height = this.f19930a.getHeight();
        if (this.f19930a.getLayout() != null) {
            width = this.f19930a.getCompoundPaddingLeft() + this.f19930a.getLayout().getWidth() + this.f19930a.getCompoundPaddingRight();
            height = this.f19930a.getCompoundPaddingTop() + this.f19930a.getLayout().getHeight() + this.f19930a.getCompoundPaddingBottom();
        }
        if (width == this.f19933d && height == this.f19934e) {
            return;
        }
        this.f19934e = height;
        this.f19933d = width;
        EventDispatcher eventDispatcher = this.f19931b;
        if (eventDispatcher != null) {
            eventDispatcher.mo21136b(new C4974b(this.f19932c, this.f19930a.getId(), C4878z.m21279g(width), C4878z.m21279g(height)));
        }
    }
}
