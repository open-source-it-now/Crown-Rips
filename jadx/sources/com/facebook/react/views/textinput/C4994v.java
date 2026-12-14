package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.scroll.C4931o;
import com.facebook.react.views.scroll.EnumC4932p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4994v implements InterfaceC4996x {

    /* JADX INFO: renamed from: a */
    private final C4982j f19959a;

    /* JADX INFO: renamed from: b */
    private final EventDispatcher f19960b;

    /* JADX INFO: renamed from: c */
    private final int f19961c;

    /* JADX INFO: renamed from: d */
    private int f19962d;

    /* JADX INFO: renamed from: e */
    private int f19963e;

    public C4994v(C4982j editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.f19959a = editText;
        ReactContext reactContextM21111d = C4837b0.m21111d(editText);
        this.f19960b = C4837b0.m21109b(reactContextM21111d);
        this.f19961c = C4837b0.m21112e(reactContextM21111d);
    }

    @Override // com.facebook.react.views.textinput.InterfaceC4996x
    /* JADX INFO: renamed from: a */
    public void mo21915a(int i10, int i11, int i12, int i13) {
        if (this.f19962d == i10 && this.f19963e == i11) {
            return;
        }
        C4931o c4931oM21611a = C4931o.f19693s.m21611a(this.f19961c, this.f19959a.getId(), EnumC4932p.SCROLL, i10, i11, 0.0f, 0.0f, 0, 0, this.f19959a.getWidth(), this.f19959a.getHeight());
        EventDispatcher eventDispatcher = this.f19960b;
        if (eventDispatcher != null) {
            eventDispatcher.mo21136b(c4931oM21611a);
        }
        this.f19962d = i10;
        this.f19963e = i11;
    }
}
