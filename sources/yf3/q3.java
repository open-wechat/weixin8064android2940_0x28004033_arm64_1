package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.util.List;

/* loaded from: classes.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435841e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(ContactMoreInfoUI contactMoreInfoUI, bg3.c cVar) {
        super(1);
        this.f435840d = contactMoreInfoUI;
        this.f435841e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List recommendList = (List) obj;
        kotlin.jvm.internal.o.g(recommendList, "recommendList");
        ContactMoreInfoUI contactMoreInfoUI = this.f435840d;
        kotlinx.coroutines.l.d(us4.m.b(contactMoreInfoUI), null, null, new p3(recommendList, contactMoreInfoUI, this.f435841e, null), 3, null);
        return oh5.f0.f319900a;
    }
}
