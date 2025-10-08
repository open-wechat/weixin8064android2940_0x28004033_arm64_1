package z41;

import javax.crypto.Cipher;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends g {

    /* renamed from: d, reason: collision with root package name */
    public final Cipher f441874d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f441875e;

    public c(Cipher cipher) {
        kotlin.jvm.internal.o.g(cipher, "cipher");
        this.f441874d = cipher;
    }

    @Override // z41.g
    public Object a(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new a(this, null), continuation);
    }

    @Override // z41.g
    public Object c(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new b(jSONObject, this, null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f441875e) {
            return;
        }
        this.f441875e = true;
    }
}
