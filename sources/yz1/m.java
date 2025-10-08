package yz1;

import wq4.om2;

/* loaded from: classes15.dex */
public abstract class m {
    public static final om2 a(l finderCollectionItem) {
        kotlin.jvm.internal.o.g(finderCollectionItem, "finderCollectionItem");
        om2 om2Var = new om2();
        om2Var.set(4, Integer.valueOf(finderCollectionItem.getFeedCount()));
        om2Var.set(5, Integer.valueOf(finderCollectionItem.s()));
        om2Var.set(6, Integer.valueOf(finderCollectionItem.t()));
        om2Var.set(7, Integer.valueOf(finderCollectionItem.getPrice()));
        om2Var.set(1, finderCollectionItem.getTitle());
        om2Var.set(0, Long.valueOf(finderCollectionItem.r()));
        om2Var.set(3, finderCollectionItem.getThumbUrl());
        om2Var.set(2, finderCollectionItem.p());
        om2Var.set(8, finderCollectionItem.m());
        om2Var.set(9, finderCollectionItem.getNickname());
        om2Var.set(10, finderCollectionItem.o());
        om2Var.set(11, finderCollectionItem.k());
        om2Var.set(12, Integer.valueOf(finderCollectionItem.getAuthIconType()));
        om2Var.set(13, Integer.valueOf(finderCollectionItem.u()));
        return om2Var;
    }

    public static final l b(om2 originFinderCollection) {
        kotlin.jvm.internal.o.g(originFinderCollection, "originFinderCollection");
        l lVar = new l();
        lVar.D(originFinderCollection.getInteger(4));
        lVar.C(originFinderCollection.getInteger(5));
        lVar.G(originFinderCollection.getInteger(6));
        lVar.H(originFinderCollection.getInteger(7));
        lVar.L(originFinderCollection.getString(1));
        lVar.B(originFinderCollection.getLong(0));
        lVar.K(originFinderCollection.getString(3));
        lVar.A(originFinderCollection.getString(2));
        lVar.y(originFinderCollection.getString(8));
        lVar.E(originFinderCollection.getString(9));
        lVar.z(originFinderCollection.getString(10));
        lVar.x(originFinderCollection.getString(11));
        lVar.w(originFinderCollection.getInteger(12));
        lVar.J(originFinderCollection.getInteger(13));
        return lVar;
    }
}
