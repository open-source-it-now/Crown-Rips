package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: renamed from: androidx.core.widget.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3573f extends AbstractViewOnTouchListenerC3568a {

    /* JADX INFO: renamed from: y */
    private final ListView f14072y;

    public C3573f(ListView listView) {
        super(listView);
        this.f14072y = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3568a
    /* JADX INFO: renamed from: a */
    public boolean mo14707a(int i10) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3568a
    /* JADX INFO: renamed from: b */
    public boolean mo14708b(int i10) {
        ListView listView = this.f14072y;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i11 = firstVisiblePosition + childCount;
        if (i10 > 0) {
            if (i11 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i10 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3568a
    /* JADX INFO: renamed from: j */
    public void mo14710j(int i10, int i11) {
        this.f14072y.scrollListBy(i11);
    }
}
