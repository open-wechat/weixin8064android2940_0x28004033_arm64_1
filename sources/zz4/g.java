package zz4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.z8;
import kotlin.jvm.internal.o;
import l73.i;
import nt0.s9;
import sn0.f0;
import sn0.g0;
import v55.s0;

/* loaded from: classes7.dex */
public abstract class g {
    public static final void a(View quoteViewInstance, boolean z16, boolean z17) {
        o.g(quoteViewInstance, "quoteViewInstance");
        View viewFindViewById = quoteViewInstance.findViewById(R.id.tqd);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (z16) {
                marginLayoutParams.leftMargin = z17 ? is4.a.b(viewFindViewById.getContext(), 5) : 0;
                marginLayoutParams.rightMargin = z17 ? 0 : is4.a.b(viewFindViewById.getContext(), 5);
            } else {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
            }
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
    }

    public static final MsgQuoteItem b(z8 z8Var) {
        o.g(z8Var, "<this>");
        MsgQuoteItem msgQuoteItem = new MsgQuoteItem();
        i8 i8Var = z8Var.f184827a;
        msgQuoteItem.f140682e = i8Var.P0();
        String strS = s9.s(i8Var.G);
        if (strS == null) {
            strS = "";
        }
        msgQuoteItem.f140690p = strS;
        String strV0 = i8Var.V0();
        if (strV0 == null) {
            strV0 = "";
        }
        msgQuoteItem.f140683f = strV0;
        msgQuoteItem.f140691q = i8Var.getCreateTime() / 1000;
        msgQuoteItem.f140692r = z8Var.f184828b;
        if (msgQuoteItem.f140682e != 0) {
            f0 f0Var = g0.U0;
            String strV02 = i8Var.V0();
            if (strV02 == null) {
                strV02 = "";
            }
            i8 i8VarL = f0Var.l(strV02, i8Var.P0());
            if (i8VarL != null) {
                msgQuoteItem.f140681d = i8VarL.getType();
                String strC = s0.c(i8VarL);
                msgQuoteItem.f140684g = strC != null ? strC : "";
                msgQuoteItem.f140685h = i.e(i8VarL, false);
                msgQuoteItem.f140687m = i8VarL.X1();
            }
        }
        return msgQuoteItem;
    }

    public static final MsgQuoteItem c(uy4.b bVar, String talker) {
        i8 i8VarL;
        o.g(bVar, "<this>");
        o.g(talker, "talker");
        MsgQuoteItem msgQuoteItem = new MsgQuoteItem();
        wn4.g gVarK = bVar.k();
        if (gVarK != null) {
            msgQuoteItem.f140682e = gVarK.o();
            msgQuoteItem.f140690p = gVarK.m();
            msgQuoteItem.f140691q = gVarK.getCreateTime();
            msgQuoteItem.f140686i = gVarK.getSignature();
            msgQuoteItem.f140683f = talker;
            if (gVarK.o() != 0 && (i8VarL = g0.U0.l(talker, gVarK.o())) != null) {
                msgQuoteItem.f140681d = i8VarL.getType();
                String strC = s0.c(i8VarL);
                if (strC == null) {
                    strC = "";
                }
                msgQuoteItem.f140684g = strC;
                msgQuoteItem.f140685h = i.e(i8VarL, false);
                msgQuoteItem.f140687m = i8VarL.X1();
            }
            msgQuoteItem.f140692r = gVarK.k();
        }
        return msgQuoteItem;
    }
}
