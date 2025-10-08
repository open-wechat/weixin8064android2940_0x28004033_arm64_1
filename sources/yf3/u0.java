package yf3;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class u0 extends com.tencent.mm.ui.contact.z4 implements es2.x {

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.storage.d3 f435977n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f435978o;

    /* renamed from: p, reason: collision with root package name */
    public List f435979p;

    public u0(com.tencent.mm.ui.contact.k4 k4Var, int i16, com.tencent.mm.storage.d3 d3Var) {
        super(k4Var, (List) new ArrayList(), true, false, i16);
        this.f435978o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f435977n = d3Var;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        if (uVar.f233128c == 0) {
            this.f435979p = uVar.f233130e;
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f435979p;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.r rVar = new com.tencent.mm.ui.contact.item.r(i16, this.f435977n);
        rVar.f(((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(((fs2.w) this.f435979p.get(i16)).f233145e, true));
        return rVar;
    }
}
