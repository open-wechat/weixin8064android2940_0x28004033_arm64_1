package yu1;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.c0;
import ph5.d0;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f439751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f439751d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("processRecommend: ");
        r rVar = this.f439751d;
        sb6.append(rVar.f439770l.size());
        sb6.append(", ");
        sb6.append(rVar.f439766h);
        m2.j("MicroMsg.StickerPanelData", sb6.toString(), null);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = rVar.f439770l;
        int i16 = 0;
        if (linkedList2.size() > 0) {
            linkedList.add(r.f439753q);
            linkedList.addAll(linkedList2);
            for (dw3 dw3Var : rVar.f439771m) {
                Iterator it = linkedList2.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((dw3) it.next()).f397704d, dw3Var.f397704d)) {
                        break;
                    }
                    i17++;
                }
                if (i17 < 0) {
                    m2.j("MicroMsg.StickerPanelData", "processRecommend: append", null);
                    linkedList.add(dw3Var);
                }
            }
            if (rVar.f439766h || rVar.f439763e) {
                linkedList.add(r.f439754r);
            } else {
                linkedList.add(r.f439755s);
            }
        }
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        for (Object obj : linkedList) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            arrayList.add(new ou4.d((dw3) obj, i16, 1));
            i16 = i18;
        }
        k kVar = (k) rVar.f439760b;
        kVar.getClass();
        v.K("StickerPanelCallbackWrapper_onRecommend", true, new j(kVar, arrayList));
        return f0.f319900a;
    }
}
