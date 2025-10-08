package y73;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.l;
import oh5.n;
import x73.j;
import x73.k;
import z73.m;

/* loaded from: classes12.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f432777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f432777d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f432777d;
        k kVar = new k((m) ((n) hVar.f432784m).getValue());
        l.d(kVar.f421277g, null, null, new j(kVar, null), 3, null);
        m2.j("MicroMsg.MTR.MTRExecutor", "executor started", null);
        h.b(hVar, kVar, null, 1, 1, null);
        return kVar;
    }
}
