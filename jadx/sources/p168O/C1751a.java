package p168O;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: O.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1751a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    private final int f5768a;

    /* JADX INFO: renamed from: b */
    private final C1759i f5769b;

    /* JADX INFO: renamed from: c */
    private final int f5770c;

    public C1751a(int i10, C1759i c1759i, int i11) {
        this.f5768a = i10;
        this.f5769b = c1759i;
        this.f5770c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5768a);
        this.f5769b.m6909h0(this.f5770c, bundle);
    }
}
