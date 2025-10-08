package zd2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.li4;
import wq4.th1;

/* loaded from: classes3.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ li4 f444383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(li4 li4Var) {
        super(1);
        this.f444383d = li4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        String str = ((xd2.p) obj).f422721c;
        th1 th1Var = (th1) this.f444383d.getCustom(0);
        return Boolean.valueOf(kotlin.jvm.internal.o.b(str, (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername()));
    }
}
