package com.facebook.react.views.image;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p340c2.InterfaceC4068d;
import p379f2.C6431g;

/* JADX INFO: renamed from: com.facebook.react.views.image.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4894g extends C6431g implements InterfaceC4068d {

    /* JADX INFO: renamed from: e */
    public static final a f19420e = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.views.image.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC4894g() {
        super(new b());
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: c */
    public void mo18456c(String id, Object obj) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: k */
    public void mo18458k(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        mo21314x(i10, 10000);
        return super.onLevelChange(i10);
    }

    @Override // p340c2.InterfaceC4068d
    /* JADX INFO: renamed from: q */
    public void mo18460q(String id, Throwable throwable) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo21314x(int i10, int i11);

    /* JADX INFO: renamed from: com.facebook.react.views.image.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends Drawable {
        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
