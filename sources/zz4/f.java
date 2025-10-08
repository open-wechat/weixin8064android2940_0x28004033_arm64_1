package zz4;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.adapter.k;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.ae;
import com.tencent.mm.ui.chatting.viewitems.g0;
import com.tencent.mm.ui.chatting.viewitems.wd;
import hx4.w;
import java.util.Objects;
import kotlin.jvm.internal.o;
import l73.i;
import l73.l;
import mv0.r0;
import nt0.n8;
import x90.x;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: a */
    public static final f f448494a = new f();

    public final void a(nx4.c ui6, i8 msg, String str, g0 holder, a0 chattingItem, uy4.b bVar, MsgQuoteItem msgQuoteItem) throws Resources.NotFoundException {
        int color;
        int i16;
        o.g(ui6, "ui");
        o.g(msg, "msg");
        o.g(holder, "holder");
        o.g(chattingItem, "chattingItem");
        if (bVar == null || msgQuoteItem == null) {
            StringBuilder sb6 = new StringBuilder("fillingReferMsgWithHolder failed because ");
            sb6.append(bVar == null ? "viewmodel is null" : "");
            sb6.append(',');
            sb6.append(msgQuoteItem == null ? "quoteItem is null" : "");
            m2.s("MicroMsg.ChattingItemQuoteHelper", sb6.toString(), null);
            return;
        }
        if (bVar.k() != null) {
            i8 i8VarA = wd.a(wd.b(ui6.B(), ui6.v(), msg.getMsgId(), msg.V0(), msgQuoteItem, bVar.f376948r.f376937d), msgQuoteItem);
            l lVarC = ae.c(ui6, is4.a.h(ui6.g(), R.dimen.b3), msg, i8VarA, msgQuoteItem);
            x xVar = (x) n0.c(x.class);
            Activity activityG = ui6.g();
            ((w90.e) xVar).getClass();
            CharSequence charSequence = lVarC.f296432b;
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(activityG, charSequence);
            wn4.d dVarB = ae.b(msgQuoteItem.f140692r, i8VarA, ui6.g());
            if (dVarB != null) {
                bVar.f376939f = m55.c.a(new SpannableStringBuilder(spannableStringI), lVarC.f296433c, dVarB.f394024a, dVarB.f394025b, new d(spannableStringI));
            } else {
                bVar.f376939f = spannableStringI;
            }
            bVar.f376938e = i8VarA;
            bVar.f376940g = msgQuoteItem;
            if (m2.k()) {
                spannableStringI.length();
                Objects.toString(charSequence);
            }
            mv0.a aVarE0 = r0.aa().e0(ui6.v());
            Object objL = n8.b().q().l(12311, -2);
            o.e(objL, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objL).intValue();
            boolean z16 = ((k) ((w) ui6.f315255c.a(w.class))).R;
            if ((aVarE0 == null || aVarE0.f307163b == -2) && (aVarE0 != null || iIntValue == -2)) {
                if (z16) {
                    color = ui6.g().getResources().getColor(R.color.BW_0_Alpha_0_2);
                    i16 = R.drawable.apu;
                } else {
                    color = ui6.g().getResources().getColor(R.color.ji);
                    i16 = R.drawable.apt;
                }
            } else if (z16) {
                color = ui6.g().getResources().getColor(R.color.ji);
                i16 = R.drawable.apw;
            } else {
                color = ui6.g().getResources().getColor(R.color.a0b);
                i16 = R.drawable.apv;
            }
            bVar.f376941h = Integer.valueOf(color);
            bVar.f376942i = Integer.valueOf(i16);
            bVar.f376943m = lVarC.f296431a;
            bVar.f376944n = charSequence;
            bVar.f376947q = i.o(i8VarA);
            bVar.f376945o = new b(msg, ui6, chattingItem, msgQuoteItem);
            bVar.f376946p = new c(msg, msgQuoteItem, ui6, holder, chattingItem);
        }
        holder.getQuoteView().b(bVar);
    }
}
