package z95;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.text.DecimalFormat;
import java.text.ParseException;
import nt0.w1;
import tw4.e1;

/* loaded from: classes10.dex */
public class u implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f442984a;

    /* renamed from: b */
    public final /* synthetic */ v f442985b;

    public u(v vVar, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f442985b = vVar;
        this.f442984a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) throws ParseException {
        com.tencent.mm.ui.widget.picker.o oVar = this.f442984a;
        oVar.b();
        if (z16) {
            String strA = oVar.a();
            if (x8.K0(strA)) {
                return;
            }
            String[] strArrSplit = strA.split("-");
            if (strArrSplit.length < 2) {
                return;
            }
            int iD1 = x8.D1(strArrSplit[0], 0);
            int iD12 = x8.D1(strArrSplit[1], 0) - 1;
            v vVar = this.f442985b;
            vVar.f442986d = iD12;
            int i19 = vVar.f442986d;
            if (iD1 >= 0 || vVar.f442986d >= 0) {
                DecimalFormat decimalFormat = new DecimalFormat("00");
                if (w1.J()) {
                    vVar.f442988f.setTag(decimalFormat.format(vVar.f442986d + 1) + iD1);
                } else {
                    vVar.f442988f.setTag(decimalFormat.format(iD1).substring(2) + decimalFormat.format(vVar.f442986d + 1));
                }
                vVar.f442988f.setText(decimalFormat.format(vVar.f442986d + 1) + decimalFormat.format(iD1).substring(2));
            } else {
                MMActivity mMActivity = vVar.f442987e;
                e1.r(mMActivity, mMActivity.getString(R.string.kli), null);
            }
            if (vVar.f442988f.getInputValidChangeListener() != null) {
                vVar.f442988f.getInputValidChangeListener().onInputValidChange(vVar.f442988f.n());
            }
        }
    }
}
