package p493o4;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.C4960f;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;
import com.facebook.react.views.view.C5009h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8456j extends ClickableSpan implements InterfaceC8458l {

    /* JADX INFO: renamed from: a */
    private final int f32143a;

    public C8456j(int i10) {
        this.f32143a = i10;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        PreparedLayout preparedLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        if (view instanceof PreparedLayoutTextView) {
            preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
        } else {
            preparedLayout = view instanceof C4960f ? ((C4960f) view).getPreparedLayout() : null;
        }
        if (preparedLayout == null) {
            return;
        }
        int i10 = preparedLayout.getReactTags()[this.f32143a];
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b != null) {
            eventDispatcherM21109b.mo21136b(new C5009h(C4837b0.m21112e(reactContext), i10));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
    }
}
