package y62;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.LinkedList;
import wq4.a04;
import wq4.g21;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class xj extends r62.q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f432172a;

    /* renamed from: b, reason: collision with root package name */
    public final String f432173b;

    public xj(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f432172a = liveContext;
        this.f432173b = "Finder.LiveInsertGiftNotifyInterceptor";
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        a04 a04VarF;
        com.tencent.mm.protobuf.g byteString;
        a04 a04VarF2;
        com.tencent.mm.protobuf.g byteString2;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        qb2.nc ncVar = qb2.nc.f334681a;
        xd2.n nVar = qb2.nc.D;
        if (nVar != null && (a04VarF2 = nVar.f()) != null && (byteString2 = a04VarF2.getByteString(11)) != null) {
            d(respWrapper, byteString2, null);
            xd2.n nVar2 = qb2.nc.D;
            a04 a04VarF3 = nVar2 != null ? nVar2.f() : null;
            if (a04VarF3 != null) {
                a04VarF3.set(11, null);
            }
        }
        xd2.n nVar3 = qb2.nc.D;
        if (nVar3 == null || (a04VarF = nVar3.f()) == null || (byteString = a04VarF.getByteString(16)) == null) {
            return true;
        }
        xa1 xa1Var = new xa1();
        try {
            xa1Var.parseFrom(byteString.g());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            xa1Var = null;
        }
        if (xa1Var != null) {
            com.tencent.mm.protobuf.g byteString3 = xa1Var.getByteString(4);
            th1 th1Var = (th1) xa1Var.getCustom(13);
            if (byteString3 != null) {
                d(respWrapper, byteString3, th1Var);
            }
        }
        qb2.nc ncVar2 = qb2.nc.f334681a;
        xd2.n nVar4 = qb2.nc.D;
        a04 a04VarF4 = nVar4 != null ? nVar4.f() : null;
        if (a04VarF4 == null) {
            return true;
        }
        a04VarF4.set(16, null);
        return true;
    }

    public final void d(r62.b bVar, com.tencent.mm.protobuf.g gVar, th1 th1Var) {
        LinkedList list;
        g21 g21Var = bVar.f342815a;
        if (g21Var == null || (list = g21Var.getList(14)) == null) {
            return;
        }
        xa1 xa1Var = new xa1();
        xa1Var.set(1, 20009);
        xa1Var.set(4, gVar);
        xa1Var.set(2, md2.j4.f304079a.m());
        th1 th1Var2 = new th1();
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(((zd2.v0) this.f432172a.a(zd2.v0.class)).f444185n);
        th1Var2.set(0, finderContact);
        xa1Var.set(0, th1Var2);
        xa1Var.set(13, th1Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f432173b, "insert liveappmsg:" + xa1Var.hashCode() + ", client_msg_id:" + xa1Var.getString(2), null);
        list.add(xa1Var);
    }
}
