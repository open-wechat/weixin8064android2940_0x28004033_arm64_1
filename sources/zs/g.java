package zs;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.w1;
import oh5.f0;
import r53.i3;
import r53.q3;
import rg0.j1;
import wq4.bm5;
import wq4.g8;
import wq4.mo3;

/* loaded from: classes7.dex */
public final class g extends vh5.l implements di5.l {

    /* renamed from: d */
    public int f447235d;

    /* renamed from: e */
    public final /* synthetic */ l f447236e;

    /* renamed from: f */
    public final /* synthetic */ i73.l f447237f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, i73.l lVar2, Continuation continuation) {
        super(1, continuation);
        this.f447236e = lVar;
        this.f447237f = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new g(this.f447236e, this.f447237f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((g) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f0 f0Var;
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f447235d;
        f0 f0Var2 = f0.f319900a;
        i73.l lVar = this.f447237f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l lVar2 = this.f447236e;
            qs.k kVar = lVar2.f447273i;
            g73.f fVar = kVar.f339446h;
            if (fVar == null) {
                lVar.f268045a = -520009;
                return f0Var2;
            }
            bn4.b bVarM = kVar.f339440b.m();
            if (bVarM == null) {
                lVar.f268045a = -520003;
                return f0Var2;
            }
            Integer numH = i73.c.h(lVar2, false, 1, null);
            if (numH != null) {
                lVar.f268045a = numH.intValue();
                return f0Var2;
            }
            StringBuilder sb6 = new StringBuilder();
            int i17 = fVar.f236587d;
            sb6.append(fVar.getString(i17 + 3));
            sb6.append(fVar.getLong(i17 + 0));
            sb6.append('T');
            sb6.append(fVar.getLong(i17 + 2));
            String string = sb6.toString();
            lVar2.f447273i.f339445g.put("send_client_msg_id", string);
            g8 g8Var = new g8();
            int i18 = bVarM.f437858d;
            g8Var.f399674e = bVarM.getString(i18 + 0);
            g8Var.f399675f = bVarM.getInteger(i18 + 1);
            g8Var.f399680n = string;
            bn4.b bVar = lVar2.f447273i.f339448j;
            if (bVar != null) {
                String strA = zs4.b.a(bVar.toXml(), "appmsg");
                if (strA == null) {
                    strA = "";
                }
                g8Var.f399678i = strA;
                g8Var.f399677h = bVar.getInteger(bVar.f437858d + 6);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                String strA2 = zs4.b.a(fVar.getString(i17 + 13), "appmsg");
                if (strA2 == null) {
                    strA2 = "";
                }
                g8Var.f399678i = strA2;
                g8Var.f399677h = bVarM.getInteger(i18 + 6);
            }
            Map map = lVar2.f447273i.f339445g;
            String str = g8Var.f399678i;
            map.put("send_xml_length", new Integer(str != null ? str.length() : 0));
            g8Var.f399679m = (int) x8.i1();
            g8Var.f399676g = fVar.getString(i17 + 3);
            g8Var.f399673d = w1.s();
            g8Var.f399684r = fVar.getString(i17 + 12);
            bm5 bm5Var = new bm5();
            lVar.getClass();
            bm5Var.f395723d = g8Var;
            if (((PluginMessengerFoundation) ((q3) n0.c(q3.class))).fa(fVar.getString(i17 + 3))) {
                bm5Var.f395734r = ((u1) ((i3) j1.s(i3.class))).fa().X(fVar.getString(i17 + 3));
            }
            com.tencent.mm.modelbase.i iVarB = bm5Var.b();
            this.f447235d = 1;
            objB = ch0.h.b(iVarB, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) objB;
        lVar.f268047c = fVar2.f66520a;
        lVar.f268048d = fVar2.f66521b;
        String str2 = fVar2.f66522c;
        String str3 = str2 != null ? str2 : "";
        lVar.getClass();
        lVar.f268049e = str3;
        lVar.f268051g = (mo3) fVar2.f66523d;
        n1 n1Var = fVar2.f66524e;
        lVar.f268050f = n1Var != null ? n1Var.getType() : 0;
        if (!fVar2.b()) {
            lVar.f268046b.put("send_cgi_err_type", new Integer(fVar2.f66520a));
            lVar.f268046b.put("send_cgi_err_code", new Integer(fVar2.f66521b));
            String str4 = fVar2.f66522c;
            if (str4 != null) {
                String str5 = wk5.n0.K(str4) ^ true ? str4 : null;
                if (str5 != null) {
                    lVar.f268046b.put("send_cgi_err_msg", str5);
                }
            }
            lVar.f268045a = -520004;
        } else if (fVar2.f66523d == null) {
            lVar.f268045a = -520005;
        }
        return f0Var2;
    }
}
