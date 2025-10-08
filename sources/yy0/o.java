package yy0;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class o extends g {
    @Override // yy0.g
    public boolean a(r1 r1Var) {
        Activity activity = this.f440414e;
        tw4.e1.z(activity, r1Var.f440482c, "", activity.getString(R.string.f46912bb1), this.f440414e.getString(R.string.baz), new n(this, activity), null);
        return true;
    }

    @Override // yy0.g
    public boolean b(r1 r1Var) {
        co.a.makeText(this.f440414e, r1Var.f440482c, 0).show();
        return true;
    }

    @Override // yy0.g
    public boolean c(r1 r1Var) {
        co.a.makeText(this.f440414e, r1Var.f440482c, 0).show();
        return true;
    }

    @Override // yy0.g
    public boolean d(r1 r1Var) {
        co.a.makeText(this.f440414e, r1Var.f440482c, 0).show();
        return true;
    }

    @Override // yy0.g
    public boolean e(r1 r1Var) {
        Activity activity = this.f440414e;
        tw4.e1.z(activity, r1Var.f440482c, "", activity.getString(R.string.f46912bb1), this.f440414e.getString(R.string.baz), new m(this, r1Var, activity), null);
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.ErrorConfirmProcessor", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
    }
}
