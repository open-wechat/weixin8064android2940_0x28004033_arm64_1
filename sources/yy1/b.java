package yy1;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import nt0.n8;
import p53.q1;
import vr.v1;
import wq4.sj5;
import wq4.uj5;

/* loaded from: classes9.dex */
public class b implements u0 {

    /* renamed from: d */
    public final /* synthetic */ d f440519d;

    public b(d dVar) {
        this.f440519d = dVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n8.e().s(106, this);
        d dVar = this.f440519d;
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.RedirectToChattingByPhoneHelper", "hy: err net.errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
            d.a(dVar, null);
            return;
        }
        m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: searched data.", null);
        uj5 uj5VarK = ((q1) n1Var).K();
        m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: contact count: %d", Integer.valueOf(uj5VarK.D));
        if (uj5VarK.D <= 0) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: only one result is retrieved. start to chatting directly", null);
            dVar.f(uj5VarK);
            return;
        }
        LinkedList linkedList = uj5VarK.E;
        if (linkedList.isEmpty()) {
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: no result is retrieved. start to search UI", null);
            d.a(dVar, uj5VarK);
        }
        if (linkedList.size() <= 1) {
            dVar.e((sj5) linkedList.getFirst());
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("add_more_friend_search_scene", 3);
            intent.putExtra("result", uj5VarK.toByteArray());
            m2.j("MicroMsg.RedirectToChattingByPhoneHelper", "hy: more than one contact is resolved. starting to ContactSearchResultUI", null);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.k(intent, dVar.f440525b);
        } catch (IOException e16) {
            m2.n("MicroMsg.RedirectToChattingByPhoneHelper", e16, "", new Object[0]);
        }
    }
}
