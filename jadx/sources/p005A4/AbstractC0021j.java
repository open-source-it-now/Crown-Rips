package p005A4;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.util.List;

/* JADX INFO: renamed from: A4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0021j {
    /* JADX INFO: renamed from: a */
    public static AbstractC0021j m96a(List list) {
        return new C0015d(list);
    }

    /* JADX INFO: renamed from: b */
    public static DataEncoder m97b() {
        return new JsonDataEncoderBuilder().configureWith(C0013b.f65a).ignoreNullValues(true).build();
    }

    /* JADX INFO: renamed from: c */
    public abstract List mo54c();
}
