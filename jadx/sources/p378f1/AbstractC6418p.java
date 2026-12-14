package p378f1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p217S0.AbstractC2271e;
import p241U0.C2466u;
import p253V0.C2620d;

/* JADX INFO: renamed from: f1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6418p {

    /* JADX INFO: renamed from: a */
    public static final Matrix f24746a = new Matrix();

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f24747b = new a();

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f24748c = new b();

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f24749d = new c();

    /* JADX INFO: renamed from: e */
    private static final ThreadLocal f24750e = new d();

    /* JADX INFO: renamed from: f */
    private static final float f24751f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: f1.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: f1.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends ThreadLocal {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: f1.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends ThreadLocal {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: f1.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends ThreadLocal {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27371a(Path path, float f10, float f11, float f12) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) f24747b.get();
        Path path2 = (Path) f24748c.get();
        Path path3 = (Path) f24749d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = AbstractC6412j.m27341f(fMin, length);
            fMax = AbstractC6412j.m27341f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = AbstractC6412j.m27341f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = AbstractC6412j.m27341f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("applyTrimPathIfNeeded");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m27372b(Path path, C2466u c2466u) {
        if (c2466u == null || c2466u.m9518l()) {
            return;
        }
        m27371a(path, ((C2620d) c2466u.m9516j()).m10179r() / 100.0f, ((C2620d) c2466u.m9514g()).m10179r() / 100.0f, ((C2620d) c2466u.m9515i()).m10179r() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m27373c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m27374d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f10 = pointF.x + pointF3.x;
        float f11 = pointF.y + pointF3.y;
        float f12 = pointF2.x;
        float f13 = f12 + pointF4.x;
        float f14 = pointF2.y;
        path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m27375e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m27376f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m27377g(Matrix matrix) {
        float[] fArr = (float[]) f24750e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f24751f;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m27378h(Matrix matrix) {
        float[] fArr = (float[]) f24750e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m27379i(float f10, float f11, float f12, float f13) {
        int i10 = f10 != 0.0f ? (int) (527 * f10) : 17;
        if (f11 != 0.0f) {
            i10 = (int) (i10 * 31 * f11);
        }
        if (f12 != 0.0f) {
            i10 = (int) (i10 * 31 * f12);
        }
        return f13 != 0.0f ? (int) (i10 * 31 * f13) : i10;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m27380j(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 < i13) {
            return false;
        }
        if (i10 > i13) {
            return true;
        }
        if (i11 < i14) {
            return false;
        }
        return i11 > i14 || i12 >= i15;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m27381k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static int m27382l(int i10, int i11) {
        return (int) ((((i10 / 255.0f) * i11) / 255.0f) * 255.0f);
    }

    /* JADX INFO: renamed from: m */
    public static Bitmap m27383m(Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: n */
    public static void m27384n(Canvas canvas, RectF rectF, Paint paint) {
        m27385o(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: o */
    public static void m27385o(Canvas canvas, RectF rectF, Paint paint, int i10) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Utils#saveLayer");
        }
    }
}
