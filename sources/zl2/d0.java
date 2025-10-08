package zl2;

import android.content.res.Resources;
import android.view.View;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.redpacket.FinderRedPacketScaleLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import wq4.mj;
import wq4.yt5;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f446056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketScaleLayoutManager f446057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f446058f;

    public d0(f0 f0Var, FinderRedPacketScaleLayoutManager finderRedPacketScaleLayoutManager, v1 v1Var) {
        this.f446056d = f0Var;
        this.f446057e = finderRedPacketScaleLayoutManager;
        this.f446058f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f446056d;
        int iB3 = f0.B3(f0Var, this.f446057e);
        if (iB3 >= 0) {
            ArrayList arrayList2 = f0Var.f446067e;
            if (iB3 < arrayList2.size()) {
                Object obj = arrayList2.get(iB3);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                yt5 yt5Var = (yt5) obj;
                wm2.n nVar = f0Var.f446070h;
                if (nVar != null) {
                    nVar.f393629g.a();
                    FinderJumpInfo finderJumpInfo = (FinderJumpInfo) yt5Var.getCustom(3);
                    String wording = finderJumpInfo != null ? finderJumpInfo.getWording() : null;
                    if (wording == null || wording.length() == 0) {
                        MMActivity mMActivity = nVar.f393626d;
                        s1 s1VarB = b32.h.f11556a.b(np2.c.e(mMActivity));
                        if (s1VarB != null) {
                            mj mjVarA = b32.d.a(s1VarB, true);
                            string = mjVarA != null ? mjVarA.getString(1) : null;
                            if (string == null) {
                                string = s1VarB.G0();
                            }
                        } else {
                            string = "";
                        }
                        wording = mMActivity.getResources().getString(R.string.ewt, string);
                    }
                    String str = wording;
                    String string2 = yt5Var.getString(1);
                    String str2 = string2 == null ? "" : string2;
                    FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) yt5Var.getCustom(3);
                    String str3 = str2;
                    wm2.n.b(nVar, str3, str, 1, false, 8, null);
                    wm2.n.e(nVar, str3, str, 1, 0, finderJumpInfo2, 8, null);
                }
                this.f446058f.o();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uic/FinderPostRedPackCoverUIC$showRedPackCoverDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
