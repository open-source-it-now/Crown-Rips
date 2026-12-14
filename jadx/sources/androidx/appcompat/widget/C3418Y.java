package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.appcompat.widget.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3418Y extends AbstractC3400Q {

    /* JADX INFO: renamed from: b */
    private final WeakReference f12632b;

    public C3418Y(Context context, Resources resources) {
        super(resources);
        this.f12632b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableM13568a = m13568a(i10);
        Context context = (Context) this.f12632b.get();
        if (drawableM13568a != null && context != null) {
            C3399P.m13542g().m13558w(context, i10, drawableM13568a);
        }
        return drawableM13568a;
    }
}
