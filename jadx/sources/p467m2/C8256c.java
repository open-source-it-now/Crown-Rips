package p467m2;

import android.graphics.Bitmap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;
import p456l2.InterfaceC8158b;

/* JADX INFO: renamed from: m2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8256c implements InterfaceC8158b {

    /* JADX INFO: renamed from: c */
    public static final a f31269c = new a(null);

    /* JADX INFO: renamed from: a */
    private int f31270a = -1;

    /* JADX INFO: renamed from: b */
    private AbstractC1460a f31271b;

    /* JADX INFO: renamed from: m2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f */
    private final synchronized void m35362f() {
        AbstractC1460a.m5390v(this.f31271b);
        this.f31271b = null;
        this.f31270a = -1;
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: a */
    public synchronized AbstractC1460a mo35159a(int i10, int i11, int i12) {
        AbstractC1460a abstractC1460aM5388o;
        try {
            abstractC1460aM5388o = AbstractC1460a.m5388o(this.f31271b);
            m35362f();
        } catch (Throwable th) {
            m35362f();
            throw th;
        }
        return abstractC1460aM5388o;
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: b */
    public synchronized void mo35160b(int i10, AbstractC1460a bitmapReference, int i11) {
        try {
            Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
            if (this.f31271b != null) {
                Object objM5392B = bitmapReference.m5392B();
                AbstractC1460a abstractC1460a = this.f31271b;
                if (Intrinsics.m34617b(objM5392B, abstractC1460a != null ? (Bitmap) abstractC1460a.m5392B() : null)) {
                    return;
                }
            }
            AbstractC1460a.m5390v(this.f31271b);
            this.f31271b = AbstractC1460a.m5388o(bitmapReference);
            this.f31270a = i10;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: c */
    public void mo35161c(int i10, AbstractC1460a bitmapReference, int i11) {
        Intrinsics.checkNotNullParameter(bitmapReference, "bitmapReference");
    }

    @Override // p456l2.InterfaceC8158b
    public synchronized void clear() {
        m35362f();
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: d */
    public synchronized AbstractC1460a mo35162d(int i10) {
        return this.f31270a == i10 ? AbstractC1460a.m5388o(this.f31271b) : null;
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: e */
    public synchronized AbstractC1460a mo35163e(int i10) {
        return AbstractC1460a.m5388o(this.f31271b);
    }

    @Override // p456l2.InterfaceC8158b
    /* JADX INFO: renamed from: p */
    public synchronized boolean mo35164p(int i10) {
        return i10 == this.f31270a && AbstractC1460a.m5391x0(this.f31271b);
    }
}
