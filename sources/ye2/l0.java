package ye2;

import android.app.Activity;
import com.tencent.mm.autogen.events.FinderLongVideoShowLastExitFeedHintEvent;
import com.tencent.mm.ui.nk;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoShowLastExitFeedHintEvent f435164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(p0 p0Var, FinderLongVideoShowLastExitFeedHintEvent finderLongVideoShowLastExitFeedHintEvent) {
        super(0);
        this.f435163d = p0Var;
        this.f435164e = finderLongVideoShowLastExitFeedHintEvent;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = this.f435163d;
        if (!p0Var.f435180a.isFinishing()) {
            Activity activity = p0Var.f435180a;
            if (!activity.isDestroyed()) {
                int iA = nk.a(activity) + nk.i(activity, -1) + is4.a.b(activity, 24);
                int iB = is4.a.B(activity);
                FinderLongVideoShowLastExitFeedHintEvent finderLongVideoShowLastExitFeedHintEvent = this.f435164e;
                ef2.b bVar = new ef2.b(activity, new j0(p0Var, finderLongVideoShowLastExitFeedHintEvent, finderLongVideoShowLastExitFeedHintEvent.f51648g.f213023b));
                bVar.e(iB / 2, iA);
                p0Var.f435204y = bVar;
                bVar.show();
                ah0.v.T(3000L, new k0(p0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
