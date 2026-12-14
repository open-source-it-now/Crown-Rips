package p243U2;

import android.util.SparseIntArray;
import com.google.android.gms.common.api.Api;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: U2.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2496z {

    /* JADX INFO: renamed from: a */
    public final int f8771a;

    /* JADX INFO: renamed from: b */
    public final int f8772b;

    /* JADX INFO: renamed from: c */
    public final SparseIntArray f8773c;

    /* JADX INFO: renamed from: d */
    public final int f8774d;

    /* JADX INFO: renamed from: e */
    public final int f8775e;

    /* JADX INFO: renamed from: f */
    public boolean f8776f;

    /* JADX INFO: renamed from: g */
    public final int f8777g;

    public C2496z(int i10, int i11, SparseIntArray sparseIntArray) {
        this(i10, i11, sparseIntArray, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER, -1);
    }

    public C2496z(int i10, int i11, SparseIntArray sparseIntArray, int i12, int i13, int i14) {
        AbstractC0924k.m3504i(i10 >= 0 && i11 >= i10);
        this.f8772b = i10;
        this.f8771a = i11;
        this.f8773c = sparseIntArray;
        this.f8774d = i12;
        this.f8775e = i13;
        this.f8777g = i14;
    }
}
