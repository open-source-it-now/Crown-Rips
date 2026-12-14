package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.AbstractC5077u;
import com.facebook.C4322M;
import com.facebook.InterfaceC4473r;
import p430j3.C7754a;
import p545s4.AbstractC8962e;

/* JADX INFO: renamed from: com.facebook.share.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5040d extends AbstractC5077u {

    /* JADX INFO: renamed from: p */
    private AbstractC8962e f20070p;

    /* JADX INFO: renamed from: q */
    private int f20071q;

    /* JADX INFO: renamed from: r */
    private boolean f20072r;

    /* JADX INFO: renamed from: s */
    private InterfaceC4473r f20073s;

    /* JADX INFO: renamed from: com.facebook.share.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                AbstractC5040d.this.m22222b(view);
                AbstractC5040d.this.getDialog().m26285m(AbstractC5040d.this.getShareContent());
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
    }

    protected AbstractC5040d(Context context, AttributeSet attributeSet, int i10, String str, String str2) {
        super(context, attributeSet, i10, 0, str, str2);
        this.f20071q = 0;
        this.f20072r = false;
        this.f20071q = isInEditMode() ? 0 : getDefaultRequestCode();
        m22048o(false);
    }

    /* JADX INFO: renamed from: o */
    private void m22048o(boolean z10) {
        setEnabled(z10);
        this.f20072r = false;
    }

    @Override // com.facebook.AbstractC5077u
    /* JADX INFO: renamed from: c */
    protected void mo19906c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super.mo19906c(context, attributeSet, i10, i11);
        setInternalOnClickListener(getShareOnClickListener());
    }

    protected InterfaceC4473r getCallbackManager() {
        return this.f20073s;
    }

    protected abstract C5041e getDialog();

    @Override // com.facebook.AbstractC5077u
    public int getRequestCode() {
        return this.f20071q;
    }

    public AbstractC8962e getShareContent() {
        return this.f20070p;
    }

    protected View.OnClickListener getShareOnClickListener() {
        return new a();
    }

    /* JADX INFO: renamed from: n */
    protected boolean m22049n() {
        return getDialog().m26279b(getShareContent());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f20072r = true;
    }

    protected void setRequestCode(int i10) {
        if (!C4322M.m18977H(i10)) {
            this.f20071q = i10;
            return;
        }
        throw new IllegalArgumentException("Request code " + i10 + " cannot be within the range reserved by the Facebook SDK.");
    }

    public void setShareContent(AbstractC8962e abstractC8962e) {
        this.f20070p = abstractC8962e;
        if (this.f20072r) {
            return;
        }
        m22048o(m22049n());
    }
}
