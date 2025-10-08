package zz1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;

/* loaded from: classes5.dex */
public final class c implements l0 {

    /* renamed from: d */
    public final /* synthetic */ d f448335d;

    public c(d dVar) {
        this.f448335d = dVar;
    }

    @Override // com.tencent.mm.network.l0
    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        d dVar = this.f448335d;
        dVar.f448339e.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        u0 u0Var = dVar.f448340f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, dVar);
        }
    }
}
