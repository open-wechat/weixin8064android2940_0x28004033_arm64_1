package yf3;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class h4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f435604d;

    public h4(i4 i4Var) {
        this.f435604d = i4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        b5 b5Var = this.f435604d.f435635d;
        String strH1 = b5Var.f435397f.h1();
        com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(strH1);
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.m(strH1, i8VarR7.P0()));
        b5Var.I = false;
        MMActivity mMActivity = b5Var.f435395d;
        b5Var.H = tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.f46576zq), true, true, new p4(b5Var));
        nt0.g9.h(strH1, new q4(b5Var));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L(strH1, 15);
    }
}
