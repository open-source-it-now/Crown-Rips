package com.facebook.react.views.scroll;

import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4923g {

    /* JADX INFO: renamed from: f */
    private static final a f19519f = new a(null);

    /* JADX INFO: renamed from: c */
    private float f19522c;

    /* JADX INFO: renamed from: d */
    private float f19523d;

    /* JADX INFO: renamed from: a */
    private int f19520a = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b */
    private int f19521b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    private long f19524e = -11;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final float m21409a() {
        return this.f19522c;
    }

    /* JADX INFO: renamed from: b */
    public final float m21410b() {
        return this.f19523d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21411c(int i10, int i11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j10 = this.f19524e;
        boolean z10 = (jUptimeMillis - j10 <= 10 && this.f19520a == i10 && this.f19521b == i11) ? false : true;
        if (jUptimeMillis - j10 != 0) {
            this.f19522c = (i10 - this.f19520a) / (jUptimeMillis - j10);
            this.f19523d = (i11 - this.f19521b) / (jUptimeMillis - j10);
        }
        this.f19524e = jUptimeMillis;
        this.f19520a = i10;
        this.f19521b = i11;
        return z10;
    }
}
