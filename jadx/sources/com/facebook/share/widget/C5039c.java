package com.facebook.share.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p050E1.AbstractC0505b;
import p366e3.C6135e;
import p389g.AbstractC6628a;
import p520q4.AbstractC8717a;

/* JADX INFO: renamed from: com.facebook.share.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5039c extends AbstractC5040d {
    public C5039c(Context context) {
        super(context, null, 0, "fb_share_button_create", "fb_share_button_did_tap");
    }

    @Override // com.facebook.share.widget.AbstractC5040d, com.facebook.AbstractC5077u
    /* JADX INFO: renamed from: c */
    protected void mo19906c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super.mo19906c(context, attributeSet, i10, i11);
        setCompoundDrawablesWithIntrinsicBounds(AbstractC6628a.m29023b(getContext(), AbstractC0505b.f1643a), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultRequestCode() {
        return C6135e.c.Share.m26250b();
    }

    @Override // com.facebook.AbstractC5077u
    protected int getDefaultStyleResource() {
        return AbstractC8717a.f32699b;
    }

    @Override // com.facebook.share.widget.AbstractC5040d
    protected C5041e getDialog() {
        C5041e c5041e;
        if (getFragment() != null) {
            c5041e = new C5041e(getFragment(), getRequestCode());
        } else {
            c5041e = getNativeFragment() != null ? new C5041e(getNativeFragment(), getRequestCode()) : new C5041e(getActivity(), getRequestCode());
        }
        c5041e.m26284l(getCallbackManager());
        return c5041e;
    }
}
