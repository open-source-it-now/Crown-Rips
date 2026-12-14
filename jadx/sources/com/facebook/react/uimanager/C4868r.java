package com.facebook.react.uimanager;

import android.view.KeyEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;
import p381f4.C6464l;
import p381f4.C6468p;

/* JADX INFO: renamed from: com.facebook.react.uimanager.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4868r {

    /* JADX INFO: renamed from: a */
    private int f19340a = -1;

    /* JADX INFO: renamed from: a */
    public final void m21210a() {
        this.f19340a = -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m21211b(KeyEvent keyEvent, EventDispatcher eventDispatcher, int i10) {
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        if (this.f19340a == -1) {
            return;
        }
        int action = keyEvent.getAction();
        if (action == 0) {
            eventDispatcher.mo21136b(new C6464l(i10, this.f19340a, keyEvent));
        } else {
            if (action != 1) {
                return;
            }
            eventDispatcher.mo21136b(new C6468p(i10, this.f19340a, keyEvent));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21212c(int i10) {
        this.f19340a = i10;
    }
}
