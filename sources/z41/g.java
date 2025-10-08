package z41;

import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class g implements AutoCloseable {
    public abstract Object a(JSONObject jSONObject, Continuation continuation);

    public final ByteBuffer b(byte[] bArr) {
        ByteBuffer byteBufferWrap;
        String str;
        if (bArr == null) {
            byteBufferWrap = ByteBuffer.allocate(0);
            str = "allocate(...)";
        } else {
            byteBufferWrap = ByteBuffer.wrap(bArr);
            str = "wrap(...)";
        }
        kotlin.jvm.internal.o.f(byteBufferWrap, str);
        return byteBufferWrap;
    }

    public abstract Object c(JSONObject jSONObject, Continuation continuation);
}
