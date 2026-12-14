package androidx.activity;

import android.window.BackEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3290b {

    /* JADX INFO: renamed from: e */
    public static final a f11624e = new a(null);

    /* JADX INFO: renamed from: a */
    private final float f11625a;

    /* JADX INFO: renamed from: b */
    private final float f11626b;

    /* JADX INFO: renamed from: c */
    private final float f11627c;

    /* JADX INFO: renamed from: d */
    private final int f11628d;

    /* JADX INFO: renamed from: androidx.activity.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3290b(float f10, float f11, float f12, int i10) {
        this.f11625a = f10;
        this.f11626b = f11;
        this.f11627c = f12;
        this.f11628d = i10;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f11625a + ", touchY=" + this.f11626b + ", progress=" + this.f11627c + ", swipeEdge=" + this.f11628d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3290b(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        C3289a c3289a = C3289a.f11623a;
        this(c3289a.m12687d(backEvent), c3289a.m12688e(backEvent), c3289a.m12685b(backEvent), c3289a.m12686c(backEvent));
    }
}
