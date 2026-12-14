package p040D3;

import android.support.v4.media.session.AbstractC3267b;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p052E3.InterfaceC0516a;
import p052E3.InterfaceC0517b;

/* JADX INFO: renamed from: D3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0438a implements UIManagerListener {

    /* JADX INFO: renamed from: a */
    private final List f1521a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final List f1522b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final synchronized void m1699a(InterfaceC0516a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f1522b.add(block);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m1700b(InterfaceC0516a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f1521a.add(block);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        didMountItems(uiManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        if (uiManager instanceof InterfaceC0517b) {
            synchronized (this) {
                if (this.f1522b.isEmpty()) {
                    return;
                }
                List listT0 = CollectionsKt.m34262T0(this.f1522b);
                this.f1522b.clear();
                Iterator it = listT0.iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(it.next());
                    throw null;
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        willMountItems(uiManager);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        if (uiManager instanceof InterfaceC0517b) {
            synchronized (this) {
                if (this.f1521a.isEmpty()) {
                    return;
                }
                List listT0 = CollectionsKt.m34262T0(this.f1521a);
                this.f1521a.clear();
                Iterator it = listT0.iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(it.next());
                    throw null;
                }
            }
        }
    }
}
