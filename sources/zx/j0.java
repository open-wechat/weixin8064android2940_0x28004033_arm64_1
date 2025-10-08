package zx;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserTicket;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import ox.y1;

/* loaded from: classes.dex */
public final class j0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f447833a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f447834b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f447835c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f447836d;

    public j0(int i16, y1 y1Var, String str, Context context) {
        this.f447833a = i16;
        this.f447834b = y1Var;
        this.f447835c = str;
        this.f447836d = context;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        int i18 = this.f447833a;
        y1 y1Var = this.f447834b;
        if (i16 != i18) {
            y1Var.a();
            return false;
        }
        if (i17 != -1) {
            y1Var.onCancel();
            return true;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.SelectContactEcsActionHandler", "select username nil", null);
            y1Var.a();
            return true;
        }
        String str = z9.f182649a;
        kotlin.jvm.internal.o.d(stringExtra);
        com.tencent.mm.ipcinvoker.extension.l.a(str, new SelectContactEcsActionHandler$IPCUserTicket(stringExtra, this.f447835c), c0.class, new i0(this.f447836d, y1Var));
        return true;
    }
}
