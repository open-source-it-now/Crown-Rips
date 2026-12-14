package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5206q extends Fragment {

    /* JADX INFO: renamed from: a */
    protected final LinkedHashSet f20921a = new LinkedHashSet();

    AbstractC5206q() {
    }

    /* JADX INFO: renamed from: h */
    boolean mo23034h(AbstractC5205p abstractC5205p) {
        return this.f20921a.add(abstractC5205p);
    }

    /* JADX INFO: renamed from: i */
    void m23096i() {
        this.f20921a.clear();
    }
}
