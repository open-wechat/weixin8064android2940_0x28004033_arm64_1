package zg2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import ph5.n0;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class c extends b {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(a userRequest, al2 al2Var, c65.b bVar, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 2) != 0 ? null : al2Var;
        bVar = (i16 & 4) != 0 ? null : bVar;
        kotlin.jvm.internal.o.g(userRequest, "userRequest");
        super(userRequest, al2Var, bVar);
    }

    @Override // zg2.b, qp2.j, iq1.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public String getF116354h() {
        LinkedList list;
        i52 i52Var;
        a aVar = this.f444658t;
        int i16 = aVar.f444642a;
        int integer = 0;
        if (i16 == 12 || i16 == 14 || i16 == 15) {
            i16 = 0;
        }
        i52 i52Var2 = aVar.f444650i;
        int integer2 = i52Var2 != null ? i52Var2.getInteger(0) : 0;
        i52 i52Var3 = aVar.f444650i;
        if (i52Var3 != null && (list = i52Var3.getList(6)) != null && (i52Var = (i52) n0.Y(list, 0)) != null) {
            integer = i52Var.getInteger(0);
        }
        m2.j("CgiFinderNavLiveVertica", "CgiFinderNavLiveVerticalStream getKey tabId: " + integer2 + " subTabId: " + integer + " pullType: " + i16, null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(integer2);
        sb6.append('_');
        sb6.append(integer);
        sb6.append('_');
        sb6.append(i16);
        return sb6.toString();
    }
}
