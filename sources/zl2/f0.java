package zl2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import b32.k1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import g32.a2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import pp2.f5;
import wq4.as;
import wq4.r20;
import wq4.uk4;
import wq4.w26;
import wq4.yt5;

/* loaded from: classes2.dex */
public final class f0 extends UIComponent implements k1 {

    /* renamed from: d */
    public final boolean f446066d;

    /* renamed from: e */
    public final ArrayList f446067e;

    /* renamed from: f */
    public String f446068f;

    /* renamed from: g */
    public FinderJumpInfo f446069g;

    /* renamed from: h */
    public wm2.n f446070h;

    /* renamed from: i */
    public WxRecyclerAdapter f446071i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean z16 = true;
        if (a20.f118939a.h0() != 1 && ((Number) ((o32.g) ((oh5.n) a20.f119248u9).getValue()).p()).intValue() != 1) {
            z16 = false;
        }
        this.f446066d = z16;
        this.f446067e = new ArrayList();
        this.f446068f = "";
    }

    public static final int B3(f0 f0Var, LinearLayoutManager linearLayoutManager) {
        f0Var.getClass();
        int iT = linearLayoutManager.t();
        m2.j("FinderPostRedPackCoverUIC", "[findFirstCompletelyVisibleItemPosition] pos:" + iT, null);
        if (iT < 0) {
            return 0;
        }
        return iT;
    }

    public final yt5 C3(int i16) {
        yt5 yt5Var = new yt5();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJump_id("abcdefg");
        finderJumpInfo.setBusiness_type(8);
        LinkedList<w26> linkedList = new LinkedList<>();
        w26 w26Var = new w26();
        w26Var.set(2, 15);
        w26Var.set(1, 1);
        r20 r20Var = new r20();
        LinkedList linkedList2 = new LinkedList();
        w26 w26Var2 = new w26();
        w26Var2.set(2, 0);
        uk4 uk4Var = new uk4();
        uk4Var.set(0, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_red_33083e7d0307413dbeac8f9cdd22ba66.png");
        uk4Var.set(1, "\u9886\u53d6\u7ea2\u5305\u5c01\u9762");
        w26Var2.set(3, uk4Var);
        linkedList2.add(w26Var2);
        w26 w26Var3 = new w26();
        w26Var3.set(2, 5);
        w26Var3.set(11, 5);
        as asVar = new as();
        asVar.set(0, "https://mmcomm.qpic.cn/wx_redskin/srAemkSSszmqgpIypB1o8wY0ENmzDLb2BIzhJugRaAKMsoTAAxawbYUX3xfjouQK/");
        asVar.set(1, "\u9886\u53d6wo\u8d2d\u7269\u65e5\u8bb0\u7684\u7ea2\u5305\u5c01\u9762");
        asVar.set(2, "23123\u4eba\u5df2\u9886\u53d6");
        asVar.set(4, "\u9886\u53d6");
        asVar.set(8, "#FFFFFF");
        asVar.set(7, "#282828");
        w26Var3.set(8, asVar);
        linkedList2.add(w26Var3);
        r20Var.set(0, linkedList2);
        w26Var.set(24, r20Var);
        linkedList.add(w26Var);
        finderJumpInfo.setStyle(linkedList);
        yt5Var.set(3, finderJumpInfo);
        yt5Var.set(0, "https://mmcomm.qpic.cn/wx_redskin/srAemkSSszmqgpIypB1o8wY0ENmzDLb2BIzhJugRaAKMsoTAAxawbYUX3xfjouQK/");
        yt5Var.set(1, "https://dldir1v6.qq.com/weixin/checkresupdate/icons_filled_red_33083e7d0307413dbeac8f9cdd22ba66.png");
        yt5Var.set(2, Integer.valueOf(i16));
        return yt5Var;
    }

    public final void D3(FinderItem item) {
        LinkedList<w26> style;
        w26 w26Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = true;
        if (!(this.f446066d && (this.f446067e.isEmpty() ^ true))) {
            m2.j("FinderPostRedPackCoverUIC", "onEnterPreviewUI disable", null);
            return;
        }
        FinderJumpInfo finderJumpInfo = this.f446069g;
        if (finderJumpInfo == null || (style = finderJumpInfo.getStyle()) == null || (w26Var = (w26) ph5.n0.X(style)) == null) {
            return;
        }
        int integer = w26Var.getInteger(1);
        AppCompatActivity activity = getActivity();
        if ((activity instanceof MMActivity ? (MMActivity) activity : null) == null) {
            return;
        }
        item.getExtReading().set(3, 0);
        item.getExtReading().set(0, "");
        item.getExtReading().set(1, "");
        long expectId = item.getExpectId();
        if (item.getFeedObject().getAdFlag() == 0) {
            item.getFeedObject().setAdFlag(4);
        }
        String jump_id = finderJumpInfo.getJump_id();
        if (jump_id != null && jump_id.length() != 0) {
            z16 = false;
        }
        if (z16) {
            finderJumpInfo.setJump_id(expectId + "_business_type_" + finderJumpInfo.getBusiness_type());
        }
        androidx.lifecycle.j0 j0VarI3 = ((y42.i0) d05.u.f207372a.e(f5.class).a(y42.i0.class)).I3(expectId, 62);
        LinkedList linkedList = new LinkedList();
        linkedList.add(finderJumpInfo);
        y42.t tVar = new y42.t(62, expectId, integer, linkedList, false, null, 48, null);
        HashSet hashSet = new HashSet();
        hashSet.add(tVar);
        j0VarI3.postValue(hashSet);
    }

    public final void E3() {
        if (!this.f446066d) {
            m2.j("FinderPostRedPackCoverUIC", "request red pack cover is disable", null);
            return;
        }
        String strE = np2.c.e(getActivity());
        ma5.g gVarJ = new a2(strE).j();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) activity);
        gVarJ.K(new a0(strE, this));
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        if (this.f446067e.isEmpty()) {
            E3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        E3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        boolean z16 = true;
        if (a20.f118939a.h0() != 1 && ((Number) ((o32.g) ((oh5.n) a20.f119248u9).getValue()).p()).intValue() != 1) {
            z16 = false;
        }
        this.f446066d = z16;
        this.f446067e = new ArrayList();
        this.f446068f = "";
    }
}
