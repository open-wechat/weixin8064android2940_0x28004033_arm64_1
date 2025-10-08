package ye2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;

/* loaded from: classes2.dex */
public final class c0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f435118a;

    /* renamed from: b */
    public final /* synthetic */ p0 f435119b;

    public c0(c75.s0 s0Var, p0 p0Var) {
        this.f435118a = s0Var;
        this.f435119b = p0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        c75.s0 s0Var = this.f435118a;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        TextView textView = (TextView) s0Var.n(R.id.qoi);
        boolean z16 = false;
        if (textView != null && textView.getVisibility() == 0) {
            z16 = true;
        }
        return ph5.c1.j(new oh5.l("finder_context_id", this.f435119b.f435181b), new oh5.l("comment_scene", 281), new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new oh5.l("session_buffer", baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer()), new oh5.l("show_word", z16 ? textView != null ? textView.getText() : null : ""));
    }
}
