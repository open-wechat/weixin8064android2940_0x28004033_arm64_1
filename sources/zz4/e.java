package zz4;

import android.content.res.Resources;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.g0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f448488d;

    /* renamed from: e */
    public final /* synthetic */ i8 f448489e;

    /* renamed from: f */
    public final /* synthetic */ String f448490f;

    /* renamed from: g */
    public final /* synthetic */ a0 f448491g;

    /* renamed from: h */
    public final /* synthetic */ uy4.b f448492h;

    /* renamed from: i */
    public final /* synthetic */ MsgQuoteItem f448493i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(nx4.c cVar, i8 i8Var, String str, a0 a0Var, uy4.b bVar, MsgQuoteItem msgQuoteItem) {
        super(1);
        this.f448488d = cVar;
        this.f448489e = i8Var;
        this.f448490f = str;
        this.f448491g = a0Var;
        this.f448492h = bVar;
        this.f448493i = msgQuoteItem;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        g0 holder = (g0) obj;
        o.g(holder, "holder");
        f.f448494a.a(this.f448488d, this.f448489e, this.f448490f, holder, this.f448491g, this.f448492h, this.f448493i);
        return f0.f319900a;
    }
}
