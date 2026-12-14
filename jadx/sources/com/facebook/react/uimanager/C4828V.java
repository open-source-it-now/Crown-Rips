package com.facebook.react.uimanager;

import com.facebook.yoga.C5089f;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4828V {

    /* JADX INFO: renamed from: e */
    public static final a f19271e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final int[] f19272f = {1, 2, 4, 8, 16, 32, 64, 128, UserVerificationMethods.USER_VERIFY_HANDPRINT, UserVerificationMethods.USER_VERIFY_NONE, UserVerificationMethods.USER_VERIFY_ALL, 2048};

    /* JADX INFO: renamed from: a */
    private final float f19273a;

    /* JADX INFO: renamed from: b */
    private final float[] f19274b;

    /* JADX INFO: renamed from: c */
    private int f19275c;

    /* JADX INFO: renamed from: d */
    private boolean f19276d;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final float[] m21058b() {
            float f10 = C5089f.f20243b;
            return new float[]{f10, f10, f10, f10, f10, f10, f10, f10, f10, f10, f10, f10};
        }

        private a() {
        }
    }

    public C4828V(float f10, float[] spacing) {
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        this.f19273a = f10;
        this.f19274b = spacing;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000c  */
    /* JADX INFO: renamed from: a */
    public final float m21054a(int i10) {
        float f10;
        if (i10 != 4 && i10 != 5) {
            switch (i10) {
                case 9:
                case 10:
                case 11:
                    f10 = C5089f.f20243b;
                    break;
                default:
                    f10 = this.f19273a;
                    break;
            }
        } else {
            f10 = C5089f.f20243b;
        }
        int i11 = this.f19275c;
        if (i11 != 0) {
            int[] iArr = f19272f;
            if ((iArr[i10] & i11) != 0) {
                return this.f19274b[i10];
            }
            if (this.f19276d) {
                char c10 = (i10 == 1 || i10 == 3) ? (char) 7 : (char) 6;
                if ((iArr[c10] & i11) != 0) {
                    return this.f19274b[c10];
                }
                if ((i11 & iArr[8]) != 0) {
                    return this.f19274b[8];
                }
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: b */
    public final float m21055b(int i10) {
        return this.f19274b[i10];
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21056c(int i10, float f10) {
        int i11;
        if (C4858m.m21177a(this.f19274b[i10], f10)) {
            return false;
        }
        this.f19274b[i10] = f10;
        if (C5089f.m22280a(f10)) {
            i11 = (~f19272f[i10]) & this.f19275c;
        } else {
            i11 = f19272f[i10] | this.f19275c;
        }
        this.f19275c = i11;
        int[] iArr = f19272f;
        this.f19276d = ((iArr[8] & i11) == 0 && (iArr[7] & i11) == 0 && (iArr[6] & i11) == 0 && (i11 & iArr[9]) == 0) ? false : true;
        return true;
    }

    public C4828V(float f10) {
        this(f10, f19271e.m21058b());
    }
}
