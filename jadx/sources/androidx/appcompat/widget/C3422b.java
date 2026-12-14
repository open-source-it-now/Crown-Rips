package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3422b extends Drawable {

    /* JADX INFO: renamed from: a */
    final ActionBarContainer f12648a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        public static void m13689a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C3422b(ActionBarContainer actionBarContainer) {
        this.f12648a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f12648a;
        if (actionBarContainer.f12254n) {
            Drawable drawable = actionBarContainer.f12253i;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f12251e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f12648a;
        Drawable drawable3 = actionBarContainer2.f12252f;
        if (drawable3 == null || !actionBarContainer2.f12255o) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f12648a;
        if (actionBarContainer.f12254n) {
            if (actionBarContainer.f12253i != null) {
                a.m13689a(actionBarContainer.f12251e, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f12251e;
            if (drawable != null) {
                a.m13689a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
