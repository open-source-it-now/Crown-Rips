package com.facebook.react.views.unimplementedview;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.C3385C;
import kotlin.jvm.internal.Intrinsics;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.unimplementedview.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4999a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private final C3385C f19969a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4999a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C3385C c3385c = new C3385C(context);
        this.f19969a = c3385c;
        c3385c.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        c3385c.setGravity(17);
        c3385c.setTextColor(-1);
        c3385c.setText("");
        if (C9327a.f34962b) {
            setBackgroundColor(1442775040);
        }
        setGravity(1);
        setOrientation(1);
        addView(c3385c);
    }

    public final void setName$ReactAndroid_release(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (C9327a.f34962b) {
            this.f19969a.setText("'" + name + "' is not registered.");
        }
    }
}
