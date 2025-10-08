package zz1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import vz1.r1;
import wq4.ml0;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f448389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(List list, Continuation continuation) {
        super(2, continuation);
        this.f448389d = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f448389d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h hVar = new h(0, "", 0, 0);
        List list = this.f448389d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            ml0 ml0Var = (ml0) list.get(i16);
            m2.j("MicroMsg.FavSyncService", "[handleBatchGetXml] favId = " + ml0Var.f404996d + ", status = " + ml0Var.f404997e, null);
            if (ml0Var.f404997e != 0) {
                ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ka()).K3();
            } else {
                d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().z7(ml0Var.f404996d);
                if (d2VarZ7 == null) {
                    m2.e("MicroMsg.FavSyncService", "[handleBatchGetXml] item = null, continue", null);
                } else {
                    m2.j("MicroMsg.FavSyncService", "[handleBatchGetXml] batch get xml = " + ml0Var.f404998f, null);
                    if (!x8.K0(ml0Var.f404998f)) {
                        String str = ml0Var.f404998f;
                        d2VarZ7.field_xml = str;
                        if (r1.a(str)) {
                            d2VarZ7.Z0(ml0Var.f404998f);
                            d2VarZ7.field_flag = ml0Var.f404999g;
                            d2VarZ7.field_localSeq = ml0Var.f405001i;
                            d2VarZ7.field_updateTime = ml0Var.f405000h * 1000;
                            d2.O0(d2VarZ7);
                            o1.H0(d2VarZ7);
                            d2VarZ7.field_itemStatus = 10;
                            ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().H(d2VarZ7, d4.COL_LOCALID);
                            if ((ml0Var.f404999g & 1) != 0) {
                                o1.l(((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().z7(ml0Var.f404996d), null, 4);
                            }
                            ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ka()).K3();
                        } else {
                            m2.e("MicroMsg.FavSyncService", "[handleBatchGetXml] check illegal xml = " + ml0Var.f404998f, null);
                            hVar.f448346a = hVar.f448346a + 1;
                            String field_xml = d2VarZ7.field_xml;
                            kotlin.jvm.internal.o.f(field_xml, "field_xml");
                            hVar.f448347b = field_xml;
                        }
                    }
                }
            }
        }
        return hVar;
    }
}
