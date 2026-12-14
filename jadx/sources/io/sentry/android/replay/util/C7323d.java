package io.sentry.android.replay.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.imageutils.JfifUtil;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7323d extends Drawable {

    /* JADX INFO: renamed from: e */
    public static final a f28834e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final int f28835f = 8;

    /* JADX INFO: renamed from: g */
    private static final int f28836g = Color.argb(32, JfifUtil.MARKER_FIRST_BYTE, 20, 20);

    /* JADX INFO: renamed from: h */
    private static final int f28837h = Color.argb(128, JfifUtil.MARKER_FIRST_BYTE, 20, 20);

    /* JADX INFO: renamed from: a */
    private final Paint f28838a = new Paint(1);

    /* JADX INFO: renamed from: b */
    private final float f28839b = 6.0f;

    /* JADX INFO: renamed from: c */
    private final Rect f28840c = new Rect();

    /* JADX INFO: renamed from: d */
    private List f28841d = CollectionsKt.m34527m();

    /* JADX INFO: renamed from: io.sentry.android.replay.util.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m31782a(Canvas canvas, String str, float f10, float f11) {
        this.f28838a.setColor(-1);
        this.f28838a.setStyle(Paint.Style.STROKE);
        canvas.drawText(str, f10, f11, this.f28838a);
        this.f28838a.setColor(-16777216);
        this.f28838a.setStyle(Paint.Style.FILL);
        canvas.drawText(str, f10, f11, this.f28838a);
    }

    /* JADX INFO: renamed from: b */
    public final void m31783b(List masks) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        this.f28841d = masks;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f28838a.setTextSize(32.0f);
        this.f28838a.setColor(-16777216);
        this.f28838a.setStrokeWidth(6.0f);
        for (Rect rect : this.f28841d) {
            this.f28838a.setColor(f28836g);
            this.f28838a.setStyle(Paint.Style.FILL);
            canvas.drawRect(rect, this.f28838a);
            this.f28838a.setColor(f28837h);
            this.f28838a.setStyle(Paint.Style.STROKE);
            canvas.drawRect(rect, this.f28838a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(rect.left);
            sb2.append('/');
            sb2.append(rect.top);
            String string = sb2.toString();
            this.f28838a.getTextBounds(string, 0, string.length(), this.f28840c);
            m31782a(canvas, string, rect.left, rect.top);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(rect.right);
            sb3.append('/');
            sb3.append(rect.bottom);
            String string2 = sb3.toString();
            this.f28838a.getTextBounds(string2, 0, string2.length(), this.f28840c);
            m31782a(canvas, string2, rect.right - this.f28840c.width(), rect.bottom + this.f28840c.height());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
