package yc3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import tq4.ch;
import tq4.dh;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f434740d;

    /* renamed from: e, reason: collision with root package name */
    public final v0 f434741e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f434742f;

    /* renamed from: g, reason: collision with root package name */
    public int f434743g = 0;

    public a(boolean z16, byte[] bArr) {
        this.f434742f = true;
        this.f434742f = z16;
        ch chVar = new ch(z16);
        this.f434741e = chVar;
        ((dh) chVar.getReqObj()).f366594b.f395623e = g.b(bArr);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f434740d = u0Var;
        this.f434743g++;
        return dispatch(sVar, this.f434741e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f434742f ? 3944 : 836;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            u0 u0Var = this.f434740d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        if (this.f434743g < 2) {
            if (doScene(dispatcher(), this.f434740d) < 0) {
                this.f434740d.onSceneEnd(3, -1, "", this);
            }
        } else {
            u0 u0Var2 = this.f434740d;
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
