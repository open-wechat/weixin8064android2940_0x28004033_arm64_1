package y92;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f433002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var) {
        super(1);
        this.f433002d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String str;
        String str2;
        la2.d it = (la2.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof la2.e) {
            h0 h0Var = this.f433002d;
            if (h0Var.f433042r.f197967x) {
                String str3 = h0Var.f433045u;
                String str4 = "";
                xd2.p pVar = ((la2.e) it).f297020a;
                if (pVar == null || (str = pVar.f422719a) == null) {
                    str = "";
                }
                h0Var.e(!kotlin.jvm.internal.o.b(str3, str));
                if (pVar != null && (str2 = pVar.f422719a) != null) {
                    str4 = str2;
                }
                h0Var.f433045u = str4;
                ma2.b bVar = h0Var.B;
                LinkedList linkedList = bVar.f303691g;
                if (linkedList != null) {
                    bVar.b(h0Var.f433048x == 2 ? 4 : 2, linkedList, str4);
                }
                Iterator it5 = ((ArrayList) ((oh5.n) h0Var.D).getValue()).iterator();
                while (true) {
                    String str5 = null;
                    if (!it5.hasNext()) {
                        break;
                    }
                    la2.a aVar = (la2.a) it5.next();
                    xd2.p pVar2 = aVar.f297010d;
                    if (pVar2 != null) {
                        str5 = pVar2.f422719a;
                    }
                    aVar.f297011e = kotlin.jvm.internal.o.b(str5, h0Var.f433045u);
                }
                la2.f fVar = h0Var.E;
                if (fVar == null) {
                    kotlin.jvm.internal.o.o("focusSelectAdapter");
                    throw null;
                }
                fVar.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
