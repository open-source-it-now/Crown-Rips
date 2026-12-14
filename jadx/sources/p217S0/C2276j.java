package p217S0;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import p289Y0.C2904e;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6418p;
import p389g.AbstractC6628a;
import p391g1.C6645c;

/* JADX INFO: renamed from: S0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2276j extends AppCompatImageView {

    /* JADX INFO: renamed from: w */
    private static final String f7768w = "j";

    /* JADX INFO: renamed from: x */
    private static final InterfaceC2254P f7769x = new InterfaceC2254P() { // from class: S0.g
        @Override // p217S0.InterfaceC2254P
        public final void onResult(Object obj) {
            C2276j.m8860d((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: d */
    private final InterfaceC2254P f7770d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2254P f7771e;

    /* JADX INFO: renamed from: f */
    private InterfaceC2254P f7772f;

    /* JADX INFO: renamed from: i */
    private int f7773i;

    /* JADX INFO: renamed from: n */
    private final C2250L f7774n;

    /* JADX INFO: renamed from: o */
    private String f7775o;

    /* JADX INFO: renamed from: p */
    private int f7776p;

    /* JADX INFO: renamed from: q */
    private boolean f7777q;

    /* JADX INFO: renamed from: r */
    private boolean f7778r;

    /* JADX INFO: renamed from: s */
    private boolean f7779s;

    /* JADX INFO: renamed from: t */
    private final Set f7780t;

    /* JADX INFO: renamed from: u */
    private final Set f7781u;

    /* JADX INFO: renamed from: v */
    private C2260W f7782v;

    /* JADX INFO: renamed from: S0.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends View.BaseSavedState {
        public static final Parcelable.Creator<a> CREATOR = new C9531a();

        /* JADX INFO: renamed from: a */
        String f7783a;

        /* JADX INFO: renamed from: b */
        int f7784b;

        /* JADX INFO: renamed from: c */
        float f7785c;

        /* JADX INFO: renamed from: d */
        boolean f7786d;

        /* JADX INFO: renamed from: e */
        String f7787e;

        /* JADX INFO: renamed from: f */
        int f7788f;

        /* JADX INFO: renamed from: i */
        int f7789i;

        /* JADX INFO: renamed from: S0.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9531a implements Parcelable.Creator {
            C9531a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        /* synthetic */ a(Parcel parcel, AbstractC2275i abstractC2275i) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f7783a);
            parcel.writeFloat(this.f7785c);
            parcel.writeInt(this.f7786d ? 1 : 0);
            parcel.writeString(this.f7787e);
            parcel.writeInt(this.f7788f);
            parcel.writeInt(this.f7789i);
        }

        a(Parcelable parcelable) {
            super(parcelable);
        }

        private a(Parcel parcel) {
            super(parcel);
            this.f7783a = parcel.readString();
            this.f7785c = parcel.readFloat();
            this.f7786d = parcel.readInt() == 1;
            this.f7787e = parcel.readString();
            this.f7788f = parcel.readInt();
            this.f7789i = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: S0.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: S0.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements InterfaceC2254P {

        /* JADX INFO: renamed from: a */
        private final WeakReference f7797a;

        public c(C2276j c2276j) {
            this.f7797a = new WeakReference(c2276j);
        }

        @Override // p217S0.InterfaceC2254P
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            C2276j c2276j = (C2276j) this.f7797a.get();
            if (c2276j == null) {
                return;
            }
            if (c2276j.f7773i != 0) {
                c2276j.setImageResource(c2276j.f7773i);
            }
            (c2276j.f7772f == null ? C2276j.f7769x : c2276j.f7772f).onResult(th);
        }
    }

    /* JADX INFO: renamed from: S0.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d implements InterfaceC2254P {

        /* JADX INFO: renamed from: a */
        private final WeakReference f7798a;

        public d(C2276j c2276j) {
            this.f7798a = new WeakReference(c2276j);
        }

        @Override // p217S0.InterfaceC2254P
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(C2277k c2277k) {
            C2276j c2276j = (C2276j) this.f7798a.get();
            if (c2276j == null) {
                return;
            }
            c2276j.setComposition(c2277k);
        }
    }

    public C2276j(Context context) {
        super(context);
        this.f7770d = new d(this);
        this.f7771e = new c(this);
        this.f7773i = 0;
        this.f7774n = new C2250L();
        this.f7777q = false;
        this.f7778r = false;
        this.f7779s = true;
        this.f7780t = new HashSet();
        this.f7781u = new HashSet();
        m8869r(null, AbstractC2262Y.f7714a);
    }

    /* JADX INFO: renamed from: B */
    private void m8857B() {
        boolean zM8877s = m8877s();
        setImageDrawable(null);
        setImageDrawable(this.f7774n);
        if (zM8877s) {
            this.f7774n.m8785o0();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m8858D(float f10, boolean z10) {
        if (z10) {
            this.f7780t.add(b.SET_PROGRESS);
        }
        this.f7774n.m8756P0(f10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2258U m8859b(C2276j c2276j, String str) {
        return c2276j.f7779s ? AbstractC2287u.m8939n(c2276j.getContext(), str) : AbstractC2287u.m8940o(c2276j.getContext(), str, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8860d(Throwable th) {
        if (!AbstractC6418p.m27381k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        AbstractC6407e.m27307d("Unable to load composition.", th);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C2258U m8861e(C2276j c2276j, int i10) {
        return c2276j.f7779s ? AbstractC2287u.m8951z(c2276j.getContext(), i10) : AbstractC2287u.m8912A(c2276j.getContext(), i10, null);
    }

    /* JADX INFO: renamed from: m */
    private void m8865m() {
        C2260W c2260w = this.f7782v;
        if (c2260w != null) {
            c2260w.m8830k(this.f7770d);
            this.f7782v.m8829j(this.f7771e);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m8866n() {
        this.f7774n.m8795v();
    }

    /* JADX INFO: renamed from: p */
    private C2260W m8867p(final String str) {
        if (isInEditMode()) {
            return new C2260W(new Callable() { // from class: S0.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C2276j.m8859b(this.f7764a, str);
                }
            }, true);
        }
        return this.f7779s ? AbstractC2287u.m8937l(getContext(), str) : AbstractC2287u.m8938m(getContext(), str, null);
    }

    /* JADX INFO: renamed from: q */
    private C2260W m8868q(final int i10) {
        if (isInEditMode()) {
            return new C2260W(new Callable() { // from class: S0.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C2276j.m8861e(this.f7766a, i10);
                }
            }, true);
        }
        return this.f7779s ? AbstractC2287u.m8949x(getContext(), i10) : AbstractC2287u.m8950y(getContext(), i10, null);
    }

    /* JADX INFO: renamed from: r */
    private void m8869r(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2263Z.f7715a, i10, 0);
        this.f7779s = typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7720f, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7732r);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7727m);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7737w);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC2263Z.f7732r, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC2263Z.f7727m);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(AbstractC2263Z.f7737w)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(AbstractC2263Z.f7726l, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7719e, false)) {
            this.f7778r = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7730p, false)) {
            this.f7774n.m8760R0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7735u)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(AbstractC2263Z.f7735u, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7734t)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(AbstractC2263Z.f7734t, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7736v)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(AbstractC2263Z.f7736v, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7722h)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7722h, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7721g)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7721g, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7724j)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(AbstractC2263Z.f7724j));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(AbstractC2263Z.f7729o));
        m8858D(typedArrayObtainStyledAttributes.getFloat(AbstractC2263Z.f7731q, 0.0f), typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7731q));
        m8876o(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7725k, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7716b, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7717c, true));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7723i)) {
            m8874k(new C2904e("**"), InterfaceC2257T.f7668N, new C6645c(new C2267b0(AbstractC6628a.m29022a(getContext(), typedArrayObtainStyledAttributes.getResourceId(AbstractC2263Z.f7723i, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7733s)) {
            int i11 = AbstractC2263Z.f7733s;
            EnumC2265a0 enumC2265a0 = EnumC2265a0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, enumC2265a0.ordinal());
            if (iOrdinal >= EnumC2265a0.values().length) {
                iOrdinal = enumC2265a0.ordinal();
            }
            setRenderMode(EnumC2265a0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7718d)) {
            int i12 = AbstractC2263Z.f7718d;
            EnumC2264a enumC2264a = EnumC2264a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, enumC2264a.ordinal());
            if (iOrdinal2 >= EnumC2265a0.values().length) {
                iOrdinal2 = enumC2264a.ordinal();
            }
            setAsyncUpdates(EnumC2264a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7728n, false));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC2263Z.f7738x)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(AbstractC2263Z.f7738x, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setCompositionTask(C2260W c2260w) {
        C2258U c2258uM8828e = c2260w.m8828e();
        C2250L c2250l = this.f7774n;
        if (c2258uM8828e != null && c2250l == getDrawable() && c2250l.m8746J() == c2258uM8828e.m8818b()) {
            return;
        }
        this.f7780t.add(b.SET_ANIMATION);
        m8866n();
        m8865m();
        this.f7782v = c2260w.m8827d(this.f7770d).m8826c(this.f7771e);
    }

    /* JADX INFO: renamed from: A */
    public void m8870A(String str, String str2) {
        setCompositionTask(AbstractC2287u.m8914C(getContext(), str, str2));
    }

    /* JADX INFO: renamed from: C */
    public void m8871C(int i10, int i11) {
        this.f7774n.m8745I0(i10, i11);
    }

    public EnumC2264a getAsyncUpdates() {
        return this.f7774n.m8736E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f7774n.m8738F();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f7774n.m8742H();
    }

    public boolean getClipToCompositionBounds() {
        return this.f7774n.m8744I();
    }

    public C2277k getComposition() {
        Drawable drawable = getDrawable();
        C2250L c2250l = this.f7774n;
        if (drawable == c2250l) {
            return c2250l.m8746J();
        }
        return null;
    }

    public long getDuration() {
        C2277k composition = getComposition();
        if (composition != null) {
            return (long) composition.m8893d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f7774n.m8750M();
    }

    public String getImageAssetsFolder() {
        return this.f7774n.m8753O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f7774n.m8757Q();
    }

    public float getMaxFrame() {
        return this.f7774n.m8761S();
    }

    public float getMinFrame() {
        return this.f7774n.m8763T();
    }

    public C2261X getPerformanceTracker() {
        return this.f7774n.m8765U();
    }

    public float getProgress() {
        return this.f7774n.m8767V();
    }

    public EnumC2265a0 getRenderMode() {
        return this.f7774n.m8769W();
    }

    public int getRepeatCount() {
        return this.f7774n.m8771X();
    }

    public int getRepeatMode() {
        return this.f7774n.m8772Y();
    }

    public float getSpeed() {
        return this.f7774n.m8774Z();
    }

    /* JADX INFO: renamed from: i */
    public void m8872i(Animator.AnimatorListener animatorListener) {
        this.f7774n.m8787q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C2250L) && ((C2250L) drawable).m8769W() == EnumC2265a0.SOFTWARE) {
            this.f7774n.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C2250L c2250l = this.f7774n;
        if (drawable2 == c2250l) {
            super.invalidateDrawable(c2250l);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m8873j(InterfaceC2256S interfaceC2256S) {
        C2277k composition = getComposition();
        if (composition != null) {
            interfaceC2256S.mo8816a(composition);
        }
        return this.f7781u.add(interfaceC2256S);
    }

    /* JADX INFO: renamed from: k */
    public void m8874k(C2904e c2904e, Object obj, C6645c c6645c) {
        this.f7774n.m8788r(c2904e, obj, c6645c);
    }

    /* JADX INFO: renamed from: l */
    public void m8875l() {
        this.f7778r = false;
        this.f7780t.add(b.PLAY_OPTION);
        this.f7774n.m8793u();
    }

    /* JADX INFO: renamed from: o */
    public void m8876o(boolean z10) {
        this.f7774n.m8730A(EnumC2251M.MergePathsApi19, z10);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f7778r) {
            return;
        }
        this.f7774n.m8783l0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f7775o = aVar.f7783a;
        Set set = this.f7780t;
        b bVar = b.SET_ANIMATION;
        if (!set.contains(bVar) && !TextUtils.isEmpty(this.f7775o)) {
            setAnimation(this.f7775o);
        }
        this.f7776p = aVar.f7784b;
        if (!this.f7780t.contains(bVar) && (i10 = this.f7776p) != 0) {
            setAnimation(i10);
        }
        if (!this.f7780t.contains(b.SET_PROGRESS)) {
            m8858D(aVar.f7785c, false);
        }
        if (!this.f7780t.contains(b.PLAY_OPTION) && aVar.f7786d) {
            m8879u();
        }
        if (!this.f7780t.contains(b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(aVar.f7787e);
        }
        if (!this.f7780t.contains(b.SET_REPEAT_MODE)) {
            setRepeatMode(aVar.f7788f);
        }
        if (this.f7780t.contains(b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(aVar.f7789i);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f7783a = this.f7775o;
        aVar.f7784b = this.f7776p;
        aVar.f7785c = this.f7774n.m8767V();
        aVar.f7786d = this.f7774n.m8778e0();
        aVar.f7787e = this.f7774n.m8753O();
        aVar.f7788f = this.f7774n.m8772Y();
        aVar.f7789i = this.f7774n.m8771X();
        return aVar;
    }

    /* JADX INFO: renamed from: s */
    public boolean m8877s() {
        return this.f7774n.m8777d0();
    }

    public void setAnimation(int i10) {
        this.f7776p = i10;
        this.f7775o = null;
        setCompositionTask(m8868q(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m8884z(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f7779s ? AbstractC2287u.m8913B(getContext(), str) : AbstractC2287u.m8914C(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f7774n.m8789r0(z10);
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f7774n.m8791s0(z10);
    }

    public void setAsyncUpdates(EnumC2264a enumC2264a) {
        this.f7774n.m8792t0(enumC2264a);
    }

    public void setCacheComposition(boolean z10) {
        this.f7779s = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f7774n.m8794u0(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f7774n.m8796v0(z10);
    }

    public void setComposition(C2277k c2277k) {
        if (AbstractC2271e.f7753a) {
            Log.v(f7768w, "Set Composition \n" + c2277k);
        }
        this.f7774n.setCallback(this);
        this.f7777q = true;
        boolean zM8797w0 = this.f7774n.m8797w0(c2277k);
        if (this.f7778r) {
            this.f7774n.m8783l0();
        }
        this.f7777q = false;
        if (getDrawable() != this.f7774n || zM8797w0) {
            if (!zM8797w0) {
                m8857B();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f7781u.iterator();
            while (it.hasNext()) {
                ((InterfaceC2256S) it.next()).mo8816a(c2277k);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f7774n.m8798x0(str);
    }

    public void setFailureListener(InterfaceC2254P interfaceC2254P) {
        this.f7772f = interfaceC2254P;
    }

    public void setFallbackResource(int i10) {
        this.f7773i = i10;
    }

    public void setFontAssetDelegate(AbstractC2266b abstractC2266b) {
        this.f7774n.m8799y0(abstractC2266b);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f7774n.m8800z0(map);
    }

    public void setFrame(int i10) {
        this.f7774n.m8731A0(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f7774n.m8733B0(z10);
    }

    public void setImageAssetDelegate(InterfaceC2268c interfaceC2268c) {
        this.f7774n.m8734C0(interfaceC2268c);
    }

    public void setImageAssetsFolder(String str) {
        this.f7774n.m8735D0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f7776p = 0;
        this.f7775o = null;
        m8865m();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f7776p = 0;
        this.f7775o = null;
        m8865m();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f7776p = 0;
        this.f7775o = null;
        m8865m();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f7774n.m8737E0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f7774n.m8739F0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f7774n.m8743H0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f7774n.m8747J0(str);
    }

    public void setMinFrame(int i10) {
        this.f7774n.m8748K0(i10);
    }

    public void setMinProgress(float f10) {
        this.f7774n.m8751M0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f7774n.m8752N0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f7774n.m8754O0(z10);
    }

    public void setProgress(float f10) {
        m8858D(f10, true);
    }

    public void setRenderMode(EnumC2265a0 enumC2265a0) {
        this.f7774n.m8758Q0(enumC2265a0);
    }

    public void setRepeatCount(int i10) {
        this.f7780t.add(b.SET_REPEAT_COUNT);
        this.f7774n.m8760R0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f7780t.add(b.SET_REPEAT_MODE);
        this.f7774n.m8762S0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f7774n.m8764T0(z10);
    }

    public void setSpeed(float f10) {
        this.f7774n.m8766U0(f10);
    }

    public void setTextDelegate(C2269c0 c2269c0) {
        this.f7774n.m8768V0(c2269c0);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f7774n.m8770W0(z10);
    }

    /* JADX INFO: renamed from: t */
    public void m8878t() {
        this.f7778r = false;
        this.f7774n.m8782k0();
    }

    /* JADX INFO: renamed from: u */
    public void m8879u() {
        this.f7780t.add(b.PLAY_OPTION);
        this.f7774n.m8783l0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C2250L c2250l;
        if (!this.f7777q && drawable == (c2250l = this.f7774n) && c2250l.m8777d0()) {
            m8878t();
        } else if (!this.f7777q && (drawable instanceof C2250L)) {
            C2250L c2250l2 = (C2250L) drawable;
            if (c2250l2.m8777d0()) {
                c2250l2.m8782k0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: v */
    public void m8880v() {
        this.f7780t.add(b.PLAY_OPTION);
        this.f7774n.m8785o0();
    }

    /* JADX INFO: renamed from: w */
    public void m8881w() {
        this.f7774n.m8786p0();
    }

    /* JADX INFO: renamed from: x */
    public void m8882x(InputStream inputStream, String str) {
        setCompositionTask(AbstractC2287u.m8942q(inputStream, str));
    }

    /* JADX INFO: renamed from: y */
    public void m8883y(ZipInputStream zipInputStream, String str) {
        setCompositionTask(AbstractC2287u.m8916E(zipInputStream, str));
    }

    /* JADX INFO: renamed from: z */
    public void m8884z(String str, String str2) {
        m8882x(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.f7774n.m8741G0(str);
    }

    public void setMinFrame(String str) {
        this.f7774n.m8749L0(str);
    }

    public void setAnimation(String str) {
        this.f7775o = str;
        this.f7776p = 0;
        setCompositionTask(m8867p(str));
    }
}
