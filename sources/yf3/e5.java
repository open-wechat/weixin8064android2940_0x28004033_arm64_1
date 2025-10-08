package yf3;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class e5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h5 f435511d;

    public e5(h5 h5Var) {
        this.f435511d = h5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h5 h5Var = this.f435511d;
        h5Var.f435612n = false;
        Context context = h5Var.f435605d;
        h5Var.f435611m = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, new f5(h5Var));
        nt0.g9.h("fmessage", new g5(h5Var));
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.L("fmessage", 15);
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("fmessage");
    }
}
