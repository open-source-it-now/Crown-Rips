package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: androidx.core.widget.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3575h {

    /* JADX INFO: renamed from: androidx.core.widget.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m14770a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }

        /* JADX INFO: renamed from: b */
        static void m14771b(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14767a(PopupWindow popupWindow, boolean z10) {
        a.m14770a(popupWindow, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m14768b(PopupWindow popupWindow, int i10) {
        a.m14771b(popupWindow, i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m14769c(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
        popupWindow.showAsDropDown(view, i10, i11, i12);
    }
}
