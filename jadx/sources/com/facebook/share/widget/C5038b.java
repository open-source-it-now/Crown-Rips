package com.facebook.share.widget;

import android.content.Context;
import p366e3.C6135e;
import p520q4.AbstractC8717a;

/* JADX INFO: renamed from: com.facebook.share.widget.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5038b extends AbstractC5040d {
    public C5038b(Context context) {
        super(context, null, 0, "fb_send_button_create", "fb_send_button_did_tap");
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultRequestCode() {
        return C6135e.c.Message.m26250b();
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultStyleResource() {
        return AbstractC8717a.f32698a;
    }

    @Override // com.facebook.share.widget.AbstractC5040d
    protected C5041e getDialog() {
        C5037a c5037a;
        if (getFragment() != null) {
            c5037a = new C5037a(getFragment(), getRequestCode());
        } else {
            c5037a = getNativeFragment() != null ? new C5037a(getNativeFragment(), getRequestCode()) : new C5037a(getActivity(), getRequestCode());
        }
        c5037a.m26284l(getCallbackManager());
        return c5037a;
    }
}
