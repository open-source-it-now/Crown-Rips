package p544s3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.view.C5003b;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8937f extends AbstractC8933b implements InterfaceC8935d {

    /* JADX INFO: renamed from: n */
    public static final a f33489n = new a(null);

    /* JADX INFO: renamed from: f */
    private final C8949r f33490f;

    /* JADX INFO: renamed from: g */
    private final ReactApplicationContext f33491g;

    /* JADX INFO: renamed from: h */
    private int f33492h;

    /* JADX INFO: renamed from: i */
    private int f33493i;

    /* JADX INFO: renamed from: j */
    private int f33494j;

    /* JADX INFO: renamed from: k */
    private int f33495k;

    /* JADX INFO: renamed from: l */
    private ReadableMap f33496l;

    /* JADX INFO: renamed from: m */
    private boolean f33497m;

    /* JADX INFO: renamed from: s3.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Context m38224b(AbstractC8933b abstractC8933b) {
            List list = abstractC8933b.f33481a;
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    AbstractC8933b abstractC8933b2 = (AbstractC8933b) it.next();
                    if (!(abstractC8933b2 instanceof C8951t)) {
                        return C8937f.f33489n.m38224b(abstractC8933b2);
                    }
                    View viewM38275k = ((C8951t) abstractC8933b2).m38275k();
                    if (viewM38275k != null) {
                        return viewM38275k.getContext();
                    }
                    return null;
                }
            }
            return null;
        }

        private a() {
        }
    }

    public C8937f(ReadableMap config, C8949r nativeAnimatedNodesManager, ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        this.f33490f = nativeAnimatedNodesManager;
        this.f33491g = reactApplicationContext;
        mo38217a(config);
    }

    /* JADX INFO: renamed from: j */
    private final Context m38220j() {
        Activity currentActivity = this.f33491g.getCurrentActivity();
        return currentActivity != null ? currentActivity : f33489n.m38224b(this);
    }

    /* JADX INFO: renamed from: k */
    private final void m38221k() {
        Context contextM38220j;
        Integer color;
        if (this.f33496l == null || this.f33497m || (contextM38220j = m38220j()) == null || (color = ColorPropConverter.getColor(this.f33496l, contextM38220j)) == null) {
            return;
        }
        int iIntValue = color.intValue();
        C8957z c8957z = (C8957z) this.f33490f.m38258l(this.f33492h);
        C8957z c8957z2 = (C8957z) this.f33490f.m38258l(this.f33493i);
        C8957z c8957z3 = (C8957z) this.f33490f.m38258l(this.f33494j);
        C8957z c8957z4 = (C8957z) this.f33490f.m38258l(this.f33495k);
        if (c8957z != null) {
            c8957z.f33603f = Color.red(iIntValue);
        }
        if (c8957z2 != null) {
            c8957z2.f33603f = Color.green(iIntValue);
        }
        if (c8957z3 != null) {
            c8957z3.f33603f = Color.blue(iIntValue);
        }
        if (c8957z4 != null) {
            c8957z4.f33603f = ((double) Color.alpha(iIntValue)) / 255.0d;
        }
        this.f33497m = true;
    }

    @Override // p544s3.InterfaceC8935d
    /* JADX INFO: renamed from: a */
    public void mo38217a(ReadableMap readableMap) {
        if (readableMap == null) {
            this.f33492h = 0;
            this.f33493i = 0;
            this.f33494j = 0;
            this.f33495k = 0;
            this.f33496l = null;
            this.f33497m = false;
            return;
        }
        this.f33492h = readableMap.getInt("r");
        this.f33493i = readableMap.getInt("g");
        this.f33494j = readableMap.getInt("b");
        this.f33495k = readableMap.getInt("a");
        this.f33496l = readableMap.getMap("nativeColor");
        this.f33497m = false;
        m38221k();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "ColorAnimatedNode[" + this.f33484d + "]: r: " + this.f33492h + "  g: " + this.f33493i + " b: " + this.f33494j + " a: " + this.f33495k;
    }

    /* JADX INFO: renamed from: i */
    public final int m38222i() {
        m38221k();
        C8957z c8957z = (C8957z) this.f33490f.m38258l(this.f33492h);
        C8957z c8957z2 = (C8957z) this.f33490f.m38258l(this.f33493i);
        C8957z c8957z3 = (C8957z) this.f33490f.m38258l(this.f33494j);
        C8957z c8957z4 = (C8957z) this.f33490f.m38258l(this.f33495k);
        return C5003b.m21922b(c8957z != null ? c8957z.f33603f : 0.0d, c8957z2 != null ? c8957z2.f33603f : 0.0d, c8957z3 != null ? c8957z3.f33603f : 0.0d, c8957z4 != null ? c8957z4.f33603f : 0.0d);
    }
}
