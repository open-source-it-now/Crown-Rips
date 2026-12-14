package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3905v {

    /* JADX INFO: renamed from: b */
    public View f15889b;

    /* JADX INFO: renamed from: a */
    public final Map f15888a = new HashMap();

    /* JADX INFO: renamed from: c */
    final ArrayList f15890c = new ArrayList();

    public C3905v(View view) {
        this.f15889b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3905v)) {
            return false;
        }
        C3905v c3905v = (C3905v) obj;
        return this.f15889b == c3905v.f15889b && this.f15888a.equals(c3905v.f15888a);
    }

    public int hashCode() {
        return (this.f15889b.hashCode() * 31) + this.f15888a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f15889b + "\n") + "    values:";
        for (String str2 : this.f15888a.keySet()) {
            str = str + "    " + str2 + ": " + this.f15888a.get(str2) + "\n";
        }
        return str;
    }
}
