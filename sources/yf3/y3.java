package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class y3 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f436091d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f436092e;

    /* renamed from: f */
    public final /* synthetic */ bg3.c f436093f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(ContactMoreInfoUI contactMoreInfoUI, di5.p pVar, bg3.c cVar) {
        super(0);
        this.f436091d = contactMoreInfoUI;
        this.f436092e = pVar;
        this.f436093f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.storage.d3 d3Var = this.f436091d.f144930g;
        if (d3Var != null) {
            this.f436092e.invoke(this.f436093f, d3Var);
        }
        return oh5.f0.f319900a;
    }
}
