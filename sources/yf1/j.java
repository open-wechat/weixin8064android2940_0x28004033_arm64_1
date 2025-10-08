package yf1;

import com.tencent.mm.vfs.w6;
import ct4.f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lyf1/j;", "Lct4/f0;", "Lpe0/p;", "Lpe0/q;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class j extends f0<pe0.p, pe0.q> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        pe0.p pVar = (pe0.p) bVar;
        boolean zK = w6.k(pVar.f326728c);
        String str = pVar.f326728c;
        return new pe0.q(pVar.f326727b, str, zK ? w6.O(str, 0, -1) : null);
    }
}
