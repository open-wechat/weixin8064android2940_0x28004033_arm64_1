package zx;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserTicket;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import ox.y1;

/* loaded from: classes.dex */
public final class m0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f447841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f447842b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f447843c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f447844d;

    public m0(int i16, y1 y1Var, String str, Context context) {
        this.f447841a = i16;
        this.f447842b = y1Var;
        this.f447843c = str;
        this.f447844d = context;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        int i18 = this.f447841a;
        y1 y1Var = this.f447842b;
        if (i16 != i18) {
            y1Var.a();
            return false;
        }
        if (i17 != -1) {
            y1Var.onCancel();
            return true;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.SelectContactEcsActionHandler", "handleSelectGroupMember, select username nil", null);
            y1Var.a();
            return true;
        }
        String str = z9.f182649a;
        kotlin.jvm.internal.o.d(stringExtra);
        com.tencent.mm.ipcinvoker.extension.l.a(str, new SelectContactEcsActionHandler$IPCUserTicket(stringExtra, this.f447843c), a0.class, new l0(this.f447844d, y1Var));
        return true;
    }
}
