package p366e3;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6106B {

    /* JADX INFO: renamed from: a */
    private Fragment f23113a;

    /* JADX INFO: renamed from: b */
    private android.app.Fragment f23114b;

    public C6106B(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f23113a = fragment;
    }

    /* JADX INFO: renamed from: a */
    public final Activity m25919a() {
        Fragment fragment = this.f23113a;
        if (fragment != null) {
            if (fragment != null) {
                return fragment.getActivity();
            }
            return null;
        }
        android.app.Fragment fragment2 = this.f23114b;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final android.app.Fragment m25920b() {
        return this.f23114b;
    }

    /* JADX INFO: renamed from: c */
    public final Fragment m25921c() {
        return this.f23113a;
    }

    /* JADX INFO: renamed from: d */
    public final void m25922d(Intent intent, int i10) {
        Fragment fragment = this.f23113a;
        if (fragment != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intent, i10);
            }
        } else {
            android.app.Fragment fragment2 = this.f23114b;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intent, i10);
            }
        }
    }

    public C6106B(android.app.Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f23114b = fragment;
    }
}
