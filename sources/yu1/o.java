package yu1;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import ph5.p0;
import wq4.r83;

/* loaded from: classes10.dex */
public final class o implements su4.j {

    /* renamed from: a */
    public final /* synthetic */ r f439748a;

    public o(r rVar) {
        this.f439748a = rVar;
    }

    @Override // su4.j
    public void a(int i16, int i17, r83 r83Var) {
        r rVar = this.f439748a;
        boolean z16 = false;
        rVar.f439764f = false;
        if (i16 == 4 && i17 == rVar.f439761c && r83Var != null) {
            com.tencent.mm.protobuf.g gVar = r83Var.f408852d;
            byte[] bArr = gVar != null ? gVar.f181696a : null;
            rVar.f439762d = bArr;
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    z16 = true;
                }
            }
            rVar.f439763e = z16;
            LinkedList LensList = r83Var.f408853e;
            kotlin.jvm.internal.o.f(LensList, "LensList");
            v.V(new p(rVar, LensList));
        } else if (i16 == 0 && i17 == 0 && r83Var != null) {
            rVar.f439763e = false;
            com.tencent.mm.protobuf.g gVar2 = r83Var.f408852d;
            rVar.f439762d = gVar2 != null ? gVar2.f181696a : null;
            LinkedList LensList2 = r83Var.f408853e;
            kotlin.jvm.internal.o.f(LensList2, "LensList");
            v.V(new p(rVar, LensList2));
        } else {
            v.V(new p(rVar, p0.f327427d));
        }
        m2.j("MicroMsg.StickerPanelData", "getLensList onResult: " + rVar.f439764f + ", " + rVar.f439763e, null);
    }
}
