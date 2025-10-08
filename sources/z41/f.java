package z41;

import java.security.Signature;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends g {

    /* renamed from: d, reason: collision with root package name */
    public final Signature f441879d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f441880e;

    public f(Signature signature) {
        kotlin.jvm.internal.o.g(signature, "signature");
        this.f441879d = signature;
    }

    @Override // z41.g
    public Object a(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new d(this, null), continuation);
    }

    @Override // z41.g
    public Object c(JSONObject jSONObject, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new e(jSONObject, this, null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.f441880e) {
            return;
        }
        this.f441880e = true;
    }
}
