package yf3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.ui.nk;
import is4.a;

/* loaded from: classes7.dex */
public class t7 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ z7 f435962d;

    /* renamed from: e */
    public final /* synthetic */ NormalProfileHeaderPreference f435963e;

    public t7(NormalProfileHeaderPreference normalProfileHeaderPreference, z7 z7Var) {
        this.f435963e = normalProfileHeaderPreference;
        this.f435962d = z7Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws Resources.NotFoundException {
        int i16;
        z7 z7Var = this.f435962d;
        z7Var.A.getViewTreeObserver().removeOnPreDrawListener(this);
        int[] iArr = new int[2];
        z7Var.A.getLocationOnScreen(iArr);
        int i17 = iArr[1];
        NormalProfileHeaderPreference normalProfileHeaderPreference = this.f435963e;
        int iH = nk.h(normalProfileHeaderPreference.f186180d);
        int iF = a.f(normalProfileHeaderPreference.f186180d, R.dimen.a8h);
        Context context = normalProfileHeaderPreference.f186180d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ob3.l lVar = (ob3.l) zVar.a((AppCompatActivity) context).e(ob3.l.class);
        if (lVar != null ? lVar.f317681d : false) {
            iF = a.f(normalProfileHeaderPreference.f186180d, R.dimen.cn);
        } else if (normalProfileHeaderPreference.T) {
            iF = a.f(normalProfileHeaderPreference.f186180d, R.dimen.a8f);
        } else if (iH > 0 && (i16 = normalProfileHeaderPreference.V) > 0) {
            iF = a.f(normalProfileHeaderPreference.f186180d, R.dimen.cn) + i16;
        }
        if ((i17 == 0 && !normalProfileHeaderPreference.T) || (normalProfileHeaderPreference.W && normalProfileHeaderPreference.U)) {
            iF += iH;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalProfileHeaderPreference", "actionBarHeight=%s ,statusBarHeight=%s , rootTop:%s, paddingTopToSet:%s,curPaddingTop:%s", Integer.valueOf(normalProfileHeaderPreference.V), Integer.valueOf(iH), Integer.valueOf(i17), Integer.valueOf(iF), Integer.valueOf(z7Var.A.getPaddingTop()));
        if (iF == z7Var.A.getPaddingTop()) {
            return true;
        }
        View view = z7Var.A;
        view.setPadding(view.getPaddingLeft(), iF, z7Var.A.getPaddingRight(), z7Var.A.getPaddingBottom());
        return false;
    }
}
