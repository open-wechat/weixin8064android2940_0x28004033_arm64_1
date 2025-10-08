package zd2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.List;
import wq4.dd1;
import wq4.iz3;
import wq4.li4;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa1 f443687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f443688e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dd1 f443689f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(xa1 xa1Var, int i16, dd1 dd1Var) {
        super(4);
        this.f443687d = xa1Var;
        this.f443688e = i16;
        this.f443689f = dd1Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        List micUserLst = (List) obj;
        li4 anchorInfo = (li4) obj2;
        String str = (String) obj3;
        FinderObject finderObject = (FinderObject) obj4;
        kotlin.jvm.internal.o.g(micUserLst, "micUserLst");
        kotlin.jvm.internal.o.g(anchorInfo, "anchorInfo");
        ah0.v.F(micUserLst, new c3(anchorInfo));
        String string = anchorInfo.getString(1);
        th1 th1Var = (th1) anchorInfo.getCustom(0);
        String headUrl = (th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact5.getHeadUrl();
        th1 th1Var2 = (th1) anchorInfo.getCustom(0);
        String username = (th1Var2 == null || (finderContact4 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact4.getUsername();
        th1 th1Var3 = (th1) anchorInfo.getCustom(0);
        String nickname = (th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getNickname();
        String string2 = this.f443687d.getString(7);
        int integer = anchorInfo.getInteger(2);
        th1 th1Var4 = (th1) anchorInfo.getCustom(0);
        FinderAuthInfo authInfo = (th1Var4 == null || (finderContact2 = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact2.getAuthInfo();
        th1 th1Var5 = (th1) anchorInfo.getCustom(0);
        String signature = (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact.getSignature();
        th1 th1Var6 = (th1) anchorInfo.getCustom(0);
        String string3 = th1Var6 != null ? th1Var6.getString(8) : null;
        th1 th1Var7 = (th1) anchorInfo.getCustom(0);
        th1 th1Var8 = (th1) anchorInfo.getCustom(0);
        micUserLst.add(new xd2.p(string, headUrl, username, nickname, 2, string2, null, true, integer, authInfo, signature, 0, 0, false, string3, false, 0L, th1Var7, this.f443688e > 0, null, th1Var8 != null ? (iz3) th1Var8.getCustom(16) : null, 0, 0, str, this.f443689f.getByteString(4), 0L, null, 0, anchorInfo.getLong(4), finderObject != null ? FinderItem.Companion.a(finderObject, 0) : null, null, 1315551232, null));
        return oh5.f0.f319900a;
    }
}
