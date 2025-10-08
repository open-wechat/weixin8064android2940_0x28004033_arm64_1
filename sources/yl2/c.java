package yl2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import nt0.w1;
import pp2.i;
import rn0.q;
import wq4.sm2;
import wq4.um2;

/* loaded from: classes7.dex */
public final class c extends l44.c {
    public static final void l(c cVar, l44.a aVar, um2 um2Var) {
        cVar.getClass();
        Context context = aVar.f295740g.getContext();
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", v.Y(um2Var.getString(0)));
        intent.putExtra("feed_object_nonceId", um2Var.getString(8));
        intent.putExtra("key_need_related_list", false);
        intent.putExtra("key_comment_scene", 25);
        if (um2Var.getInteger(5) == 11111) {
            intent.putExtra("business_type", 1);
        }
        j0 j0Var = (j0) n0.c(j0.class);
        o.d(context);
        j0Var.Je(context, intent, false);
    }

    @Override // l44.c
    public String b(Context context) {
        o.g(context, "context");
        String string = context.getString(R.string.f8e);
        o.f(string, "getString(...)");
        return string;
    }

    @Override // l44.c
    public void f(Context context, l44.b state, l44.a aVar) {
        String str;
        q qVarU;
        o.g(context, "context");
        o.g(state, "state");
        if (aVar == null) {
            return;
        }
        tn0.e eVar = (tn0.e) aVar.f295734a.x(tn0.e.class);
        boolean zEquals = w1.s().equals(aVar.f295739f);
        if (eVar != null) {
            Map mapC = da.c(eVar.f365978e, "content", null);
            if (mapC == null || (str = (String) mapC.get(".content")) == null || (qVarU = q.u(str)) == null) {
                return;
            }
            i iVar = (i) qVarU.x(i.class);
            um2 um2Var = iVar != null ? iVar.f329481b : null;
            m2.j("FinderAuthorizationFiller", "onFill, state:" + state + ", isWard:" + zEquals + ", piece.referMsg:" + eVar.f365978e, null);
            if (zEquals) {
                Context context2 = aVar.f295740g.getContext();
                int iOrdinal = state.ordinal();
                if (iOrdinal == 0) {
                    aVar.f295741h.setText(context2.getResources().getString(R.string.f7e));
                    n(aVar, um2Var, false);
                    return;
                }
                if (iOrdinal == 1) {
                    aVar.f295741h.setText(context2.getResources().getString(R.string.f76));
                    n(aVar, um2Var, false);
                    return;
                } else if (iOrdinal == 2) {
                    aVar.f295741h.setText(context2.getResources().getString(R.string.f7a));
                    n(aVar, um2Var, true);
                    return;
                } else {
                    if (iOrdinal != 3) {
                        return;
                    }
                    aVar.f295741h.setText(context2.getResources().getString(R.string.f79));
                    n(aVar, um2Var, false);
                    return;
                }
            }
            Context context3 = aVar.f295740g.getContext();
            int iOrdinal2 = state.ordinal();
            if (iOrdinal2 == 0) {
                aVar.f295740g.setText(context3.getResources().getString(R.string.f7d));
                aVar.f295741h.setText(context3.getResources().getString(R.string.f7c));
            } else if (iOrdinal2 == 1) {
                aVar.f295741h.setText(context3.getResources().getString(R.string.f76));
            } else if (iOrdinal2 == 2) {
                aVar.f295741h.setText(context3.getResources().getString(R.string.f7_));
            } else if (iOrdinal2 == 3) {
                aVar.f295741h.setText(context3.getResources().getString(R.string.f78));
            }
            if (um2Var != null) {
                LinkedList list = um2Var.getList(7);
                if (list != null) {
                    LinkedList linkedList = list.isEmpty() ^ true ? list : null;
                    if (linkedList != null) {
                        Object first = linkedList.getFirst();
                        o.f(first, "getFirst(...)");
                        vu0.a.b().g(((sm2) first).getString(2), aVar.f295743j);
                    }
                }
                aVar.f295745l.setText(um2Var.getString(4));
                aVar.f295742i.setOnClickListener(new a(this, aVar, um2Var));
                aVar.f295744k.setVisibility(0);
            }
        }
    }

    public final void n(l44.a aVar, um2 um2Var, boolean z16) {
        if (um2Var != null) {
            LinkedList list = um2Var.getList(7);
            if (list != null) {
                if (!(!list.isEmpty())) {
                    list = null;
                }
                if (list != null) {
                    Object first = list.getFirst();
                    o.f(first, "getFirst(...)");
                    vu0.a.b().g(((sm2) first).getString(2), aVar.f295743j);
                }
            }
            aVar.f295745l.setText(um2Var.getString(4));
            aVar.f295744k.setVisibility(0);
            if (z16) {
                aVar.f295742i.setOnClickListener(new b(this, aVar, um2Var));
            }
        }
    }
}
