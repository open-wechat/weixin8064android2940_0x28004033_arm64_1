package ze2;

import ah0.v;
import java.util.Map;
import ph5.c1;
import ye2.p0;

/* loaded from: classes2.dex */
public final class p implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ r f444449a;

    /* renamed from: b */
    public final /* synthetic */ af2.c f444450b;

    public p(r rVar, af2.c cVar) {
        this.f444449a = rVar;
        this.f444450b = cVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String str2;
        oh5.l[] lVarArr = new oh5.l[4];
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444449a.f444455e;
        if (eVar == null || (str2 = ((p0) eVar).f435181b) == null) {
            str2 = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", str2);
        lVarArr[1] = new oh5.l("comment_scene", 281);
        af2.c cVar = this.f444450b;
        lVarArr[2] = new oh5.l("feed_id", v.t(cVar.getItemId()));
        lVarArr[3] = new oh5.l("session_buffer", cVar.getFeedObject().getFeedObject().getSessionBuffer());
        return c1.j(lVarArr);
    }
}
