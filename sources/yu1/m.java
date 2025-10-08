package yu1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class m implements su4.c {

    /* renamed from: a */
    public final /* synthetic */ r f439746a;

    public m(r rVar) {
        this.f439746a = rVar;
    }

    @Override // su4.c
    public void a(int i16, dw3 dw3Var) {
        m2.j("MicroMsg.StickerPanelData", "getLensInfo onResult: " + dw3Var, null);
        if (dw3Var != null) {
            r rVar = this.f439746a;
            rVar.f439771m.add(dw3Var);
            rVar.d();
        }
    }
}
