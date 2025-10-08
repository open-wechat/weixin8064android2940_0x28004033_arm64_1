package yv0;

import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.o3;
import dl.oi;
import java.util.Objects;
import nt0.n8;
import nt0.y7;

/* loaded from: classes7.dex */
public class z implements y7 {

    /* renamed from: a */
    public final /* synthetic */ h8 f439864a;

    public z(a0 a0Var, h8 h8Var) {
        this.f439864a = h8Var;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        h7 h7VarR = n8.b().r();
        h8 h8Var = this.f439864a;
        Objects.toString(((o3) h7VarR).n(h8Var.f183458x, true));
        LbsSayHiEvent lbsSayHiEvent = new LbsSayHiEvent();
        String str2 = h8Var.f183458x;
        oi oiVar = lbsSayHiEvent.f51811g;
        oiVar.f213767a = str2;
        oiVar.f213768b = 1;
        lbsSayHiEvent.e();
    }
}
