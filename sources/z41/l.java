package z41;

import java.nio.ByteBuffer;
import java.security.Signature;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l extends g {

    /* renamed from: d, reason: collision with root package name */
    public final Signature f441888d;

    /* renamed from: e, reason: collision with root package name */
    public final ByteBuffer f441889e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f441890f;

    public l(Signature signature, ByteBuffer signatureBuffer) {
        kotlin.jvm.internal.o.g(signature, "signature");
        kotlin.jvm.internal.o.g(signatureBuffer, "signatureBuffer");
        this.f441888d = signature;
        this.f441889e = signatureBuffer;
    }

    @Override // z41.g
    public Object a(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new j(this, null), continuation);
    }

    @Override // z41.g
    public Object c(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new k(jSONObject, this, null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f441890f) {
            return;
        }
        this.f441890f = true;
    }
}
