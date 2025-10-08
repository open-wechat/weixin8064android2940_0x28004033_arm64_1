package zl2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.finder.FinderDataService;

/* loaded from: classes9.dex */
public final class c implements FinderDataService.reportMsgReadCGICallback {

    /* renamed from: a */
    public final /* synthetic */ d f446051a;

    public c(d dVar) {
        this.f446051a = dVar;
    }

    @Override // com.tencent.wechat.aff.finder.FinderDataService.reportMsgReadCGICallback
    public final void complete(boolean z16) {
        StringBuilder sb6 = new StringBuilder();
        d dVar = this.f446051a;
        sb6.append(dVar.hashCode());
        sb6.append(" report task reportMsgReadCGI complete username=");
        sb6.append(dVar.f446055e);
        sb6.append(",sessionId=");
        sb6.append(dVar.f446054d);
        m2.j(d05.o.TAG, sb6.toString(), null);
    }
}
