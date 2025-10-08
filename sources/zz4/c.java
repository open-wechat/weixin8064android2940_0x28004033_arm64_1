package zz4;

import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.g0;
import com.tencent.mm.ui.chatting.viewitems.wd;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f448482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f448483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f448484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f448485g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f448486h;

    public c(i8 i8Var, MsgQuoteItem msgQuoteItem, nx4.c cVar, g0 g0Var, a0 a0Var) {
        this.f448482d = i8Var;
        this.f448483e = msgQuoteItem;
        this.f448484f = cVar;
        this.f448485g = g0Var;
        this.f448486h = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        i8 i8Var = this.f448482d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            m2.j("MicroMsg.ChattingItemQuoteHelper", "sourceTV click msgId:%s", Long.valueOf(msgId));
            wd.d(this.f448484f, this.f448485g, this.f448486h, view, msgId, strV0, this.f448483e);
        } catch (Exception e16) {
            m2.e("MicroMsg.ChattingItemQuoteHelper", "sourceTV click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
