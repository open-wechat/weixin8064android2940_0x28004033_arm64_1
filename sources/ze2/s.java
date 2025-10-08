package ze2;

import java.util.Map;
import ph5.c1;
import ye2.p0;

/* loaded from: classes2.dex */
public final class s implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ u f444456a;

    public s(u uVar) {
        this.f444456a = uVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String str2;
        oh5.l[] lVarArr = new oh5.l[2];
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = this.f444456a.f444459e;
        if (eVar == null || (str2 = ((p0) eVar).f435181b) == null) {
            str2 = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", str2);
        lVarArr[1] = new oh5.l("comment_scene", 281);
        return c1.j(lVarArr);
    }
}
