package p381f4;

import android.view.MotionEvent;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p144M.C1454e;
import p353d3.AbstractC6007a;
import p462l8.C8206k;

/* JADX INFO: renamed from: f4.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6475w extends AbstractC6457e {

    /* JADX INFO: renamed from: n */
    public static final a f24981n = new a(null);

    /* JADX INFO: renamed from: o */
    private static final String f24982o = C6475w.class.getSimpleName();

    /* JADX INFO: renamed from: p */
    private static final C1454e f24983p = new C1454e(3);

    /* JADX INFO: renamed from: i */
    private MotionEvent f24984i;

    /* JADX INFO: renamed from: j */
    private EnumC6477y f24985j;

    /* JADX INFO: renamed from: k */
    private short f24986k;

    /* JADX INFO: renamed from: l */
    private float f24987l;

    /* JADX INFO: renamed from: m */
    private float f24988m;

    /* JADX INFO: renamed from: f4.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6475w m27562a(int i10, int i11, EnumC6477y enumC6477y, MotionEvent motionEvent, long j10, float f10, float f11, C6476x touchEventCoalescingKeyHelper) {
            Intrinsics.checkNotNullParameter(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            C6475w c6475w = (C6475w) C6475w.f24983p.mo4847b();
            if (c6475w == null) {
                c6475w = new C6475w(null);
            }
            C6475w c6475w2 = c6475w;
            Object objM25537c = AbstractC6007a.m25537c(motionEvent);
            Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
            c6475w2.m27554B(i10, i11, enumC6477y, (MotionEvent) objM25537c, j10, f10, f11, touchEventCoalescingKeyHelper);
            return c6475w2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f4.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24989a;

        static {
            int[] iArr = new int[EnumC6477y.values().length];
            try {
                iArr[EnumC6477y.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6477y.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6477y.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6477y.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24989a = iArr;
        }
    }

    public /* synthetic */ C6475w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m27554B(int i10, int i11, EnumC6477y enumC6477y, MotionEvent motionEvent, long j10, float f10, float f11, C6476x c6476x) {
        super.m27475p(i10, i11, motionEvent.getEventTime());
        short sM27564b = 0;
        SoftAssertions.assertCondition(j10 != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE;
        if (action == 0) {
            c6476x.m27563a(j10);
        } else if (action == 1) {
            c6476x.m27567e(j10);
        } else if (action == 2) {
            sM27564b = c6476x.m27564b(j10);
        } else if (action == 3) {
            c6476x.m27567e(j10);
        } else if (action == 5 || action == 6) {
            c6476x.m27566d(j10);
        }
        this.f24984i = MotionEvent.obtain(motionEvent);
        this.f24985j = enumC6477y;
        this.f24986k = sM27564b;
        this.f24987l = f10;
        this.f24988m = f11;
    }

    /* JADX INFO: renamed from: C */
    private final boolean m27555C() {
        if (this.f24984i != null) {
            return true;
        }
        String TAG = f24982o;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        return false;
    }

    /* JADX INFO: renamed from: A */
    public final float m27558A() {
        return this.f24988m;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        EnumC6477y enumC6477y = (EnumC6477y) AbstractC6007a.m25537c(this.f24985j);
        int i10 = enumC6477y == null ? -1 : b.f24989a[enumC6477y.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.f24985j);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: c */
    public void mo27465c(RCTModernEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        if (m27555C()) {
            C6478z.m27573c(rctEventEmitter, this);
        }
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return this.f24986k;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: h */
    public int mo27469h() {
        EnumC6477y enumC6477y = this.f24985j;
        if (enumC6477y == null) {
            return 2;
        }
        int i10 = b.f24989a[enumC6477y.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 4;
        }
        throw new C8206k();
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        EnumC6477y.a aVar = EnumC6477y.f24991b;
        Object objM25537c = AbstractC6007a.m25537c(this.f24985j);
        Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
        return aVar.m27570a((EnumC6477y) objM25537c);
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: u */
    public void mo21610u() {
        MotionEvent motionEvent = this.f24984i;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f24984i = null;
        try {
            f24983p.mo4846a(this);
        } catch (IllegalStateException e10) {
            String TAG = f24982o;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ReactSoftExceptionLogger.logSoftException(TAG, e10);
        }
    }

    /* JADX INFO: renamed from: x */
    public final MotionEvent m27559x() {
        Object objM25537c = AbstractC6007a.m25537c(this.f24984i);
        Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
        return (MotionEvent) objM25537c;
    }

    /* JADX INFO: renamed from: y */
    public final EnumC6477y m27560y() {
        Object objM25537c = AbstractC6007a.m25537c(this.f24985j);
        Intrinsics.checkNotNullExpressionValue(objM25537c, "assertNotNull(...)");
        return (EnumC6477y) objM25537c;
    }

    /* JADX INFO: renamed from: z */
    public final float m27561z() {
        return this.f24987l;
    }

    private C6475w() {
    }
}
