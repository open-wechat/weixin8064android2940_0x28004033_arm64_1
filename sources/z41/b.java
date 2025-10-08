package z41;

import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f441872d;

    /* renamed from: e */
    public final /* synthetic */ c f441873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(JSONObject jSONObject, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f441872d = jSONObject;
        this.f441873e = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f441872d, this.f441873e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws n {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Object objOpt = this.f441872d.opt("data");
        boolean z16 = objOpt instanceof ByteBuffer;
        c cVar = this.f441873e;
        if (z16) {
            return c1.h(new oh5.l("data", cVar.b(cVar.f441874d.update(zc1.h.a((ByteBuffer) objOpt)))));
        }
        if (!(objOpt instanceof String)) {
            throw new n(f51.f.f225952g, "fail:signature not string or arraybuffer");
        }
        Cipher cipher = cVar.f441874d;
        byte[] bytes = ((String) objOpt).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return c1.h(new oh5.l("data", cVar.b(cipher.update(bytes))));
    }
}
