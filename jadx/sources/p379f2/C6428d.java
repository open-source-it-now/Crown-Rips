package p379f2;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: f2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6428d {

    /* JADX INFO: renamed from: f */
    public static final a f24768f = new a(null);

    /* JADX INFO: renamed from: b */
    private boolean f24770b;

    /* JADX INFO: renamed from: c */
    private ColorFilter f24771c;

    /* JADX INFO: renamed from: a */
    private int f24769a = -1;

    /* JADX INFO: renamed from: d */
    private int f24772d = -1;

    /* JADX INFO: renamed from: e */
    private int f24773e = -1;

    /* JADX INFO: renamed from: f2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27403a(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i10 = this.f24769a;
        if (i10 != -1) {
            drawable.setAlpha(i10);
        }
        if (this.f24770b) {
            drawable.setColorFilter(this.f24771c);
        }
        int i11 = this.f24772d;
        if (i11 != -1) {
            drawable.setDither(i11 != 0);
        }
        int i12 = this.f24773e;
        if (i12 != -1) {
            drawable.setFilterBitmap(i12 != 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27404b(int i10) {
        this.f24769a = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m27405c(ColorFilter colorFilter) {
        this.f24771c = colorFilter;
        this.f24770b = colorFilter != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m27406d(boolean z10) {
        this.f24772d = z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m27407e(boolean z10) {
        this.f24773e = z10 ? 1 : 0;
    }
}
