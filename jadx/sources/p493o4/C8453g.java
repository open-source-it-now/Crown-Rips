package p493o4;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.C5009h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8453g extends ClickableSpan implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final int f32139a;

    /* JADX INFO: renamed from: b */
    private boolean f32140b;

    /* JADX INFO: renamed from: c */
    private int f32141c;

    public C8453g(int i10) {
        this.f32139a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m36613a(int i10) {
        this.f32141c = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m36614b(boolean z10) {
        this.f32140b = z10;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b != null) {
            eventDispatcherM21109b.mo21136b(new C5009h(C4837b0.m21112e(reactContext), this.f32139a));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        if (this.f32140b) {
            ds.bgColor = this.f32141c;
        }
    }
}
