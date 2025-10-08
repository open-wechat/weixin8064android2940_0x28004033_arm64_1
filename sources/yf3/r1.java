package yf3;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;
import tq1.a;

/* loaded from: classes.dex */
public final class r1 implements a {

    /* renamed from: a */
    public final /* synthetic */ v1 f435885a;

    /* renamed from: b */
    public final /* synthetic */ String f435886b;

    /* renamed from: c */
    public final /* synthetic */ int f435887c;

    public r1(v1 v1Var, String str, int i16) {
        this.f435885a = v1Var;
        this.f435886b = str;
        this.f435887c = i16;
    }

    @Override // tq1.a
    public final Map b(String str) {
        v1 v1Var = this.f435885a;
        AppCompatActivity activity = v1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ph5.c1.j(new oh5.l("friend_request_id", (String) ((oh5.n) ((ud) d05.z.f207384a.a(activity).a(ud.class)).f436001n).getValue()), new oh5.l("note_sid", (String) ((oh5.n) v1Var.f436013e).getValue()), new oh5.l("add_username", this.f435886b), new oh5.l("contact_enter_scene", Integer.valueOf(this.f435887c)));
    }
}
