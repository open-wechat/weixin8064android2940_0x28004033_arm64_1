package yy;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;
import kotlin.Result;
import kotlinx.coroutines.q;
import p53.s1;
import ph5.n0;
import wq4.ln2;

/* loaded from: classes.dex */
public final class h implements qc {

    /* renamed from: d */
    public final /* synthetic */ ln2 f440354d;

    /* renamed from: e */
    public final /* synthetic */ String f440355e;

    /* renamed from: f */
    public final /* synthetic */ String f440356f;

    /* renamed from: g */
    public final /* synthetic */ q f440357g;

    public h(ln2 ln2Var, String str, String str2, q qVar) {
        this.f440354d = ln2Var;
        this.f440355e = str;
        this.f440356f = str2;
        this.f440357g = qVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        q qVar = this.f440357g;
        ln2 ln2Var = this.f440354d;
        if (i17 != -1) {
            m2.j("EcsShareShopWindow", "share showWindow " + ln2Var.getString(0) + " cancel", null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, "")));
            return;
        }
        m2.j("EcsShareShopWindow", "share showWindow " + ln2Var.getString(0) + " to " + stringArrayListExtra, null);
        String str = this.f440355e;
        if (!(str == null || str.length() == 0)) {
            String str2 = this.f440356f;
            if (!(str2 == null || str2.length() == 0)) {
                ((u5) s1.a()).ma(str, str2);
            }
        }
        Result.Companion companion2 = Result.INSTANCE;
        Boolean bool = Boolean.TRUE;
        String str3 = (String) n0.X(stringArrayListExtra);
        qVar.resumeWith(Result.m311constructorimpl(new oh5.l(bool, str3 != null ? str3 : "")));
    }
}
