package zz4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.wd;
import java.util.ArrayList;
import lw.l0;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f448473d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448474e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f448475f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f448476g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f448477h;

    public a(nx4.c cVar, a0 a0Var, i8 i8Var, long j16, MsgQuoteItem msgQuoteItem) {
        this.f448473d = cVar;
        this.f448474e = a0Var;
        this.f448475f = i8Var;
        this.f448476g = j16;
        this.f448477h = msgQuoteItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$1$onLongClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nx4.c cVar = this.f448473d;
        a0 a0Var = this.f448474e;
        i8 i8Var = this.f448475f;
        a0Var.getClass();
        wd.e(cVar, a0Var, i8Var, null, this.f448476g, this.f448475f.V0(), this.f448477h, l0.f301144d);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/quote/ChattingItemQuoteHelper$fillingReferMsgWithHolder$1$onLongClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
