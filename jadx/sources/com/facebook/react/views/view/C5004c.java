package com.facebook.react.views.view;

import android.view.View;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.uimanager.EnumC4800A;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: com.facebook.react.views.view.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5004c {

    /* JADX INFO: renamed from: a */
    public static final C5004c f19974a = new C5004c();

    /* JADX INFO: renamed from: com.facebook.react.views.view.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19975a;

        static {
            int[] iArr = new int[EnumC4800A.values().length];
            try {
                iArr[EnumC4800A.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4800A.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4800A.BOX_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4800A.BOX_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19975a = iArr;
        }
    }

    private C5004c() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m21923a(View view, EnumC4800A pointerEvents) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pointerEvents, "pointerEvents");
        int i11 = a.f19975a[pointerEvents.ordinal()];
        if (i11 != 1) {
            i10 = 2;
            if (i11 == 2) {
                i10 = 6;
            } else if (i11 == 3) {
                i10 = 12;
            } else if (i11 != 4) {
                throw new C8206k();
            }
        } else {
            i10 = 8;
        }
        view.setTag(AbstractC4683k.f18806r, Integer.valueOf(i10));
    }
}
