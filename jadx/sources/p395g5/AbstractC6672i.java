package p395g5;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.AbstractC5228n;

/* JADX INFO: renamed from: g5.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6672i {
    /* JADX INFO: renamed from: a */
    static AbstractC6668e m29270a(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? m29271b() : new C6669f();
        }
        return new C6674k();
    }

    /* JADX INFO: renamed from: b */
    static AbstractC6668e m29271b() {
        return new C6674k();
    }

    /* JADX INFO: renamed from: c */
    static C6670g m29272c() {
        return new C6670g();
    }

    /* JADX INFO: renamed from: d */
    public static void m29273d(View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof C6671h) {
            ((C6671h) background).m29249Z(f10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m29274e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C6671h) {
            m29275f(view, (C6671h) background);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m29275f(View view, C6671h c6671h) {
        if (c6671h.m29244R()) {
            c6671h.m29254e0(AbstractC5228n.m23276f(view));
        }
    }
}
