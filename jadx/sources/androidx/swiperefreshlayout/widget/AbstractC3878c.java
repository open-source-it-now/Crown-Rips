package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.widget.AbstractC3574g;
import com.facebook.imageutils.JfifUtil;
import p156N.AbstractC1618W;
import p156N.C1585B;
import p156N.C1591E;
import p156N.InterfaceC1587C;
import p156N.InterfaceC1589D;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3878c extends ViewGroup implements InterfaceC1589D, InterfaceC1587C {

    /* JADX INFO: renamed from: V */
    private static final String f15688V = "c";

    /* JADX INFO: renamed from: W */
    private static final int[] f15689W = {R.attr.enabled};

    /* JADX INFO: renamed from: A */
    private final DecelerateInterpolator f15690A;

    /* JADX INFO: renamed from: B */
    C3876a f15691B;

    /* JADX INFO: renamed from: C */
    private int f15692C;

    /* JADX INFO: renamed from: D */
    protected int f15693D;

    /* JADX INFO: renamed from: E */
    float f15694E;

    /* JADX INFO: renamed from: F */
    protected int f15695F;

    /* JADX INFO: renamed from: G */
    int f15696G;

    /* JADX INFO: renamed from: H */
    int f15697H;

    /* JADX INFO: renamed from: I */
    C3877b f15698I;

    /* JADX INFO: renamed from: J */
    private Animation f15699J;

    /* JADX INFO: renamed from: K */
    private Animation f15700K;

    /* JADX INFO: renamed from: L */
    private Animation f15701L;

    /* JADX INFO: renamed from: M */
    private Animation f15702M;

    /* JADX INFO: renamed from: N */
    private Animation f15703N;

    /* JADX INFO: renamed from: O */
    boolean f15704O;

    /* JADX INFO: renamed from: P */
    private int f15705P;

    /* JADX INFO: renamed from: Q */
    boolean f15706Q;

    /* JADX INFO: renamed from: R */
    private boolean f15707R;

    /* JADX INFO: renamed from: S */
    private Animation.AnimationListener f15708S;

    /* JADX INFO: renamed from: T */
    private final Animation f15709T;

    /* JADX INFO: renamed from: U */
    private final Animation f15710U;

    /* JADX INFO: renamed from: a */
    private View f15711a;

    /* JADX INFO: renamed from: b */
    j f15712b;

    /* JADX INFO: renamed from: c */
    boolean f15713c;

    /* JADX INFO: renamed from: d */
    private int f15714d;

    /* JADX INFO: renamed from: e */
    private float f15715e;

    /* JADX INFO: renamed from: f */
    private float f15716f;

    /* JADX INFO: renamed from: i */
    private final C1591E f15717i;

    /* JADX INFO: renamed from: n */
    private final C1585B f15718n;

    /* JADX INFO: renamed from: o */
    private final int[] f15719o;

    /* JADX INFO: renamed from: p */
    private final int[] f15720p;

    /* JADX INFO: renamed from: q */
    private final int[] f15721q;

    /* JADX INFO: renamed from: r */
    private boolean f15722r;

    /* JADX INFO: renamed from: s */
    private int f15723s;

    /* JADX INFO: renamed from: t */
    int f15724t;

    /* JADX INFO: renamed from: u */
    private float f15725u;

    /* JADX INFO: renamed from: v */
    private float f15726v;

    /* JADX INFO: renamed from: w */
    private boolean f15727w;

    /* JADX INFO: renamed from: x */
    private int f15728x;

    /* JADX INFO: renamed from: y */
    boolean f15729y;

    /* JADX INFO: renamed from: z */
    private boolean f15730z;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            AbstractC3878c.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            AbstractC3878c.this.setAnimationProgress(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends Animation {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f15734a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f15735b;

        d(int i10, int i11) {
            this.f15734a = i10;
            this.f15735b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            C3877b c3877b = AbstractC3878c.this.f15698I;
            int i10 = this.f15734a;
            c3877b.setAlpha((int) (i10 + ((this.f15735b - i10) * f10)));
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            AbstractC3878c abstractC3878c = AbstractC3878c.this;
            int iAbs = !abstractC3878c.f15706Q ? abstractC3878c.f15696G - Math.abs(abstractC3878c.f15695F) : abstractC3878c.f15696G;
            AbstractC3878c abstractC3878c2 = AbstractC3878c.this;
            int i10 = abstractC3878c2.f15693D;
            AbstractC3878c.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - abstractC3878c2.f15691B.getTop());
            AbstractC3878c.this.f15698I.m17473e(1.0f - f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            AbstractC3878c.this.m17524p(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            AbstractC3878c abstractC3878c = AbstractC3878c.this;
            float f11 = abstractC3878c.f15694E;
            abstractC3878c.setAnimationProgress(f11 + ((-f11) * f10));
            AbstractC3878c.this.m17524p(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface i {
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo17528a();
    }

    public AbstractC3878c(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: A */
    private void m17507A(Animation.AnimationListener animationListener) {
        this.f15691B.setVisibility(0);
        this.f15698I.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
        b bVar = new b();
        this.f15699J = bVar;
        bVar.setDuration(this.f15723s);
        if (animationListener != null) {
            this.f15691B.m17464b(animationListener);
        }
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(this.f15699J);
    }

    /* JADX INFO: renamed from: a */
    private void m17508a(int i10, Animation.AnimationListener animationListener) {
        this.f15693D = i10;
        this.f15709T.reset();
        this.f15709T.setDuration(200L);
        this.f15709T.setInterpolator(this.f15690A);
        if (animationListener != null) {
            this.f15691B.m17464b(animationListener);
        }
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(this.f15709T);
    }

    /* JADX INFO: renamed from: b */
    private void m17509b(int i10, Animation.AnimationListener animationListener) {
        if (this.f15729y) {
            m17521z(i10, animationListener);
            return;
        }
        this.f15693D = i10;
        this.f15710U.reset();
        this.f15710U.setDuration(200L);
        this.f15710U.setInterpolator(this.f15690A);
        if (animationListener != null) {
            this.f15691B.m17464b(animationListener);
        }
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(this.f15710U);
    }

    /* JADX INFO: renamed from: d */
    private void m17510d() {
        this.f15691B = new C3876a(getContext());
        C3877b c3877b = new C3877b(getContext());
        this.f15698I = c3877b;
        c3877b.m17478l(1);
        this.f15691B.setImageDrawable(this.f15698I);
        this.f15691B.setVisibility(8);
        addView(this.f15691B);
    }

    /* JADX INFO: renamed from: f */
    private void m17511f() {
        if (this.f15711a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f15691B)) {
                    this.f15711a = childAt;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m17512g(float f10) {
        if (f10 > this.f15715e) {
            m17516t(true, true);
            return;
        }
        this.f15713c = false;
        this.f15698I.m17476j(0.0f, 0.0f);
        m17509b(this.f15724t, !this.f15729y ? new e() : null);
        this.f15698I.m17472d(false);
    }

    /* JADX INFO: renamed from: h */
    private boolean m17513h(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private void m17514i(float f10) {
        this.f15698I.m17472d(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.f15715e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.f15715e;
        int i10 = this.f15697H;
        if (i10 <= 0) {
            i10 = this.f15706Q ? this.f15696G - this.f15695F : this.f15696G;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.f15695F + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.f15691B.getVisibility() != 0) {
            this.f15691B.setVisibility(0);
        }
        if (!this.f15729y) {
            this.f15691B.setScaleX(1.0f);
            this.f15691B.setScaleY(1.0f);
        }
        if (this.f15729y) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f15715e));
        }
        if (f10 < this.f15715e) {
            if (this.f15698I.getAlpha() > 76 && !m17513h(this.f15701L)) {
                m17520x();
            }
        } else if (this.f15698I.getAlpha() < 255 && !m17513h(this.f15702M)) {
            m17519w();
        }
        this.f15698I.m17476j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f15698I.m17473e(Math.min(1.0f, fMax));
        this.f15698I.m17475g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f15724t);
    }

    /* JADX INFO: renamed from: q */
    private void m17515q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15728x) {
            this.f15728x = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f15691B.getBackground().setAlpha(i10);
        this.f15698I.setAlpha(i10);
    }

    /* JADX INFO: renamed from: t */
    private void m17516t(boolean z10, boolean z11) {
        if (this.f15713c != z10) {
            this.f15704O = z11;
            m17511f();
            this.f15713c = z10;
            if (z10) {
                m17508a(this.f15724t, this.f15708S);
            } else {
                m17527y(this.f15708S);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private Animation m17517u(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f15691B.m17464b(null);
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(dVar);
        return dVar;
    }

    /* JADX INFO: renamed from: v */
    private void m17518v(float f10) {
        float f11 = this.f15726v;
        float f12 = f10 - f11;
        int i10 = this.f15714d;
        if (f12 <= i10 || this.f15727w) {
            return;
        }
        this.f15725u = f11 + i10;
        this.f15727w = true;
        this.f15698I.setAlpha(76);
    }

    /* JADX INFO: renamed from: w */
    private void m17519w() {
        this.f15702M = m17517u(this.f15698I.getAlpha(), JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: x */
    private void m17520x() {
        this.f15701L = m17517u(this.f15698I.getAlpha(), 76);
    }

    /* JADX INFO: renamed from: z */
    private void m17521z(int i10, Animation.AnimationListener animationListener) {
        this.f15693D = i10;
        this.f15694E = this.f15691B.getScaleX();
        h hVar = new h();
        this.f15703N = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f15691B.m17464b(animationListener);
        }
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(this.f15703N);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo17522c() {
        View view = this.f15711a;
        return view instanceof ListView ? AbstractC3574g.m14766a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f15718n.m5968a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f15718n.m5969b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f15718n.m5970c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f15718n.m5973f(i10, i11, i12, i13, iArr);
    }

    /* JADX INFO: renamed from: e */
    public void m17523e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f15718n.m5972e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f15692C;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f15717i.m5991a();
    }

    public int getProgressCircleDiameter() {
        return this.f15705P;
    }

    public int getProgressViewEndOffset() {
        return this.f15696G;
    }

    public int getProgressViewStartOffset() {
        return this.f15695F;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f15718n.m5974j();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f15718n.m5976l();
    }

    @Override // p156N.InterfaceC1589D
    /* JADX INFO: renamed from: j */
    public void mo5989j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        m17523e(i10, i11, i12, i13, this.f15720p, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.f15720p[1] : i16;
        if (i17 >= 0 || mo17522c()) {
            return;
        }
        float fAbs = this.f15716f + Math.abs(i17);
        this.f15716f = fAbs;
        m17514i(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: k */
    public void mo5983k(View view, int i10, int i11, int i12, int i13, int i14) {
        mo5989j(view, i10, i11, i12, i13, i14, this.f15721q);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: l */
    public boolean mo5984l(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: m */
    public void mo5985m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: n */
    public void mo5986n(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: o */
    public void mo5987o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m17525r();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m17511f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f15730z && actionMasked == 0) {
            this.f15730z = false;
        }
        if (!isEnabled() || this.f15730z || mo17522c() || this.f15713c || this.f15722r) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f15695F - this.f15691B.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f15728x = pointerId;
            this.f15727w = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f15726v = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f15727w = false;
            this.f15728x = -1;
        } else if (actionMasked == 2) {
            int i10 = this.f15728x;
            if (i10 == -1) {
                Log.e(f15688V, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i10);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            m17518v(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f15727w = false;
            this.f15728x = -1;
        } else if (actionMasked == 6) {
            m17515q(motionEvent);
        }
        return this.f15727w;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f15711a == null) {
            m17511f();
        }
        View view = this.f15711a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f15691B.getMeasuredWidth();
        int measuredHeight2 = this.f15691B.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f15724t;
        this.f15691B.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f15711a == null) {
            m17511f();
        }
        View view = this.f15711a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f15691B.measure(View.MeasureSpec.makeMeasureSpec(this.f15705P, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f15705P, 1073741824));
        this.f15692C = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f15691B) {
                this.f15692C = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f15716f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f15716f = 0.0f;
                } else {
                    this.f15716f = f10 - f11;
                    iArr[1] = i11;
                }
                m17514i(this.f15716f);
            }
        }
        if (this.f15706Q && i11 > 0 && this.f15716f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f15691B.setVisibility(8);
        }
        int[] iArr2 = this.f15719o;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        mo5989j(view, i10, i11, i12, i13, 0, this.f15721q);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f15717i.m5992b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f15716f = 0.0f;
        this.f15722r = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f15741a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f15713c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f15730z || this.f15713c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f15717i.m5994d(view);
        this.f15722r = false;
        float f10 = this.f15716f;
        if (f10 > 0.0f) {
            m17512g(f10);
            this.f15716f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f15730z && actionMasked == 0) {
            this.f15730z = false;
        }
        if (!isEnabled() || this.f15730z || mo17522c() || this.f15713c || this.f15722r) {
            return false;
        }
        if (actionMasked == 0) {
            this.f15728x = motionEvent.getPointerId(0);
            this.f15727w = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15728x);
                if (iFindPointerIndex < 0) {
                    Log.e(f15688V, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f15727w) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.f15725u) * 0.5f;
                    this.f15727w = false;
                    m17512g(y10);
                }
                this.f15728x = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f15728x);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f15688V, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                m17518v(y11);
                if (this.f15727w) {
                    float f10 = (y11 - this.f15725u) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m17514i(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f15688V, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f15728x = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m17515q(motionEvent);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    void m17524p(float f10) {
        int i10 = this.f15693D;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f15695F - i10) * f10))) - this.f15691B.getTop());
    }

    /* JADX INFO: renamed from: r */
    void m17525r() {
        this.f15691B.clearAnimation();
        this.f15698I.stop();
        this.f15691B.setVisibility(8);
        setColorViewAlpha(JfifUtil.MARKER_FIRST_BYTE);
        if (this.f15729y) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f15695F - this.f15724t);
        }
        this.f15724t = this.f15691B.getTop();
    }

    /* JADX INFO: renamed from: s */
    public void m17526s(boolean z10, int i10, int i11) {
        this.f15729y = z10;
        this.f15695F = i10;
        this.f15696G = i11;
        this.f15706Q = true;
        m17525r();
        this.f15713c = false;
    }

    void setAnimationProgress(float f10) {
        this.f15691B.setScaleX(f10);
        this.f15691B.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m17511f();
        this.f15698I.m17474f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = AbstractC9471b.m40255d(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f15715e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        m17525r();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.f15707R = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f15718n.m5977m(z10);
    }

    public void setOnRefreshListener(j jVar) {
        this.f15712b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f15691B.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(AbstractC9471b.m40255d(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f15713c == z10) {
            m17516t(z10, false);
            return;
        }
        this.f15713c = z10;
        setTargetOffsetTopAndBottom((!this.f15706Q ? this.f15696G + this.f15695F : this.f15696G) - this.f15724t);
        this.f15704O = false;
        m17507A(this.f15708S);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.f15705P = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f15705P = (int) (displayMetrics.density * 40.0f);
            }
            this.f15691B.setImageDrawable(null);
            this.f15698I.m17478l(i10);
            this.f15691B.setImageDrawable(this.f15698I);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.f15697H = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f15691B.bringToFront();
        AbstractC1618W.m6080T(this.f15691B, i10);
        this.f15724t = this.f15691B.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f15718n.m5978o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f15718n.m5980q();
    }

    /* JADX INFO: renamed from: y */
    void m17527y(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.f15700K = cVar;
        cVar.setDuration(150L);
        this.f15691B.m17464b(animationListener);
        this.f15691B.clearAnimation();
        this.f15691B.startAnimation(this.f15700K);
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        final boolean f15741a;

        /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$k$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f15741a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f15741a ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f15741a = parcel.readByte() != 0;
        }
    }

    public AbstractC3878c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15713c = false;
        this.f15715e = -1.0f;
        this.f15719o = new int[2];
        this.f15720p = new int[2];
        this.f15721q = new int[2];
        this.f15728x = -1;
        this.f15692C = -1;
        this.f15708S = new a();
        this.f15709T = new f();
        this.f15710U = new g();
        this.f15714d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f15723s = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f15690A = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f15705P = (int) (displayMetrics.density * 40.0f);
        m17510d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f15696G = i10;
        this.f15715e = i10;
        this.f15717i = new C1591E(this);
        this.f15718n = new C1585B(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.f15705P;
        this.f15724t = i11;
        this.f15695F = i11;
        m17524p(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15689W);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            AbstractC3878c abstractC3878c = AbstractC3878c.this;
            if (!abstractC3878c.f15713c) {
                abstractC3878c.m17525r();
                return;
            }
            abstractC3878c.f15698I.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
            AbstractC3878c.this.f15698I.start();
            AbstractC3878c abstractC3878c2 = AbstractC3878c.this;
            if (abstractC3878c2.f15704O && (jVar = abstractC3878c2.f15712b) != null) {
                jVar.mo17528a();
            }
            AbstractC3878c abstractC3878c3 = AbstractC3878c.this;
            abstractC3878c3.f15724t = abstractC3878c3.f15691B.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC3878c abstractC3878c = AbstractC3878c.this;
            if (abstractC3878c.f15729y) {
                return;
            }
            abstractC3878c.m17527y(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }
}
