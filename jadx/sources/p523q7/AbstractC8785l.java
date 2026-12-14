package p523q7;

import android.graphics.Color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8785l {

    /* JADX INFO: renamed from: a */
    public static final b f32928a = new b(null);

    /* JADX INFO: renamed from: b */
    private static final c f32929b = new c(0.0f, 0.0f, 0.0f, 1.0f, -16777216);

    /* JADX INFO: renamed from: q7.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f32930a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final float m37641a(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return color.blue();
        }

        /* JADX INFO: renamed from: b */
        public final float m37642b(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return color.green();
        }

        /* JADX INFO: renamed from: c */
        public final float m37643c(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return color.red();
        }

        /* JADX INFO: renamed from: d */
        public final Color m37644d(float f10, float f11, float f12, float f13) {
            Color colorValueOf = Color.valueOf(f10, f11, f12, f13);
            Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
            return colorValueOf;
        }

        /* JADX INFO: renamed from: e */
        public final Color m37645e(int i10) {
            Color colorValueOf = Color.valueOf(i10);
            Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
            return colorValueOf;
        }
    }

    /* JADX INFO: renamed from: q7.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m37646a(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return a.f32930a.m37641a(color);
        }

        /* JADX INFO: renamed from: b */
        public final float m37647b(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return a.f32930a.m37642b(color);
        }

        /* JADX INFO: renamed from: c */
        public final float m37648c(Color color) {
            Intrinsics.checkNotNullParameter(color, "color");
            return a.f32930a.m37643c(color);
        }

        /* JADX INFO: renamed from: d */
        public final Color m37649d(float f10, float f11, float f12, float f13) {
            return a.f32930a.m37644d(f10, f11, f12, f13);
        }

        /* JADX INFO: renamed from: e */
        public final Color m37650e(int i10) {
            return a.f32930a.m37645e(i10);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: q7.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends Color {

        /* JADX INFO: renamed from: a */
        private final float f32931a;

        /* JADX INFO: renamed from: b */
        private final float f32932b;

        /* JADX INFO: renamed from: c */
        private final float f32933c;

        /* JADX INFO: renamed from: d */
        private final float f32934d;

        /* JADX INFO: renamed from: e */
        private final int f32935e;

        public c(float f10, float f11, float f12, float f13, int i10) {
            this.f32931a = f10;
            this.f32932b = f11;
            this.f32933c = f12;
            this.f32934d = f13;
            this.f32935e = i10;
        }
    }
}
