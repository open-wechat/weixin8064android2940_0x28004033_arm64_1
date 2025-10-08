package yz4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.m;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.templateview.ChattingMultiCoverView;
import com.tencent.mm.vfs.w6;
import ct4.z;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import pe0.j;
import pe0.k;
import pe0.k0;
import pe0.n0;
import qy2.g;
import wv.h;

/* loaded from: classes7.dex */
public final class b extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ChattingMultiCoverView f440717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ChattingMultiCoverView chattingMultiCoverView) {
        super(3);
        this.f440717d = chattingMultiCoverView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws NoSuchAlgorithmException {
        String str;
        lu0.a aVar;
        List list;
        String str2;
        ((Number) obj).intValue();
        View view = (View) obj2;
        lu0.b bVar = (lu0.b) obj3;
        o.g(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R.id.thp);
        o.d(imageView);
        int i16 = ChattingMultiCoverView.f191838g;
        ChattingMultiCoverView chattingMultiCoverView = this.f440717d;
        chattingMultiCoverView.getClass();
        int i17 = c.f440718a;
        k kVar = new k(i17, i17);
        kVar.f326715e = R.raw.chatting_note_default_img;
        String str3 = "";
        if (bVar == null || (str = bVar.f300559a) == null) {
            str = "";
        }
        if (w6.k(str)) {
            n0 n0Var = (n0) bv4.n0.c(n0.class);
            if (bVar != null && (str2 = bVar.f300559a) != null) {
                str3 = str2;
            }
            ((g) n0Var).da(imageView, str3, kVar);
        } else if (bVar == null || (aVar = bVar.f300560b) == null) {
            chattingMultiCoverView.getViewModel();
        } else {
            iu0.a aVar2 = new iu0.a(aVar.f300548a);
            aVar2.c(aVar.f300549b);
            aVar2.a(aVar.f300550c);
            aVar2.f272436d = aVar.f300551d;
            String str4 = aVar.f300552e;
            o.g(str4, "<set-?>");
            aVar2.f272437e = str4;
            aVar2.b(aVar.f300553f);
            aVar2.f272439g = aVar.f300554g;
            aVar2.f272440h = aVar.f300555h;
            aVar2.f272441i = aVar.f300556i;
            String str5 = aVar.f300557j;
            o.g(str5, "<set-?>");
            aVar2.f272442j = str5;
            String str6 = aVar.f300558k;
            o.g(str6, "<set-?>");
            aVar2.f272443k = str6;
            aVar2.f272444l = 0L;
            String strAa = ((h) ((k0) bv4.n0.c(k0.class))).aa(kVar, aVar2);
            m mVarC = bv4.n0.c(n0.class);
            o.f(mVarC, "getService(...)");
            z zVarBb = n0.bb((n0) mVarC, strAa, kVar, imageView, null, 8, null);
            zVarBb.l("KeyCdnParams", aVar2);
            j.b(((h) ((k0) bv4.n0.c(k0.class))).da(), zVarBb, null, 2, null);
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.thq);
        o.d(frameLayout);
        frameLayout.removeAllViews();
        if (bVar != null && (list = bVar.f300561c) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                frameLayout.addView((View) it.next());
            }
        }
        return f0.f319900a;
    }
}
