package p363e0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.C3650e;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: e0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6095f {

    /* JADX INFO: renamed from: a */
    private final b f23053a;

    /* JADX INFO: renamed from: e0.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends b {

        /* JADX INFO: renamed from: a */
        private final TextView f23054a;

        /* JADX INFO: renamed from: b */
        private final C6093d f23055b;

        /* JADX INFO: renamed from: c */
        private boolean f23056c = true;

        a(TextView textView) {
            this.f23054a = textView;
            this.f23055b = new C6093d(textView);
        }

        /* JADX INFO: renamed from: f */
        private InputFilter[] m25841f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f23055b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f23055b;
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: g */
        private SparseArray m25842g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof C6093d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        /* JADX INFO: renamed from: h */
        private InputFilter[] m25843h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayM25842g = m25842g(inputFilterArr);
            if (sparseArrayM25842g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM25842g.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayM25842g.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: j */
        private TransformationMethod m25844j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C6097h ? ((C6097h) transformationMethod).m25859a() : transformationMethod;
        }

        /* JADX INFO: renamed from: k */
        private void m25845k() {
            this.f23054a.setFilters(mo25847a(this.f23054a.getFilters()));
        }

        /* JADX INFO: renamed from: m */
        private TransformationMethod m25846m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C6097h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C6097h(transformationMethod);
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: a */
        InputFilter[] mo25847a(InputFilter[] inputFilterArr) {
            return !this.f23056c ? m25843h(inputFilterArr) : m25841f(inputFilterArr);
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: b */
        public boolean mo25848b() {
            return this.f23056c;
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: c */
        void mo25849c(boolean z10) {
            if (z10) {
                m25853l();
            }
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: d */
        void mo25850d(boolean z10) {
            this.f23056c = z10;
            m25853l();
            m25845k();
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: e */
        TransformationMethod mo25851e(TransformationMethod transformationMethod) {
            return this.f23056c ? m25846m(transformationMethod) : m25844j(transformationMethod);
        }

        /* JADX INFO: renamed from: i */
        void m25852i(boolean z10) {
            this.f23056c = z10;
        }

        /* JADX INFO: renamed from: l */
        void m25853l() {
            this.f23054a.setTransformationMethod(mo25851e(this.f23054a.getTransformationMethod()));
        }
    }

    /* JADX INFO: renamed from: e0.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract InputFilter[] mo25847a(InputFilter[] inputFilterArr);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo25848b();

        /* JADX INFO: renamed from: c */
        abstract void mo25849c(boolean z10);

        /* JADX INFO: renamed from: d */
        abstract void mo25850d(boolean z10);

        /* JADX INFO: renamed from: e */
        abstract TransformationMethod mo25851e(TransformationMethod transformationMethod);
    }

    /* JADX INFO: renamed from: e0.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends b {

        /* JADX INFO: renamed from: a */
        private final a f23057a;

        c(TextView textView) {
            this.f23057a = new a(textView);
        }

        /* JADX INFO: renamed from: f */
        private boolean m25854f() {
            return !C3650e.m15641i();
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: a */
        InputFilter[] mo25847a(InputFilter[] inputFilterArr) {
            return m25854f() ? inputFilterArr : this.f23057a.mo25847a(inputFilterArr);
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: b */
        public boolean mo25848b() {
            return this.f23057a.mo25848b();
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: c */
        void mo25849c(boolean z10) {
            if (m25854f()) {
                return;
            }
            this.f23057a.mo25849c(z10);
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: d */
        void mo25850d(boolean z10) {
            if (m25854f()) {
                this.f23057a.m25852i(z10);
            } else {
                this.f23057a.mo25850d(z10);
            }
        }

        @Override // p363e0.C6095f.b
        /* JADX INFO: renamed from: e */
        TransformationMethod mo25851e(TransformationMethod transformationMethod) {
            return m25854f() ? transformationMethod : this.f23057a.mo25851e(transformationMethod);
        }
    }

    public C6095f(TextView textView, boolean z10) {
        AbstractC1455f.m5378h(textView, "textView cannot be null");
        if (z10) {
            this.f23053a = new a(textView);
        } else {
            this.f23053a = new c(textView);
        }
    }

    /* JADX INFO: renamed from: a */
    public InputFilter[] m25836a(InputFilter[] inputFilterArr) {
        return this.f23053a.mo25847a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25837b() {
        return this.f23053a.mo25848b();
    }

    /* JADX INFO: renamed from: c */
    public void m25838c(boolean z10) {
        this.f23053a.mo25849c(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m25839d(boolean z10) {
        this.f23053a.mo25850d(z10);
    }

    /* JADX INFO: renamed from: e */
    public TransformationMethod m25840e(TransformationMethod transformationMethod) {
        return this.f23053a.mo25851e(transformationMethod);
    }
}
