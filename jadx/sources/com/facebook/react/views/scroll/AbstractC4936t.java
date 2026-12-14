package com.facebook.react.views.scroll;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4936t {

    /* JADX INFO: renamed from: a */
    private static final boolean f19718a;

    static {
        f19718a = C9327a.f34962b || C9327a.f34963c || C9327a.f34964d;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m21620a() {
        return f19718a;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21621b(Rect rect1, Rect rect2) {
        Intrinsics.checkNotNullParameter(rect1, "rect1");
        Intrinsics.checkNotNullParameter(rect2, "rect2");
        return rect1.top < rect2.bottom && rect2.top < rect1.bottom && rect1.left < rect2.right && rect2.left < rect1.right;
    }
}
