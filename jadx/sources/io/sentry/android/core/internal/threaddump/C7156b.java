package io.sentry.android.core.internal.threaddump;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.android.core.internal.threaddump.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7156b {

    /* JADX INFO: renamed from: a */
    private final ArrayList f28195a;

    /* JADX INFO: renamed from: b */
    private final int f28196b = 0;

    /* JADX INFO: renamed from: c */
    private final int f28197c;

    /* JADX INFO: renamed from: d */
    public int f28198d;

    public C7156b(ArrayList arrayList) {
        this.f28195a = arrayList;
        this.f28197c = arrayList.size();
    }

    /* JADX INFO: renamed from: c */
    public static C7156b m31201c(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new C7156b(arrayList);
            }
            i10++;
            arrayList.add(new C7155a(i10, line));
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m31202a() {
        return this.f28198d < this.f28197c;
    }

    /* JADX INFO: renamed from: b */
    public C7155a m31203b() {
        int i10 = this.f28198d;
        if (i10 < this.f28196b || i10 >= this.f28197c) {
            return null;
        }
        ArrayList arrayList = this.f28195a;
        this.f28198d = i10 + 1;
        return (C7155a) arrayList.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m31204d() {
        this.f28198d--;
    }
}
