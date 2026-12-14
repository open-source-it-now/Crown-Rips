package com.facebook.react.devsupport;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4595d0 {

    /* JADX INFO: renamed from: b */
    private static final a f18550b = new a(null);

    /* JADX INFO: renamed from: a */
    private boolean f18551a;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m20351c(C4595d0 c4595d0) {
        c4595d0.f18551a = false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20352b(int i10, View view) {
        if (i10 == 46 && !(view instanceof EditText)) {
            if (this.f18551a) {
                this.f18551a = false;
                return true;
            }
            this.f18551a = true;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.c0
                @Override // java.lang.Runnable
                public final void run() {
                    C4595d0.m20351c(this.f18547a);
                }
            }, 200L);
        }
        return false;
    }
}
