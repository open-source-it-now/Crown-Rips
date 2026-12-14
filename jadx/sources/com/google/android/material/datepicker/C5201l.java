package com.google.android.material.datepicker;

import android.os.Bundle;
import android.support.v4.media.session.AbstractC3267b;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.google.android.material.datepicker.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5201l<S> extends AbstractC5206q {

    /* JADX INFO: renamed from: b */
    private int f20898b;

    /* JADX INFO: renamed from: c */
    private C5190a f20899c;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5205p {
        a() {
        }
    }

    /* JADX INFO: renamed from: j */
    static C5201l m23060j(InterfaceC5193d interfaceC5193d, int i10, C5190a c5190a) {
        C5201l c5201l = new C5201l();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC5193d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c5190a);
        c5201l.setArguments(bundle);
        return c5201l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f20898b = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC3267b.m12643a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f20899c = (C5190a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f20898b));
        new a();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f20898b);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f20899c);
    }
}
