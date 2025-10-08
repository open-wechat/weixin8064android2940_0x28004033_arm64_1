package yy;

import android.content.Intent;
import b45.u5;
import i40.x;
import java.util.ArrayList;
import kotlin.Result;
import kotlinx.coroutines.q;
import p53.s1;
import ph5.n0;

/* loaded from: classes.dex */
public final class i implements x {

    /* renamed from: a */
    public final /* synthetic */ String f440358a;

    /* renamed from: b */
    public final /* synthetic */ String f440359b;

    /* renamed from: c */
    public final /* synthetic */ q f440360c;

    public i(String str, String str2, q qVar) {
        this.f440358a = str;
        this.f440359b = str2;
        this.f440360c = qVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) {
        q qVar = this.f440360c;
        if (i17 != -1 || i16 != 1015) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, "")));
            return;
        }
        boolean z16 = true;
        String str = this.f440358a;
        if (str == null || str.length() == 0) {
            return;
        }
        String str2 = this.f440359b;
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>(0);
        }
        ((u5) s1.a()).ma(str, str2);
        Result.Companion companion2 = Result.INSTANCE;
        Boolean bool = Boolean.TRUE;
        String str3 = (String) n0.X(stringArrayListExtra);
        qVar.resumeWith(Result.m311constructorimpl(new oh5.l(bool, str3 != null ? str3 : "")));
    }
}
