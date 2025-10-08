package yf3;

import java.util.List;

/* loaded from: classes7.dex */
public class v0 implements es2.x {

    /* renamed from: d */
    public final /* synthetic */ w0 f436011d;

    public v0(w0 w0Var) {
        this.f436011d = w0Var;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        int i16 = uVar.f233128c;
        w0 w0Var = this.f436011d;
        if (i16 == 0) {
            List list = uVar.f233130e;
            w0Var.f436038p = list;
            com.tencent.mm.ui.contact.m4 m4Var = w0Var.f194091i;
            if (m4Var != null) {
                m4Var.d4(uVar.f233126a.f233111c, list.size(), true);
            }
        }
        w0Var.h();
        w0Var.notifyDataSetChanged();
    }
}
