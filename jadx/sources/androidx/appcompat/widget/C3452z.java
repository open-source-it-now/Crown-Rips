package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.DialogInterfaceC3324b;
import androidx.appcompat.view.C3349d;
import p144M.AbstractC1451b;
import p376f.AbstractC6390a;
import p376f.AbstractC6396g;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;
import p439k.InterfaceC7813e;

/* JADX INFO: renamed from: androidx.appcompat.widget.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3452z extends Spinner {

    /* JADX INFO: renamed from: o */
    private static final int[] f12787o = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    private final C3428e f12788a;

    /* JADX INFO: renamed from: b */
    private final Context f12789b;

    /* JADX INFO: renamed from: c */
    private AbstractViewOnTouchListenerC3394K f12790c;

    /* JADX INFO: renamed from: d */
    private SpinnerAdapter f12791d;

    /* JADX INFO: renamed from: e */
    private final boolean f12792e;

    /* JADX INFO: renamed from: f */
    private h f12793f;

    /* JADX INFO: renamed from: i */
    int f12794i;

    /* JADX INFO: renamed from: n */
    final Rect f12795n;

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractViewOnTouchListenerC3394K {

        /* JADX INFO: renamed from: p */
        final /* synthetic */ f f12796p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, f fVar) {
            super(view);
            this.f12796p = fVar;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
        /* JADX INFO: renamed from: b */
        public InterfaceC7813e mo13101b() {
            return this.f12796p;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3394K
        /* JADX INFO: renamed from: c */
        public boolean mo13102c() {
            if (C3452z.this.getInternalPopup().mo13825a()) {
                return true;
            }
            C3452z.this.m13823b();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!C3452z.this.getInternalPopup().mo13825a()) {
                C3452z.this.m13823b();
            }
            ViewTreeObserver viewTreeObserver = C3452z.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {
        /* JADX INFO: renamed from: a */
        static void m13824a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (AbstractC1451b.m5365a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements h, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        DialogInterfaceC3324b f12799a;

        /* JADX INFO: renamed from: b */
        private ListAdapter f12800b;

        /* JADX INFO: renamed from: c */
        private CharSequence f12801c;

        d() {
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: a */
        public boolean mo13825a() {
            DialogInterfaceC3324b dialogInterfaceC3324b = this.f12799a;
            if (dialogInterfaceC3324b != null) {
                return dialogInterfaceC3324b.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: b */
        public int mo13826b() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: d */
        public void mo13827d(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C3452z.h
        public void dismiss() {
            DialogInterfaceC3324b dialogInterfaceC3324b = this.f12799a;
            if (dialogInterfaceC3324b != null) {
                dialogInterfaceC3324b.dismiss();
                this.f12799a = null;
            }
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: e */
        public CharSequence mo13828e() {
            return this.f12801c;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: g */
        public Drawable mo13829g() {
            return null;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: h */
        public void mo13830h(CharSequence charSequence) {
            this.f12801c = charSequence;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: j */
        public void mo13831j(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: k */
        public void mo13832k(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: l */
        public void mo13833l(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: m */
        public void mo13834m(int i10, int i11) {
            if (this.f12800b == null) {
                return;
            }
            DialogInterfaceC3324b.a aVar = new DialogInterfaceC3324b.a(C3452z.this.getPopupContext());
            CharSequence charSequence = this.f12801c;
            if (charSequence != null) {
                aVar.m12801m(charSequence);
            }
            DialogInterfaceC3324b dialogInterfaceC3324bM12789a = aVar.m12800l(this.f12800b, C3452z.this.getSelectedItemPosition(), this).m12789a();
            this.f12799a = dialogInterfaceC3324bM12789a;
            ListView listViewM12788l = dialogInterfaceC3324bM12789a.m12788l();
            listViewM12788l.setTextDirection(i10);
            listViewM12788l.setTextAlignment(i11);
            this.f12799a.show();
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: n */
        public int mo13835n() {
            return 0;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: o */
        public void mo13516o(ListAdapter listAdapter) {
            this.f12800b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C3452z.this.setSelection(i10);
            if (C3452z.this.getOnItemClickListener() != null) {
                C3452z.this.performItemClick(null, i10, this.f12800b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a */
        private SpinnerAdapter f12803a;

        /* JADX INFO: renamed from: b */
        private ListAdapter f12804b;

        public e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f12803a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f12804b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null || !(spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                return;
            }
            c.m13824a((ThemedSpinnerAdapter) spinnerAdapter, theme);
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f12804b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f12804b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f12803a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends C3396M implements h {

        /* JADX INFO: renamed from: M */
        private CharSequence f12805M;

        /* JADX INFO: renamed from: N */
        ListAdapter f12806N;

        /* JADX INFO: renamed from: O */
        private final Rect f12807O;

        /* JADX INFO: renamed from: P */
        private int f12808P;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C3452z f12810a;

            a(C3452z c3452z) {
                this.f12810a = c3452z;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                C3452z.this.setSelection(i10);
                if (C3452z.this.getOnItemClickListener() != null) {
                    f fVar = f.this;
                    C3452z.this.performItemClick(view, i10, fVar.f12806N.getItemId(i10));
                }
                f.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$f$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                f fVar = f.this;
                if (!fVar.m13839U(C3452z.this)) {
                    f.this.dismiss();
                } else {
                    f.this.m13837S();
                    f.super.show();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$f$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f12813a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f12813a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C3452z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f12813a);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f12807O = new Rect();
            m13496C(C3452z.this);
            m13502I(true);
            m13507O(0);
            m13504K(new a(C3452z.this));
        }

        /* JADX INFO: renamed from: S */
        void m13837S() {
            int i10;
            Drawable drawableM13512g = m13512g();
            if (drawableM13512g != null) {
                drawableM13512g.getPadding(C3452z.this.f12795n);
                i10 = AbstractC3433g0.m13740b(C3452z.this) ? C3452z.this.f12795n.right : -C3452z.this.f12795n.left;
            } else {
                Rect rect = C3452z.this.f12795n;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = C3452z.this.getPaddingLeft();
            int paddingRight = C3452z.this.getPaddingRight();
            int width = C3452z.this.getWidth();
            C3452z c3452z = C3452z.this;
            int i11 = c3452z.f12794i;
            if (i11 == -2) {
                int iM13822a = c3452z.m13822a((SpinnerAdapter) this.f12806N, m13512g());
                int i12 = C3452z.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C3452z.this.f12795n;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iM13822a > i13) {
                    iM13822a = i13;
                }
                m13498E(Math.max(iM13822a, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                m13498E((width - paddingLeft) - paddingRight);
            } else {
                m13498E(i11);
            }
            m13511d(AbstractC3433g0.m13740b(C3452z.this) ? i10 + (((width - paddingRight) - m13524y()) - m13838T()) : i10 + paddingLeft + m13838T());
        }

        /* JADX INFO: renamed from: T */
        public int m13838T() {
            return this.f12808P;
        }

        /* JADX INFO: renamed from: U */
        boolean m13839U(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f12807O);
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: e */
        public CharSequence mo13828e() {
            return this.f12805M;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: h */
        public void mo13830h(CharSequence charSequence) {
            this.f12805M = charSequence;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: l */
        public void mo13833l(int i10) {
            this.f12808P = i10;
        }

        @Override // androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: m */
        public void mo13834m(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo13135a = mo13135a();
            m13837S();
            m13501H(2);
            super.show();
            ListView listViewMo13137i = mo13137i();
            listViewMo13137i.setChoiceMode(1);
            listViewMo13137i.setTextDirection(i10);
            listViewMo13137i.setTextAlignment(i11);
            m13508P(C3452z.this.getSelectedItemPosition());
            if (zMo13135a || (viewTreeObserver = C3452z.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m13503J(new c(bVar));
        }

        @Override // androidx.appcompat.widget.C3396M, androidx.appcompat.widget.C3452z.h
        /* JADX INFO: renamed from: o */
        public void mo13516o(ListAdapter listAdapter) {
            super.mo13516o(listAdapter);
            this.f12806N = listAdapter;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        boolean f12815a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.z$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f12815a ? (byte) 1 : (byte) 0);
        }

        g(Parcel parcel) {
            super(parcel);
            this.f12815a = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.z$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface h {
        /* JADX INFO: renamed from: a */
        boolean mo13825a();

        /* JADX INFO: renamed from: b */
        int mo13826b();

        /* JADX INFO: renamed from: d */
        void mo13827d(int i10);

        void dismiss();

        /* JADX INFO: renamed from: e */
        CharSequence mo13828e();

        /* JADX INFO: renamed from: g */
        Drawable mo13829g();

        /* JADX INFO: renamed from: h */
        void mo13830h(CharSequence charSequence);

        /* JADX INFO: renamed from: j */
        void mo13831j(Drawable drawable);

        /* JADX INFO: renamed from: k */
        void mo13832k(int i10);

        /* JADX INFO: renamed from: l */
        void mo13833l(int i10);

        /* JADX INFO: renamed from: m */
        void mo13834m(int i10, int i11);

        /* JADX INFO: renamed from: n */
        int mo13835n();

        /* JADX INFO: renamed from: o */
        void mo13516o(ListAdapter listAdapter);
    }

    public C3452z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24263I);
    }

    /* JADX INFO: renamed from: a */
    int m13822a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f12795n);
        Rect rect = this.f12795n;
        return iMax2 + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: b */
    void m13823b() {
        this.f12793f.mo13834m(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        h hVar = this.f12793f;
        return hVar != null ? hVar.mo13826b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        h hVar = this.f12793f;
        return hVar != null ? hVar.mo13835n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f12793f != null ? this.f12794i : super.getDropDownWidth();
    }

    final h getInternalPopup() {
        return this.f12793f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        h hVar = this.f12793f;
        return hVar != null ? hVar.mo13829g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f12789b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        h hVar = this.f12793f;
        return hVar != null ? hVar.mo13828e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.f12793f;
        if (hVar == null || !hVar.mo13825a()) {
            return;
        }
        this.f12793f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f12793f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m13822a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        if (!gVar.f12815a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        h hVar = this.f12793f;
        gVar.f12815a = hVar != null && hVar.mo13825a();
        return gVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC3394K abstractViewOnTouchListenerC3394K = this.f12790c;
        if (abstractViewOnTouchListenerC3394K == null || !abstractViewOnTouchListenerC3394K.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        h hVar = this.f12793f;
        if (hVar == null) {
            return super.performClick();
        }
        if (hVar.mo13825a()) {
            return true;
        }
        m13823b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        h hVar = this.f12793f;
        if (hVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            hVar.mo13833l(i10);
            this.f12793f.mo13827d(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        h hVar = this.f12793f;
        if (hVar != null) {
            hVar.mo13832k(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f12793f != null) {
            this.f12794i = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        h hVar = this.f12793f;
        if (hVar != null) {
            hVar.mo13831j(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(AbstractC6628a.m29023b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        h hVar = this.f12793f;
        if (hVar != null) {
            hVar.mo13830h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12788a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public C3452z(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f12792e) {
            this.f12791d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f12793f != null) {
            Context context = this.f12789b;
            if (context == null) {
                context = getContext();
            }
            this.f12793f.mo13516o(new e(spinnerAdapter, context.getTheme()));
        }
    }

    public C3452z(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.z] */
    public C3452z(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrM13678q;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f12795n = new Rect();
        AbstractC3414V.m13649a(this, getContext());
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24563g2, i10, 0);
        this.f12788a = new C3428e(this);
        if (theme != null) {
            this.f12789b = new C3349d(context, theme);
        } else {
            int iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24588l2, 0);
            if (iM13675n != 0) {
                this.f12789b = new C3349d(context, iM13675n);
            } else {
                this.f12789b = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12787o, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            d dVar = new d();
                            this.f12793f = dVar;
                            dVar.mo13830h(c3419zM13661v.m13676o(AbstractC6399j.f24578j2));
                        } else if (i11 == 1) {
                            f fVar = new f(this.f12789b, attributeSet, i10);
                            C3419Z c3419zM13661v2 = C3419Z.m13661v(this.f12789b, attributeSet, AbstractC6399j.f24563g2, i10, 0);
                            this.f12794i = c3419zM13661v2.m13674m(AbstractC6399j.f24583k2, -2);
                            fVar.m13513j(c3419zM13661v2.m13668g(AbstractC6399j.f24573i2));
                            fVar.mo13830h(c3419zM13661v.m13676o(AbstractC6399j.f24578j2));
                            c3419zM13661v2.m13682x();
                            this.f12793f = fVar;
                            this.f12790c = new a(this, fVar);
                        }
                        charSequenceArrM13678q = c3419zM13661v.m13678q(AbstractC6399j.f24568h2);
                        if (charSequenceArrM13678q != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM13678q);
                            arrayAdapter.setDropDownViewResource(AbstractC6396g.f24400q);
                            setAdapter(arrayAdapter);
                        }
                        c3419zM13661v.m13682x();
                        this.f12792e = true;
                        spinnerAdapter = this.f12791d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f12791d = null;
                        }
                        this.f12788a.m13729e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                d dVar2 = new d();
                this.f12793f = dVar2;
                dVar2.mo13830h(c3419zM13661v.m13676o(AbstractC6399j.f24578j2));
            } else if (i11 == 1) {
                f fVar2 = new f(this.f12789b, attributeSet, i10);
                C3419Z c3419zM13661v3 = C3419Z.m13661v(this.f12789b, attributeSet, AbstractC6399j.f24563g2, i10, 0);
                this.f12794i = c3419zM13661v3.m13674m(AbstractC6399j.f24583k2, -2);
                fVar2.m13513j(c3419zM13661v3.m13668g(AbstractC6399j.f24573i2));
                fVar2.mo13830h(c3419zM13661v.m13676o(AbstractC6399j.f24578j2));
                c3419zM13661v3.m13682x();
                this.f12793f = fVar2;
                this.f12790c = new a(this, fVar2);
            }
            charSequenceArrM13678q = c3419zM13661v.m13678q(AbstractC6399j.f24568h2);
            if (charSequenceArrM13678q != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM13678q);
                arrayAdapter2.setDropDownViewResource(AbstractC6396g.f24400q);
                setAdapter(arrayAdapter2);
            }
            c3419zM13661v.m13682x();
            this.f12792e = true;
            spinnerAdapter = this.f12791d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f12791d = null;
            }
            this.f12788a.m13729e(attributeSet, i10);
        } catch (Throwable th2) {
            th = th2;
            r10 = r11;
        }
    }
}
