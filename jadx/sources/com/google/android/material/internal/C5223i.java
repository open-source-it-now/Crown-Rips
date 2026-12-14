package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p355d5.AbstractC6014f;
import p355d5.C6012d;

/* JADX INFO: renamed from: com.google.android.material.internal.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5223i {

    /* JADX INFO: renamed from: c */
    private float f21063c;

    /* JADX INFO: renamed from: d */
    private float f21064d;

    /* JADX INFO: renamed from: g */
    private C6012d f21067g;

    /* JADX INFO: renamed from: a */
    private final TextPaint f21061a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    private final AbstractC6014f f21062b = new a();

    /* JADX INFO: renamed from: e */
    private boolean f21065e = true;

    /* JADX INFO: renamed from: f */
    private WeakReference f21066f = new WeakReference(null);

    /* JADX INFO: renamed from: com.google.android.material.internal.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC6014f {
        a() {
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: a */
        public void mo22836a(int i10) {
            C5223i.this.f21065e = true;
            b bVar = (b) C5223i.this.f21066f.get();
            if (bVar != null) {
                bVar.mo22931a();
            }
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: b */
        public void mo22837b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            C5223i.this.f21065e = true;
            b bVar = (b) C5223i.this.f21066f.get();
            if (bVar != null) {
                bVar.mo22931a();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo22931a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C5223i(b bVar) {
        m23251i(bVar);
    }

    /* JADX INFO: renamed from: c */
    private float m23245c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f21061a.getFontMetrics().ascent);
    }

    /* JADX INFO: renamed from: d */
    private float m23246d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f21061a.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: h */
    private void m23247h(String str) {
        this.f21063c = m23246d(str);
        this.f21064d = m23245c(str);
        this.f21065e = false;
    }

    /* JADX INFO: renamed from: e */
    public C6012d m23248e() {
        return this.f21067g;
    }

    /* JADX INFO: renamed from: f */
    public TextPaint m23249f() {
        return this.f21061a;
    }

    /* JADX INFO: renamed from: g */
    public float m23250g(String str) {
        if (!this.f21065e) {
            return this.f21063c;
        }
        m23247h(str);
        return this.f21063c;
    }

    /* JADX INFO: renamed from: i */
    public void m23251i(b bVar) {
        this.f21066f = new WeakReference(bVar);
    }

    /* JADX INFO: renamed from: j */
    public void m23252j(C6012d c6012d, Context context) {
        if (this.f21067g != c6012d) {
            this.f21067g = c6012d;
            if (c6012d != null) {
                c6012d.m25575q(context, this.f21061a, this.f21062b);
                b bVar = (b) this.f21066f.get();
                if (bVar != null) {
                    this.f21061a.drawableState = bVar.getState();
                }
                c6012d.m25574p(context, this.f21061a, this.f21062b);
                this.f21065e = true;
            }
            b bVar2 = (b) this.f21066f.get();
            if (bVar2 != null) {
                bVar2.mo22931a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m23253k(boolean z10) {
        this.f21065e = z10;
    }

    /* JADX INFO: renamed from: l */
    public void m23254l(Context context) {
        this.f21067g.m25574p(context, this.f21061a, this.f21062b);
    }
}
