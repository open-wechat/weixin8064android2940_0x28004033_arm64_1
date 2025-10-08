package yf3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bg3.c f435600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(bg3.c cVar, ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var) {
        super(1);
        this.f435600d = cVar;
        this.f435601e = contactMoreInfoUI;
        this.f435602f = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MvvmList mvvmList;
        ArrayList galleryImagePathList = (ArrayList) obj;
        kotlin.jvm.internal.o.g(galleryImagePathList, "galleryImagePathList");
        bg3.c cVar = this.f435600d;
        cVar.getClass();
        cVar.f15689r = galleryImagePathList;
        ContactMoreInfoUI contactMoreInfoUI = this.f435601e;
        com.tencent.mm.storage.d3 d3Var = this.f435602f;
        cVar.f15690s = new e2(contactMoreInfoUI, d3Var);
        u70.k2 k2Var = (u70.k2) contactMoreInfoUI.component(u70.k2.class);
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        k2Var.I3(strH1, galleryImagePathList, new f2(cVar, contactMoreInfoUI), new g2(contactMoreInfoUI, cVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactMoreInfoUI", "submit desc image update:\n" + cVar, null);
        pb3.t0 t0Var = contactMoreInfoUI.f144936p;
        if (t0Var != null && (mvvmList = t0Var.H) != null) {
            MvvmList.z(mvvmList, cVar, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
