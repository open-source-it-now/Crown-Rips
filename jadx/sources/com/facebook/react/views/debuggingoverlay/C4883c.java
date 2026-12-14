package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.debuggingoverlay.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4883c {

    /* JADX INFO: renamed from: a */
    private final int f19393a;

    /* JADX INFO: renamed from: b */
    private final RectF f19394b;

    /* JADX INFO: renamed from: c */
    private final int f19395c;

    public C4883c(int i10, RectF rectangle, int i11) {
        Intrinsics.checkNotNullParameter(rectangle, "rectangle");
        this.f19393a = i10;
        this.f19394b = rectangle;
        this.f19395c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m21294a() {
        return this.f19395c;
    }

    /* JADX INFO: renamed from: b */
    public final int m21295b() {
        return this.f19393a;
    }

    /* JADX INFO: renamed from: c */
    public final RectF m21296c() {
        return this.f19394b;
    }
}
