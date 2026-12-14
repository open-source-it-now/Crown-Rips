package com.facebook.react.devsupport;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4685m;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.debug.ChoreographerFrameCallbackC4722f;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4597e0 extends FrameLayout {

    /* JADX INFO: renamed from: d */
    public static final a f18555d = new a(null);

    /* JADX INFO: renamed from: a */
    private final TextView f18556a;

    /* JADX INFO: renamed from: b */
    private final ChoreographerFrameCallbackC4722f f18557b;

    /* JADX INFO: renamed from: c */
    private final b f18558c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.e0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.e0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private boolean f18559a;

        /* JADX INFO: renamed from: b */
        private int f18560b;

        /* JADX INFO: renamed from: c */
        private int f18561c;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m20356a() {
            this.f18559a = false;
            C4597e0.this.post(this);
        }

        /* JADX INFO: renamed from: b */
        public final void m20357b() {
            this.f18559a = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f18559a) {
                return;
            }
            this.f18560b += C4597e0.this.f18557b.m20652d() - C4597e0.this.f18557b.m20655g();
            this.f18561c += C4597e0.this.f18557b.m20651c();
            C4597e0 c4597e0 = C4597e0.this;
            c4597e0.m20355c(c4597e0.f18557b.m20653e(), C4597e0.this.f18557b.m20654f(), this.f18560b, this.f18561c, C4597e0.this.f18557b.m20656j());
            C4597e0.this.f18557b.m20657k();
            C4597e0.this.postDelayed(this, 500L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4597e0(ReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        View.inflate(reactContext, AbstractC4685m.f18818c, this);
        View viewFindViewById = findViewById(AbstractC4683k.f18805q);
        Intrinsics.m34620e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f18556a = (TextView) viewFindViewById;
        ChoreographerFrameCallbackC4722f choreographerFrameCallbackC4722f = new ChoreographerFrameCallbackC4722f(reactContext);
        this.f18557b = choreographerFrameCallbackC4722f;
        this.f18558c = new b();
        m20355c(0.0d, 0.0d, 0, 0, choreographerFrameCallbackC4722f.m20656j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m20355c(double d10, double d11, int i10, int i11, boolean z10) {
        C8014J c8014j = C8014J.f30729a;
        Locale locale = Locale.US;
        String str = String.format(locale, "UI: %.1f fps\n%d dropped so far\n%d stutters (4+) so far", Arrays.copyOf(new Object[]{Double.valueOf(d10), Integer.valueOf(i10), Integer.valueOf(i11)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (!z10) {
            String str2 = String.format(locale, "\nJS: %.1f fps", Arrays.copyOf(new Object[]{Double.valueOf(d11)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str + str2;
        }
        this.f18556a.setText(str);
        AbstractC1026a.m3951b("ReactNative", str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18557b.m20657k();
        ChoreographerFrameCallbackC4722f.m20648m(this.f18557b, 0.0d, 1, null);
        this.f18558c.m20356a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18557b.m20659o();
        this.f18558c.m20357b();
    }
}
