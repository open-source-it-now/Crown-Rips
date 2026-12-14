package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.widget.AbstractC3575h;
import com.google.android.gms.common.api.Api;
import p376f.AbstractC6390a;
import p376f.AbstractC6399j;
import p439k.InterfaceC7813e;

/* JADX INFO: renamed from: androidx.appcompat.widget.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3396M implements InterfaceC7813e {

    /* JADX INFO: renamed from: A */
    private AdapterView.OnItemClickListener f12441A;

    /* JADX INFO: renamed from: B */
    private AdapterView.OnItemSelectedListener f12442B;

    /* JADX INFO: renamed from: C */
    final i f12443C;

    /* JADX INFO: renamed from: D */
    private final h f12444D;

    /* JADX INFO: renamed from: E */
    private final g f12445E;

    /* JADX INFO: renamed from: F */
    private final e f12446F;

    /* JADX INFO: renamed from: G */
    private Runnable f12447G;

    /* JADX INFO: renamed from: H */
    final Handler f12448H;

    /* JADX INFO: renamed from: I */
    private final Rect f12449I;

    /* JADX INFO: renamed from: J */
    private Rect f12450J;

    /* JADX INFO: renamed from: K */
    private boolean f12451K;

    /* JADX INFO: renamed from: L */
    PopupWindow f12452L;

    /* JADX INFO: renamed from: a */
    private Context f12453a;

    /* JADX INFO: renamed from: b */
    private ListAdapter f12454b;

    /* JADX INFO: renamed from: c */
    C3392I f12455c;

    /* JADX INFO: renamed from: d */
    private int f12456d;

    /* JADX INFO: renamed from: e */
    private int f12457e;

    /* JADX INFO: renamed from: f */
    private int f12458f;

    /* JADX INFO: renamed from: i */
    private int f12459i;

    /* JADX INFO: renamed from: n */
    private int f12460n;

    /* JADX INFO: renamed from: o */
    private boolean f12461o;

    /* JADX INFO: renamed from: p */
    private boolean f12462p;

    /* JADX INFO: renamed from: q */
    private boolean f12463q;

    /* JADX INFO: renamed from: r */
    private int f12464r;

    /* JADX INFO: renamed from: s */
    private boolean f12465s;

    /* JADX INFO: renamed from: t */
    private boolean f12466t;

    /* JADX INFO: renamed from: u */
    int f12467u;

    /* JADX INFO: renamed from: v */
    private View f12468v;

    /* JADX INFO: renamed from: w */
    private int f12469w;

    /* JADX INFO: renamed from: x */
    private DataSetObserver f12470x;

    /* JADX INFO: renamed from: y */
    private View f12471y;

    /* JADX INFO: renamed from: z */
    private Drawable f12472z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM13519s = C3396M.this.m13519s();
            if (viewM13519s == null || viewM13519s.getWindowToken() == null) {
                return;
            }
            C3396M.this.show();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static int m13526a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {
        /* JADX INFO: renamed from: a */
        static void m13527a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* JADX INFO: renamed from: b */
        static void m13528b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3396M.this.m13517q();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C3396M.this.mo13135a()) {
                C3396M.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C3396M.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C3396M.this.f12452L) != null && popupWindow.isShowing() && x10 >= 0 && x10 < C3396M.this.f12452L.getWidth() && y10 >= 0 && y10 < C3396M.this.f12452L.getHeight()) {
                C3396M c3396m = C3396M.this;
                c3396m.f12448H.postDelayed(c3396m.f12443C, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            C3396M c3396m2 = C3396M.this;
            c3396m2.f12448H.removeCallbacks(c3396m2.f12443C);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3392I c3392i = C3396M.this.f12455c;
            if (c3392i == null || !c3392i.isAttachedToWindow() || C3396M.this.f12455c.getCount() <= C3396M.this.f12455c.getChildCount()) {
                return;
            }
            int childCount = C3396M.this.f12455c.getChildCount();
            C3396M c3396m = C3396M.this;
            if (childCount <= c3396m.f12467u) {
                c3396m.f12452L.setInputMethodMode(2);
                C3396M.this.show();
            }
        }
    }

    public C3396M(Context context) {
        this(context, null, AbstractC6390a.f24258D);
    }

    /* JADX INFO: renamed from: B */
    private void m13491B() {
        View view = this.f12468v;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f12468v);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m13492N(boolean z10) {
        d.m13528b(this.f12452L, z10);
    }

    /* JADX INFO: renamed from: p */
    private int m13493p() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f12455c == null) {
            Context context = this.f12453a;
            this.f12447G = new a();
            C3392I c3392iMo13518r = mo13518r(context, !this.f12451K);
            this.f12455c = c3392iMo13518r;
            Drawable drawable = this.f12472z;
            if (drawable != null) {
                c3392iMo13518r.setSelector(drawable);
            }
            this.f12455c.setAdapter(this.f12454b);
            this.f12455c.setOnItemClickListener(this.f12441A);
            this.f12455c.setFocusable(true);
            this.f12455c.setFocusableInTouchMode(true);
            this.f12455c.setOnItemSelectedListener(new b());
            this.f12455c.setOnScrollListener(this.f12445E);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f12442B;
            if (onItemSelectedListener != null) {
                this.f12455c.setOnItemSelectedListener(onItemSelectedListener);
            }
            C3392I c3392i = this.f12455c;
            View view2 = this.f12468v;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f12469w;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c3392i, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f12469w);
                } else {
                    linearLayout.addView(c3392i, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f12457e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c3392i;
            }
            this.f12452L.setContentView(view);
        } else {
            View view3 = this.f12468v;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f12452L.getBackground();
        if (background != null) {
            background.getPadding(this.f12449I);
            Rect rect = this.f12449I;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f12461o) {
                this.f12459i = -i14;
            }
        } else {
            this.f12449I.setEmpty();
            i10 = 0;
        }
        int iM13494t = m13494t(m13519s(), this.f12459i, this.f12452L.getInputMethodMode() == 2);
        if (this.f12465s || this.f12456d == -1) {
            return iM13494t + i10;
        }
        int i15 = this.f12457e;
        if (i15 == -2) {
            int i16 = this.f12453a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f12449I;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f12453a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f12449I;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo13452d = this.f12455c.mo13452d(iMakeMeasureSpec, 0, -1, iM13494t - measuredHeight, -1);
        if (iMo13452d > 0) {
            measuredHeight += i10 + this.f12455c.getPaddingTop() + this.f12455c.getPaddingBottom();
        }
        return iMo13452d + measuredHeight;
    }

    /* JADX INFO: renamed from: t */
    private int m13494t(View view, int i10, boolean z10) {
        return c.m13526a(this.f12452L, view, i10, z10);
    }

    /* JADX INFO: renamed from: A */
    public boolean m13495A() {
        return this.f12451K;
    }

    /* JADX INFO: renamed from: C */
    public void m13496C(View view) {
        this.f12471y = view;
    }

    /* JADX INFO: renamed from: D */
    public void m13497D(int i10) {
        this.f12452L.setAnimationStyle(i10);
    }

    /* JADX INFO: renamed from: E */
    public void m13498E(int i10) {
        Drawable background = this.f12452L.getBackground();
        if (background == null) {
            m13509Q(i10);
            return;
        }
        background.getPadding(this.f12449I);
        Rect rect = this.f12449I;
        this.f12457e = rect.left + rect.right + i10;
    }

    /* JADX INFO: renamed from: F */
    public void m13499F(int i10) {
        this.f12464r = i10;
    }

    /* JADX INFO: renamed from: G */
    public void m13500G(Rect rect) {
        this.f12450J = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: H */
    public void m13501H(int i10) {
        this.f12452L.setInputMethodMode(i10);
    }

    /* JADX INFO: renamed from: I */
    public void m13502I(boolean z10) {
        this.f12451K = z10;
        this.f12452L.setFocusable(z10);
    }

    /* JADX INFO: renamed from: J */
    public void m13503J(PopupWindow.OnDismissListener onDismissListener) {
        this.f12452L.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: K */
    public void m13504K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f12441A = onItemClickListener;
    }

    /* JADX INFO: renamed from: L */
    public void m13505L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f12442B = onItemSelectedListener;
    }

    /* JADX INFO: renamed from: M */
    public void m13506M(boolean z10) {
        this.f12463q = true;
        this.f12462p = z10;
    }

    /* JADX INFO: renamed from: O */
    public void m13507O(int i10) {
        this.f12469w = i10;
    }

    /* JADX INFO: renamed from: P */
    public void m13508P(int i10) {
        C3392I c3392i = this.f12455c;
        if (!mo13135a() || c3392i == null) {
            return;
        }
        c3392i.setListSelectionHidden(false);
        c3392i.setSelection(i10);
        if (c3392i.getChoiceMode() != 0) {
            c3392i.setItemChecked(i10, true);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m13509Q(int i10) {
        this.f12457e = i10;
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: a */
    public boolean mo13135a() {
        return this.f12452L.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public int m13510b() {
        return this.f12458f;
    }

    /* JADX INFO: renamed from: d */
    public void m13511d(int i10) {
        this.f12458f = i10;
    }

    @Override // p439k.InterfaceC7813e
    public void dismiss() {
        this.f12452L.dismiss();
        m13491B();
        this.f12452L.setContentView(null);
        this.f12455c = null;
        this.f12448H.removeCallbacks(this.f12443C);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m13512g() {
        return this.f12452L.getBackground();
    }

    @Override // p439k.InterfaceC7813e
    /* JADX INFO: renamed from: i */
    public ListView mo13137i() {
        return this.f12455c;
    }

    /* JADX INFO: renamed from: j */
    public void m13513j(Drawable drawable) {
        this.f12452L.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: k */
    public void m13514k(int i10) {
        this.f12459i = i10;
        this.f12461o = true;
    }

    /* JADX INFO: renamed from: n */
    public int m13515n() {
        if (this.f12461o) {
            return this.f12459i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public void mo13516o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f12470x;
        if (dataSetObserver == null) {
            this.f12470x = new f();
        } else {
            ListAdapter listAdapter2 = this.f12454b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f12454b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f12470x);
        }
        C3392I c3392i = this.f12455c;
        if (c3392i != null) {
            c3392i.setAdapter(this.f12454b);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m13517q() {
        C3392I c3392i = this.f12455c;
        if (c3392i != null) {
            c3392i.setListSelectionHidden(true);
            c3392i.requestLayout();
        }
    }

    /* JADX INFO: renamed from: r */
    C3392I mo13518r(Context context, boolean z10) {
        return new C3392I(context, z10);
    }

    /* JADX INFO: renamed from: s */
    public View m13519s() {
        return this.f12471y;
    }

    @Override // p439k.InterfaceC7813e
    public void show() {
        int iM13493p = m13493p();
        boolean zM13525z = m13525z();
        AbstractC3575h.m14768b(this.f12452L, this.f12460n);
        if (this.f12452L.isShowing()) {
            if (m13519s().isAttachedToWindow()) {
                int width = this.f12457e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m13519s().getWidth();
                }
                int i10 = this.f12456d;
                if (i10 == -1) {
                    if (!zM13525z) {
                        iM13493p = -1;
                    }
                    if (zM13525z) {
                        this.f12452L.setWidth(this.f12457e == -1 ? -1 : 0);
                        this.f12452L.setHeight(0);
                    } else {
                        this.f12452L.setWidth(this.f12457e == -1 ? -1 : 0);
                        this.f12452L.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iM13493p = i10;
                }
                this.f12452L.setOutsideTouchable((this.f12466t || this.f12465s) ? false : true);
                this.f12452L.update(m13519s(), this.f12458f, this.f12459i, width < 0 ? -1 : width, iM13493p < 0 ? -1 : iM13493p);
                return;
            }
            return;
        }
        int width2 = this.f12457e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m13519s().getWidth();
        }
        int i11 = this.f12456d;
        if (i11 == -1) {
            iM13493p = -1;
        } else if (i11 != -2) {
            iM13493p = i11;
        }
        this.f12452L.setWidth(width2);
        this.f12452L.setHeight(iM13493p);
        m13492N(true);
        this.f12452L.setOutsideTouchable((this.f12466t || this.f12465s) ? false : true);
        this.f12452L.setTouchInterceptor(this.f12444D);
        if (this.f12463q) {
            AbstractC3575h.m14767a(this.f12452L, this.f12462p);
        }
        d.m13527a(this.f12452L, this.f12450J);
        AbstractC3575h.m14769c(this.f12452L, m13519s(), this.f12458f, this.f12459i, this.f12464r);
        this.f12455c.setSelection(-1);
        if (!this.f12451K || this.f12455c.isInTouchMode()) {
            m13517q();
        }
        if (this.f12451K) {
            return;
        }
        this.f12448H.post(this.f12446F);
    }

    /* JADX INFO: renamed from: u */
    public Object m13520u() {
        if (mo13135a()) {
            return this.f12455c.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public long m13521v() {
        if (mo13135a()) {
            return this.f12455c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: w */
    public int m13522w() {
        if (mo13135a()) {
            return this.f12455c.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public View m13523x() {
        if (mo13135a()) {
            return this.f12455c.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public int m13524y() {
        return this.f12457e;
    }

    /* JADX INFO: renamed from: z */
    public boolean m13525z() {
        return this.f12452L.getInputMethodMode() == 2;
    }

    public C3396M(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public C3396M(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f12456d = -2;
        this.f12457e = -2;
        this.f12460n = 1002;
        this.f12464r = 0;
        this.f12465s = false;
        this.f12466t = false;
        this.f12467u = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f12469w = 0;
        this.f12443C = new i();
        this.f12444D = new h();
        this.f12445E = new g();
        this.f12446F = new e();
        this.f12449I = new Rect();
        this.f12453a = context;
        this.f12448H = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6399j.f24587l1, i10, i11);
        this.f12458f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6399j.f24592m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6399j.f24597n1, 0);
        this.f12459i = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f12461o = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C3445s c3445s = new C3445s(context, attributeSet, i10, i11);
        this.f12452L = c3445s;
        c3445s.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            C3392I c3392i;
            if (i10 == -1 || (c3392i = C3396M.this.f12455c) == null) {
                return;
            }
            c3392i.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.M$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || C3396M.this.m13525z() || C3396M.this.f12452L.getContentView() == null) {
                return;
            }
            C3396M c3396m = C3396M.this;
            c3396m.f12448H.removeCallbacks(c3396m.f12443C);
            C3396M.this.f12443C.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
