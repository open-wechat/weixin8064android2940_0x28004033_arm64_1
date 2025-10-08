package yz1;

import wq4.po0;
import wq4.rm2;
import wq4.wm2;
import wq4.z04;

/* loaded from: classes14.dex */
public abstract class s {
    public static final wm2 a(r finderTopicItem) {
        kotlin.jvm.internal.o.g(finderTopicItem, "finderTopicItem");
        wm2 wm2Var = new wm2();
        wm2Var.set(0, finderTopicItem.t());
        wm2Var.set(1, Integer.valueOf(finderTopicItem.u()));
        wm2Var.set(2, finderTopicItem.getIconUrl());
        wm2Var.set(3, finderTopicItem.k());
        wm2Var.set(7, finderTopicItem.o());
        wm2Var.set(5, finderTopicItem.r());
        t tVarP = finderTopicItem.p();
        if (tVarP != null) {
            rm2 rm2Var = new rm2();
            rm2Var.set(0, tVarP.k());
            rm2Var.set(1, Float.valueOf(tVarP.getLongitude()));
            rm2Var.set(2, Float.valueOf(tVarP.getLatitude()));
            wm2Var.set(4, rm2Var);
        }
        q qVarM = finderTopicItem.m();
        if (qVarM != null) {
            po0 po0Var = new po0();
            po0Var.set(0, qVarM.getTopicId());
            po0Var.set(1, qVarM.o());
            po0Var.set(2, qVarM.k());
            po0Var.set(4, Long.valueOf(qVarM.m()));
            po0Var.set(5, qVarM.getTitle());
            wm2Var.set(6, po0Var);
        }
        u uVarS = finderTopicItem.s();
        if (uVarS != null) {
            z04 z04Var = new z04();
            z04Var.set(0, uVarS.k());
            z04Var.set(1, Integer.valueOf(uVarS.m()));
            wm2Var.set(8, z04Var);
        }
        return wm2Var;
    }

    public static final r b(wm2 originFinderTopic) {
        kotlin.jvm.internal.o.g(originFinderTopic, "originFinderTopic");
        r rVar = new r();
        rVar.D(originFinderTopic.getString(0));
        rVar.E(originFinderTopic.getInteger(1));
        rVar.z(originFinderTopic.getString(2));
        rVar.w(originFinderTopic.getString(3));
        rVar.y(originFinderTopic.getString(7));
        rVar.B(originFinderTopic.getString(5));
        rm2 rm2Var = (rm2) originFinderTopic.getCustom(4);
        if (rm2Var != null) {
            t tVar = new t();
            tVar.p(rm2Var.getString(0));
            tVar.o(rm2Var.getFloat(1));
            tVar.m(rm2Var.getFloat(2));
            rVar.A(tVar);
        }
        po0 po0Var = (po0) originFinderTopic.getCustom(6);
        if (po0Var != null) {
            q qVar = new q();
            qVar.u(po0Var.getString(0));
            qVar.s(po0Var.getString(1));
            qVar.p(po0Var.getString(2));
            qVar.r(po0Var.getLong(4));
            qVar.t(po0Var.getString(5));
            rVar.x(qVar);
        }
        z04 z04Var = (z04) originFinderTopic.getCustom(8);
        if (z04Var != null) {
            u uVar = new u();
            uVar.o(z04Var.getString(0));
            uVar.p(z04Var.getInteger(1));
            rVar.C(uVar);
        }
        return rVar;
    }
}
