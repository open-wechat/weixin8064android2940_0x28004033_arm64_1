package zz4;

import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.nf;
import com.tencent.mm.ui.chatting.viewitems.a0;
import hx4.f1;
import java.util.ArrayList;
import l73.i;

/* loaded from: classes7.dex */
public final class b implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f448478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f448479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f448480f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f448481g;

    public b(i8 i8Var, nx4.c cVar, a0 a0Var, MsgQuoteItem msgQuoteItem) {
        this.f448478d = i8Var;
        this.f448479e = cVar;
        this.f448480f = a0Var;
        this.f448481g = msgQuoteItem;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        long msgId;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            msgId = this.f448478d.getMsgId();
        } catch (Exception e16) {
            m2.n("MicroMsg.ChattingItemQuoteHelper", e16, "sourceTV long click Exception", new Object[0]);
        }
        if (!i.c()) {
            m2.j("MicroMsg.ChattingItemQuoteHelper", "sourceTV long click disable:%s", Long.valueOf(msgId));
            ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        m2.j("MicroMsg.ChattingItemQuoteHelper", "sourceTV long click msgId:%s", Long.valueOf(msgId));
        ((nf) ((f1) this.f448479e.f315255c.a(f1.class))).j0(view, new a(this.f448479e, this.f448480f, this.f448478d, msgId, this.f448481g));
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
