package p518q2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p051E2.InterfaceC0510a;
import p075G2.C0783d;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p456l2.InterfaceC8158b;
import p456l2.InterfaceC8159c;

/* JADX INFO: renamed from: q2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8715b implements InterfaceC8159c {

    /* JADX INFO: renamed from: f */
    public static final a f32689f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final Class f32690g = C8715b.class;

    /* JADX INFO: renamed from: a */
    private final InterfaceC8158b f32691a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0510a f32692b;

    /* JADX INFO: renamed from: c */
    private final boolean f32693c;

    /* JADX INFO: renamed from: d */
    private C0783d f32694d;

    /* JADX INFO: renamed from: e */
    private final C0783d.b f32695e;

    /* JADX INFO: renamed from: q2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: q2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements C0783d.b {
        b() {
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: a */
        public void mo2385a(int i10, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: b */
        public AbstractC1460a mo2386b(int i10) {
            return C8715b.this.f32691a.mo35162d(i10);
        }
    }

    public C8715b(InterfaceC8158b bitmapFrameCache, InterfaceC0510a animatedDrawableBackend, boolean z10) {
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animatedDrawableBackend, "animatedDrawableBackend");
        this.f32691a = bitmapFrameCache;
        this.f32692b = animatedDrawableBackend;
        this.f32693c = z10;
        b bVar = new b();
        this.f32695e = bVar;
        this.f32694d = new C0783d(this.f32692b, z10, bVar);
    }

    @Override // p456l2.InterfaceC8159c
    /* JADX INFO: renamed from: a */
    public boolean mo35165a(int i10, Bitmap targetBitmap) {
        Intrinsics.checkNotNullParameter(targetBitmap, "targetBitmap");
        try {
            this.f32694d.m3129h(i10, targetBitmap);
            return true;
        } catch (IllegalStateException e10) {
            AbstractC1026a.m3958i(f32690g, e10, "Rendering of frame unsuccessful. Frame number: %d", Integer.valueOf(i10));
            return false;
        }
    }

    @Override // p456l2.InterfaceC8159c
    /* JADX INFO: renamed from: c */
    public int mo35166c() {
        return this.f32692b.getHeight();
    }

    @Override // p456l2.InterfaceC8159c
    /* JADX INFO: renamed from: d */
    public void mo35167d(Rect rect) {
        InterfaceC0510a interfaceC0510aMo2040g = this.f32692b.mo2040g(rect);
        Intrinsics.checkNotNullExpressionValue(interfaceC0510aMo2040g, "forNewBounds(...)");
        if (interfaceC0510aMo2040g != this.f32692b) {
            this.f32692b = interfaceC0510aMo2040g;
            this.f32694d = new C0783d(interfaceC0510aMo2040g, this.f32693c, this.f32695e);
        }
    }

    @Override // p456l2.InterfaceC8159c
    /* JADX INFO: renamed from: e */
    public int mo35168e() {
        return this.f32692b.getWidth();
    }
}
