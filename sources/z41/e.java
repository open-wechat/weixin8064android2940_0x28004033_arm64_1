package z41;

import java.nio.ByteBuffer;
import java.security.Signature;
import java.security.SignatureException;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f441877d;

    /* renamed from: e */
    public final /* synthetic */ f f441878e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(JSONObject jSONObject, f fVar, Continuation continuation) {
        super(2, continuation);
        this.f441877d = jSONObject;
        this.f441878e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f441877d, this.f441878e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws SignatureException, n {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Object objOpt = this.f441877d.opt("data");
        boolean z16 = objOpt instanceof ByteBuffer;
        f fVar = this.f441878e;
        if (z16) {
            fVar.f441879d.update((ByteBuffer) objOpt);
        } else {
            if (!(objOpt instanceof String)) {
                throw new n(f51.f.f225952g, "fail:signature not string or arraybuffer");
            }
            Signature signature = fVar.f441879d;
            kotlin.jvm.internal.o.d(objOpt);
            byte[] bytes = ((String) objOpt).getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            signature.update(bytes);
        }
        return new HashMap();
    }
}
