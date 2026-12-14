package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C3442p;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p204R.AbstractC2105a;
import p376f.AbstractC6390a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class CheckableImageButton extends C3442p implements Checkable {

    /* JADX INFO: renamed from: i */
    private static final int[] f20940i = {R.attr.state_checked};

    /* JADX INFO: renamed from: d */
    private boolean f20941d;

    /* JADX INFO: renamed from: e */
    private boolean f20942e;

    /* JADX INFO: renamed from: f */
    private boolean f20943f;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5212a extends C1622a {
        C5212a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: f */
        public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo6222f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6920n0(CheckableImageButton.this.m23141a());
            c1759i.m6921o0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C5213b extends AbstractC2105a {
        public static final Parcelable.Creator<C5213b> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        boolean f20945c;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5213b createFromParcel(Parcel parcel) {
                return new C5213b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5213b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5213b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5213b[] newArray(int i10) {
                return new C5213b[i10];
            }
        }

        public C5213b(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: b */
        private void m23142b(Parcel parcel) {
            this.f20945c = parcel.readInt() == 1;
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f20945c ? 1 : 0);
        }

        public C5213b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m23142b(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24256B);
    }

    /* JADX INFO: renamed from: a */
    public boolean m23141a() {
        return this.f20942e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f20941d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f20941d) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f20940i;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5213b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5213b c5213b = (C5213b) parcelable;
        super.onRestoreInstanceState(c5213b.m8120a());
        setChecked(c5213b.f20945c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C5213b c5213b = new C5213b(super.onSaveInstanceState());
        c5213b.f20945c = this.f20941d;
        return c5213b;
    }

    public void setCheckable(boolean z10) {
        if (this.f20942e != z10) {
            this.f20942e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f20942e || this.f20941d == z10) {
            return;
        }
        this.f20941d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z10) {
        this.f20943f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f20943f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f20941d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20942e = true;
        this.f20943f = true;
        AbstractC1618W.m6104i0(this, new C5212a());
    }
}
