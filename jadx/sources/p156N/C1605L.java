package p156N;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: N.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1605L {

    /* JADX INFO: renamed from: a */
    private final c f5346a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends c {

        /* JADX INFO: renamed from: a */
        private final View f5347a;

        a(View view) {
            this.f5347a = view;
        }

        @Override // p156N.C1605L.c
        /* JADX INFO: renamed from: a */
        void mo6035a() {
            View view = this.f5347a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f5347a.getWindowToken(), 0);
            }
        }

        @Override // p156N.C1605L.c
        /* JADX INFO: renamed from: b */
        void mo6036b() {
            final View viewFindViewById = this.f5347a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f5347a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: N.K
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N.L$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo6035a();

        /* JADX INFO: renamed from: b */
        abstract void mo6036b();
    }

    public C1605L(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5346a = new b(view);
        } else {
            this.f5346a = new a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6032a() {
        this.f5346a.mo6035a();
    }

    /* JADX INFO: renamed from: b */
    public void m6033b() {
        this.f5346a.mo6036b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N.L$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends a {

        /* JADX INFO: renamed from: b */
        private View f5348b;

        /* JADX INFO: renamed from: c */
        private WindowInsetsController f5349c;

        b(View view) {
            super(view);
            this.f5348b = view;
        }

        @Override // p156N.C1605L.a, p156N.C1605L.c
        /* JADX INFO: renamed from: a */
        void mo6035a() {
            View view;
            WindowInsetsController windowInsetsController = this.f5349c;
            if (windowInsetsController == null) {
                View view2 = this.f5348b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo6035a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: N.S
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f5348b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f5348b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // p156N.C1605L.a, p156N.C1605L.c
        /* JADX INFO: renamed from: b */
        void mo6036b() {
            View view = this.f5348b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f5349c;
            if (windowInsetsController == null) {
                View view2 = this.f5348b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo6036b();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f5349c = windowInsetsController;
        }
    }

    C1605L(WindowInsetsController windowInsetsController) {
        this.f5346a = new b(windowInsetsController);
    }
}
