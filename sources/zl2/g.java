package zl2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.finder.FinderDataService;

/* loaded from: classes9.dex */
public final class g implements FinderDataService.reportMsgReadCGICallback {

    /* renamed from: a */
    public final /* synthetic */ j f446072a;

    /* renamed from: b */
    public final /* synthetic */ e f446073b;

    /* renamed from: c */
    public final /* synthetic */ int f446074c;

    /* renamed from: d */
    public final /* synthetic */ String f446075d;

    /* renamed from: e */
    public final /* synthetic */ String f446076e;

    public g(j jVar, e eVar, int i16, String str, String str2) {
        this.f446072a = jVar;
        this.f446073b = eVar;
        this.f446074c = i16;
        this.f446075d = str;
        this.f446076e = str2;
    }

    @Override // com.tencent.wechat.aff.finder.FinderDataService.reportMsgReadCGICallback
    public final void complete(boolean z16) {
        j jVar = this.f446072a;
        m2.j(jVar.f446088d, jVar.hashCode() + ' ' + this.f446073b + " reportMsgReadCGI complete unreadCount=" + this.f446074c + " username=" + this.f446075d + ",sessionId=" + this.f446076e, null);
        jVar.E3();
    }
}
