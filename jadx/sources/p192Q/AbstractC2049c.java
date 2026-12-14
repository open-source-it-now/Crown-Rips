package p192Q;

import android.content.ClipData;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import p144M.AbstractC1451b;
import p144M.AbstractC1455f;
import p156N.AbstractC1618W;
import p156N.C1628d;

/* JADX INFO: renamed from: Q.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2049c {

    /* JADX INFO: renamed from: Q.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends InputConnectionWrapper {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f7078a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InputConnection inputConnection, boolean z10, b bVar) {
            super(inputConnection, z10);
            this.f7078a = bVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
            if (this.f7078a.mo7874a(C2050d.m7879f(inputContentInfo), i10, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: Q.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo7874a(C2050d c2050d, int i10, Bundle bundle);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m7875a(View view, C2050d c2050d, int i10, Bundle bundle) {
        if ((i10 & 1) != 0) {
            try {
                c2050d.m7883d();
                Parcelable parcelable = (Parcelable) c2050d.m7884e();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
                return false;
            }
        }
        return AbstractC1618W.m6085Y(view, new C1628d.a(new ClipData(c2050d.m7881b(), new ClipData.Item(c2050d.m7880a())), 2).m6256d(c2050d.m7882c()).m6254b(bundle).m6253a()) == null;
    }

    /* JADX INFO: renamed from: b */
    private static b m7876b(final View view) {
        AbstractC1455f.m5377g(view);
        return new b() { // from class: Q.b
            @Override // p192Q.AbstractC2049c.b
            /* JADX INFO: renamed from: a */
            public final boolean mo7874a(C2050d c2050d, int i10, Bundle bundle) {
                return AbstractC2049c.m7875a(view, c2050d, i10, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InputConnection m7877c(View view, InputConnection inputConnection, EditorInfo editorInfo) {
        return m7878d(inputConnection, editorInfo, m7876b(view));
    }

    /* JADX INFO: renamed from: d */
    public static InputConnection m7878d(InputConnection inputConnection, EditorInfo editorInfo, b bVar) {
        AbstractC1451b.m5368d(inputConnection, "inputConnection must be non-null");
        AbstractC1451b.m5368d(editorInfo, "editorInfo must be non-null");
        AbstractC1451b.m5368d(bVar, "onCommitContentListener must be non-null");
        return new a(inputConnection, false, bVar);
    }
}
