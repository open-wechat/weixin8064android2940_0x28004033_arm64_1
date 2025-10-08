package yf3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class i4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ b5 f435635d;

    public i4(b5 b5Var) {
        this.f435635d = b5Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        b5 b5Var = this.f435635d;
        if (itemId == 1) {
            String strH1 = b5Var.f435397f.h1();
            Intent intent = new Intent();
            intent.putExtra("Select_Talker_Name", b5Var.f435397f.h1());
            intent.putExtra("Select_block_List", strH1);
            intent.putExtra("Select_Send_Card", true);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("mutil_select_is_ret", true);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
            MMActivity mMActivity = b5Var.f435395d;
            intent.setClass(mMActivity, SelectConversationUI.class);
            mMActivity.startActivityForResult(intent, 1);
            return;
        }
        if (itemId == 2) {
            b5Var.f435395d.getString(R.string.fc7, b5Var.f435397f.l2());
            MMActivity mMActivity2 = b5Var.f435395d;
            tw4.e1.z(mMActivity2, mMActivity2.getString(R.string.bbw), "", mMActivity2.getString(R.string.bbv), mMActivity2.getString(R.string.sg), new h4(this), null);
            return;
        }
        if (itemId == 3) {
            b5Var.i();
            return;
        }
        if (itemId != 4) {
            if (itemId != 5) {
                return;
            }
            b5Var.f435397f.getClass();
            qi1.c.j(b5Var.f435395d, b5Var.f435397f.h1());
            com.tencent.mm.sdk.platformtools.x3.i(new o4(b5Var), 1000L);
            return;
        }
        b5Var.getClass();
        vj.r6 r6Var = (vj.r6) bv4.n0.c(vj.r6.class);
        vj.o oVar = b5Var.f435398g;
        MMActivity mMActivity3 = b5Var.f435395d;
        com.tencent.mm.storage.d3 d3Var = b5Var.f435397f;
        j4 j4Var = new j4(b5Var);
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.b(oVar, mMActivity3, d3Var, true, j4Var, 0);
    }
}
