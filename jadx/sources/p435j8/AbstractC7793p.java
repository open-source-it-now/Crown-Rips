package p435j8;

import android.content.Context;

/* JADX INFO: renamed from: j8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7793p {

    /* JADX INFO: renamed from: a */
    private final C7792o f30142a = new C7792o(m33893b());

    /* JADX INFO: renamed from: b */
    private final Context f30143b;

    /* JADX INFO: renamed from: c */
    private final String f30144c;

    public AbstractC7793p(Context context, String str) {
        this.f30143b = context;
        this.f30144c = str;
    }

    /* JADX INFO: renamed from: a */
    public Context m33892a() {
        return this.f30143b;
    }

    /* JADX INFO: renamed from: b */
    public String m33893b() {
        return "Universal" + this.f30144c + "Module";
    }
}
