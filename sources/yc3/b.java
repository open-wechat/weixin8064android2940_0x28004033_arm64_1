package yc3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import tq4.fh;
import tq4.gh;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f434744d;

    /* renamed from: e, reason: collision with root package name */
    public final v0 f434745e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f434746f;

    /* renamed from: g, reason: collision with root package name */
    public int f434747g = 0;

    public b(boolean z16, byte[] bArr) {
        this.f434746f = true;
        this.f434746f = z16;
        fh fhVar = new fh(z16);
        this.f434745e = fhVar;
        ((gh) fhVar.getReqObj()).f366602b.f397397e = g.b(bArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f434744d = u0Var;
        this.f434747g++;
        return dispatch(sVar, this.f434745e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f434746f ? 3789 : 3644;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            u0 u0Var = this.f434744d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        if (this.f434747g < 2) {
            if (doScene(dispatcher(), this.f434744d) < 0) {
                this.f434744d.onSceneEnd(3, -1, "", this);
            }
        } else {
            u0 u0Var2 = this.f434744d;
            if (u0Var2 != null) {
                u0Var2.onSceneEnd(i17, i18, str, this);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
