package yb4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class w implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f433669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f433670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f433671f;

    public w(i1 i1Var, Context context, String str) {
        this.f433669d = i1Var;
        this.f433670e = context;
        this.f433671f = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f433669d.o(null);
        g4Var.clear();
        g4Var.d(0, this.f433670e.getResources().getColor(R.color.f35373ac), this.f433671f);
    }
}
