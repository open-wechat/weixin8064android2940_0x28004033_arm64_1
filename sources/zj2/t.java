package zj2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import ph5.p0;
import pp2.f5;
import wq4.dz3;
import wq4.uz1;
import zd2.x0;

/* loaded from: classes3.dex */
public final class t extends c2 {

    /* renamed from: d */
    public final /* synthetic */ x f445269d;

    public t(x xVar) {
        this.f445269d = xVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return v().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        s holder = (s) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        dz3 fragment = (dz3) v().get(i16);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        int integer = fragment.getInteger(0);
        xi0.l lVar = xi0.m.f423963a;
        holder.f445265f.setText(integer >= 3600 ? xi0.l.a(lVar, integer, ":", true, false, false, 24, null) : xi0.l.a(lVar, integer, ":", false, false, false, 24, null));
        holder.f445267h.setText(fragment.getString(1));
        holder.f445266g.setOnClickListener(new p(holder.f445268i.f445269d, fragment));
        gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(fragment.getString(2), f40.f119622f));
        cVarA.f247285d = new r(holder);
        cVarA.f();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.d_i, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new s(this, viewInflate);
    }

    public final List v() {
        LinkedList list;
        x xVar = this.f445269d;
        uz1 uz1Var = (uz1) ((x0) xVar.business(x0.class)).f444317q.getCustom(44);
        if (uz1Var == null || (list = uz1Var.getList(7)) == null) {
            return p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((dz3) obj).getInteger(0) <= ((dk2.j) xVar.business(dk2.j.class)).F3()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
