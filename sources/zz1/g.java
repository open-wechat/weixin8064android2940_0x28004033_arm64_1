package zz1;

import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;

/* loaded from: classes9.dex */
public final class g implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f448345d;

    public g(di5.l lVar) {
        this.f448345d = lVar;
    }

    @Override // com.tencent.mm.network.l0
    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f448345d.invoke(new a(i17, i18, str, v0Var, bArr));
    }
}
