package p281X4;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: X4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnTouchListenerC2821a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private final Dialog f10111a;

    /* JADX INFO: renamed from: b */
    private final int f10112b;

    /* JADX INFO: renamed from: c */
    private final int f10113c;

    /* JADX INFO: renamed from: d */
    private final int f10114d;

    public ViewOnTouchListenerC2821a(Dialog dialog, Rect rect) {
        this.f10111a = dialog;
        this.f10112b = rect.left;
        this.f10113c = rect.top;
        this.f10114d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f10112b + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f10113c + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        view.performClick();
        return this.f10111a.onTouchEvent(motionEventObtain);
    }
}
