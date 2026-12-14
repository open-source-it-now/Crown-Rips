package com.facebook.react.views.view;

import com.facebook.imageutils.JfifUtil;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: com.facebook.react.views.view.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5003b {

    /* JADX INFO: renamed from: a */
    public static final C5003b f19973a = new C5003b();

    private C5003b() {
    }

    /* JADX INFO: renamed from: a */
    private final int m21921a(double d10) {
        return Math.max(0, Math.min(JfifUtil.MARKER_FIRST_BYTE, AbstractC9503a.m40370b(d10)));
    }

    /* JADX INFO: renamed from: b */
    public static final int m21922b(double d10, double d11, double d12, double d13) {
        C5003b c5003b = f19973a;
        return (c5003b.m21921a(d10) << 16) | (c5003b.m21921a(d13 * ((double) JfifUtil.MARKER_FIRST_BYTE)) << 24) | (c5003b.m21921a(d11) << 8) | c5003b.m21921a(d12);
    }
}
