package p544s3;

import android.view.View;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: s3.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8951t extends AbstractC8933b {

    /* JADX INFO: renamed from: f */
    private final C8949r f33562f;

    /* JADX INFO: renamed from: g */
    private int f33563g;

    /* JADX INFO: renamed from: h */
    private final Map f33564h;

    /* JADX INFO: renamed from: i */
    private final JavaOnlyMap f33565i;

    /* JADX INFO: renamed from: j */
    private UIManager f33566j;

    public C8951t(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33562f = nativeAnimatedNodesManager;
        this.f33563g = -1;
        this.f33565i = new JavaOnlyMap();
        ReadableMap map = config.getMap("props");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        this.f33564h = new LinkedHashMap();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.f33564h.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "PropsAnimatedNode[" + this.f33484d + "] connectedViewTag: " + this.f33563g + " propNodeMapping: " + this.f33564h + " propMap: " + this.f33565i;
    }

    /* JADX INFO: renamed from: i */
    public final void m38273i(int i10, UIManager uIManager) {
        if (this.f33563g == -1) {
            this.f33563g = i10;
            this.f33566j = uIManager;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node " + this.f33484d + " is already attached to a view: " + this.f33563g);
    }

    /* JADX INFO: renamed from: j */
    public final void m38274j(int i10) {
        int i11 = this.f33563g;
        if (i11 == i10 || i11 == -1) {
            this.f33563g = -1;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Attempting to disconnect view that has not been connected with the given animated node: " + i10 + " but is connected to view " + this.f33563g);
    }

    /* JADX INFO: renamed from: k */
    public final View m38275k() {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            UIManager uIManager = this.f33566j;
            objM35233b = C8208m.m35233b(uIManager != null ? uIManager.resolveView(this.f33563g) : null);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (View) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    /* JADX INFO: renamed from: m */
    public final void m38277m() {
        if (this.f33563g == -1) {
            return;
        }
        for (Map.Entry entry : this.f33564h.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC8933b abstractC8933bM38258l = this.f33562f.m38258l(((Number) entry.getValue()).intValue());
            if (abstractC8933bM38258l == null) {
                throw new IllegalArgumentException("Mapped property node does not exist");
            }
            if (abstractC8933bM38258l instanceof C8953v) {
                ((C8953v) abstractC8933bM38258l).m38286i(this.f33565i);
            } else if (abstractC8933bM38258l instanceof C8957z) {
                C8957z c8957z = (C8957z) abstractC8933bM38258l;
                Object objMo38227k = c8957z.mo38227k();
                if (objMo38227k instanceof Integer) {
                    this.f33565i.putInt(str, ((Number) objMo38227k).intValue());
                } else if (objMo38227k instanceof String) {
                    this.f33565i.putString(str, (String) objMo38227k);
                } else {
                    this.f33565i.putDouble(str, c8957z.m38296l());
                }
            } else if (abstractC8933bM38258l instanceof C8937f) {
                this.f33565i.putInt(str, ((C8937f) abstractC8933bM38258l).m38222i());
            } else {
                if (!(abstractC8933bM38258l instanceof C8950s)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + abstractC8933bM38258l.getClass());
                }
                ((C8950s) abstractC8933bM38258l).m38272i(str, this.f33565i);
            }
        }
        UIManager uIManager = this.f33566j;
        if (uIManager != null) {
            uIManager.synchronouslyUpdateViewOnUIThread(this.f33563g, this.f33565i);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m38276l() {
    }
}
