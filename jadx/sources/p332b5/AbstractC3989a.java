package p332b5;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import p173O4.AbstractC1785a;

/* JADX INFO: renamed from: b5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3989a {

    /* JADX INFO: renamed from: a */
    private final TimeInterpolator f16512a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b */
    protected final View f16513b;

    /* JADX INFO: renamed from: c */
    protected final int f16514c;

    /* JADX INFO: renamed from: d */
    protected final int f16515d;

    /* JADX INFO: renamed from: e */
    protected final int f16516e;

    public AbstractC3989a(View view) {
        this.f16513b = view;
        Context context = view.getContext();
        this.f16514c = AbstractC3992d.m18204f(context, AbstractC1785a.f5929u, 300);
        this.f16515d = AbstractC3992d.m18204f(context, AbstractC1785a.f5932x, 150);
        this.f16516e = AbstractC3992d.m18204f(context, AbstractC1785a.f5931w, 100);
    }
}
