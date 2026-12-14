package io.sentry.android.core.internal.gestures;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.gestures.C7469b;
import io.sentry.internal.gestures.InterfaceC7468a;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.internal.gestures.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7151i {

    /* JADX INFO: renamed from: a */
    private static final int[] f28189a = new int[2];

    /* JADX INFO: renamed from: a */
    static C7469b m31195a(SentryAndroidOptions sentryAndroidOptions, View view, float f10, float f11, C7469b.a aVar) {
        List<InterfaceC7468a> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        C7469b c7469b = null;
        while (linkedList.size() > 0) {
            View view2 = (View) linkedList.poll();
            if (m31198d(view2, f10, f11)) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                        linkedList.add(viewGroup.getChildAt(i10));
                    }
                }
                for (int i11 = 0; i11 < gestureTargetLocators.size(); i11++) {
                    C7469b c7469bMo31166a = gestureTargetLocators.get(i11).mo31166a(view2, f10, f11, aVar);
                    if (c7469bMo31166a != null) {
                        if (aVar == C7469b.a.CLICKABLE) {
                            c7469b = c7469bMo31166a;
                        } else if (aVar == C7469b.a.SCROLLABLE) {
                            return c7469bMo31166a;
                        }
                    }
                }
            }
        }
        return c7469b;
    }

    /* JADX INFO: renamed from: b */
    public static String m31196b(View view) {
        int id = view.getId();
        if (id == -1 || m31197c(id)) {
            throw new Resources.NotFoundException();
        }
        Resources resources = view.getContext().getResources();
        return resources != null ? resources.getResourceEntryName(id) : "";
    }

    /* JADX INFO: renamed from: c */
    private static boolean m31197c(int i10) {
        return ((-16777216) & i10) == 0 && (i10 & 16777215) != 0;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m31198d(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        int[] iArr = f28189a;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return f10 >= ((float) i10) && f10 <= ((float) (i10 + view.getWidth())) && f11 >= ((float) i11) && f11 <= ((float) (i11 + view.getHeight()));
    }
}
