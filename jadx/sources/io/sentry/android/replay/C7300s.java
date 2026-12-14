package io.sentry.android.replay;

import android.content.Context;
import io.sentry.C7735y3;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: io.sentry.android.replay.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7300s {

    /* JADX INFO: renamed from: g */
    public static final a f28763g = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f28764a;

    /* JADX INFO: renamed from: b */
    private final int f28765b;

    /* JADX INFO: renamed from: c */
    private final float f28766c;

    /* JADX INFO: renamed from: d */
    private final float f28767d;

    /* JADX INFO: renamed from: e */
    private final int f28768e;

    /* JADX INFO: renamed from: f */
    private final int f28769f;

    /* JADX INFO: renamed from: io.sentry.android.replay.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final int m31721a(int i10) {
            int i11 = i10 % 16;
            return i11 <= 8 ? Math.max(16, i10 - i11) : i10 + (16 - i11);
        }

        /* JADX INFO: renamed from: b */
        public final C7300s m31722b(Context context, C7735y3 sessionReplay, int i10, int i11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sessionReplay, "sessionReplay");
            float f10 = i11;
            float f11 = i10;
            Pair pairM35247a = AbstractC8213r.m35247a(Integer.valueOf(m31721a(AbstractC9503a.m40371c((f10 / context.getResources().getDisplayMetrics().density) * sessionReplay.m33691m().sizeScale))), Integer.valueOf(m31721a(AbstractC9503a.m40371c((f11 / context.getResources().getDisplayMetrics().density) * sessionReplay.m33691m().sizeScale))));
            int iIntValue = ((Number) pairM35247a.getFirst()).intValue();
            int iIntValue2 = ((Number) pairM35247a.getSecond()).intValue();
            return new C7300s(iIntValue2, iIntValue, iIntValue2 / f11, iIntValue / f10, sessionReplay.m33683d(), sessionReplay.m33691m().bitRate);
        }

        private a() {
        }
    }

    public C7300s(int i10, int i11, float f10, float f11, int i12, int i13) {
        this.f28764a = i10;
        this.f28765b = i11;
        this.f28766c = f10;
        this.f28767d = f11;
        this.f28768e = i12;
        this.f28769f = i13;
    }

    /* JADX INFO: renamed from: a */
    public final int m31715a() {
        return this.f28769f;
    }

    /* JADX INFO: renamed from: b */
    public final int m31716b() {
        return this.f28768e;
    }

    /* JADX INFO: renamed from: c */
    public final int m31717c() {
        return this.f28765b;
    }

    /* JADX INFO: renamed from: d */
    public final int m31718d() {
        return this.f28764a;
    }

    /* JADX INFO: renamed from: e */
    public final float m31719e() {
        return this.f28766c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7300s)) {
            return false;
        }
        C7300s c7300s = (C7300s) obj;
        return this.f28764a == c7300s.f28764a && this.f28765b == c7300s.f28765b && Float.compare(this.f28766c, c7300s.f28766c) == 0 && Float.compare(this.f28767d, c7300s.f28767d) == 0 && this.f28768e == c7300s.f28768e && this.f28769f == c7300s.f28769f;
    }

    /* JADX INFO: renamed from: f */
    public final float m31720f() {
        return this.f28767d;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f28764a) * 31) + Integer.hashCode(this.f28765b)) * 31) + Float.hashCode(this.f28766c)) * 31) + Float.hashCode(this.f28767d)) * 31) + Integer.hashCode(this.f28768e)) * 31) + Integer.hashCode(this.f28769f);
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.f28764a + ", recordingHeight=" + this.f28765b + ", scaleFactorX=" + this.f28766c + ", scaleFactorY=" + this.f28767d + ", frameRate=" + this.f28768e + ", bitRate=" + this.f28769f + ')';
    }
}
