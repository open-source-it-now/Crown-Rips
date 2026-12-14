package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: E */
    private final Chip f21414E;

    /* JADX INFO: renamed from: F */
    private final Chip f21415F;

    /* JADX INFO: renamed from: G */
    private final ClockHandView f21416G;

    /* JADX INFO: renamed from: H */
    private final ClockFaceView f21417H;

    /* JADX INFO: renamed from: I */
    private final MaterialButtonToggleGroup f21418I;

    /* JADX INFO: renamed from: J */
    private final View.OnClickListener f21419J;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnClickListenerC5285a implements View.OnClickListener {
        ViewOnClickListenerC5285a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m23737C(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5286b extends GestureDetector.SimpleOnGestureListener {
        C5286b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m23738D(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnTouchListenerC5287c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f21422a;

        ViewOnTouchListenerC5287c(GestureDetector gestureDetector) {
            this.f21422a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f21422a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface InterfaceC5288d {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface InterfaceC5289e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: C */
    static /* synthetic */ InterfaceC5289e m23737C(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: D */
    static /* synthetic */ InterfaceC5288d m23738D(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: E */
    private void m23739E() {
        this.f21414E.setTag(AbstractC1789e.f6007E, 12);
        this.f21415F.setTag(AbstractC1789e.f6007E, 10);
        this.f21414E.setOnClickListener(this.f21419J);
        this.f21415F.setOnClickListener(this.f21419J);
        this.f21414E.setAccessibilityClassName("android.view.View");
        this.f21415F.setAccessibilityClassName("android.view.View");
    }

    /* JADX INFO: renamed from: F */
    private void m23740F() {
        ViewOnTouchListenerC5287c viewOnTouchListenerC5287c = new ViewOnTouchListenerC5287c(new GestureDetector(getContext(), new C5286b()));
        this.f21414E.setOnTouchListener(viewOnTouchListenerC5287c);
        this.f21415F.setOnTouchListener(viewOnTouchListenerC5287c);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f21415F.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21419J = new ViewOnClickListenerC5285a();
        LayoutInflater.from(context).inflate(AbstractC1791g.f6054i, this);
        this.f21417H = (ClockFaceView) findViewById(AbstractC1789e.f6027i);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(AbstractC1789e.f6030l);
        this.f21418I = materialButtonToggleGroup;
        materialButtonToggleGroup.m22593q(new MaterialButtonToggleGroup.InterfaceC5168b() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC5168b
            /* JADX INFO: renamed from: a */
            public final void mo22597a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i11, boolean z10) {
                this.f21437a.getClass();
            }
        });
        this.f21414E = (Chip) findViewById(AbstractC1789e.f6033o);
        this.f21415F = (Chip) findViewById(AbstractC1789e.f6031m);
        this.f21416G = (ClockHandView) findViewById(AbstractC1789e.f6028j);
        m23740F();
        m23739E();
    }
}
