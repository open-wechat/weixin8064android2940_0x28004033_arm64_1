package yy;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import ph5.n0;
import wq4.vi2;

/* loaded from: classes.dex */
public final class b implements qc {

    /* renamed from: d */
    public final /* synthetic */ vi2 f440339d;

    /* renamed from: e */
    public final /* synthetic */ us4.n f440340e;

    public b(vi2 vi2Var, us4.n nVar) {
        this.f440339d = vi2Var;
        this.f440340e = nVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        us4.n nVar = this.f440340e;
        vi2 vi2Var = this.f440339d;
        if (i17 != -1) {
            m2.j("Finder.FinderShareManager", "share finderObject " + vi2Var.getString(7) + " cancel", null);
            nVar.a(new oh5.l(Boolean.FALSE, ""));
            return;
        }
        m2.j("Finder.FinderShareManager", "share finderObject " + vi2Var.getString(7) + " to " + stringArrayListExtra, null);
        Boolean bool = Boolean.TRUE;
        String str = (String) n0.X(stringArrayListExtra);
        nVar.a(new oh5.l(bool, str != null ? str : ""));
    }
}
