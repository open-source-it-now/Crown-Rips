package p005A4;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: renamed from: A4.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0025n {
    /* JADX INFO: renamed from: a */
    static AbstractC0025n m105a(long j10) {
        return new C0019h(j10);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC0025n m106b(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        AbstractC0025n abstractC0025nM105a = m105a(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return abstractC0025nM105a;
                    }
                    AbstractC0025n abstractC0025nM105a2 = m105a(jsonReader.nextLong());
                    jsonReader.close();
                    return abstractC0025nM105a2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract long mo90c();
}
