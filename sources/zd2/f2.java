package zd2;

import java.util.ArrayList;
import java.util.List;
import wq4.ba1;
import wq4.oj1;

/* loaded from: classes3.dex */
public final class f2 extends e {

    /* renamed from: f */
    public boolean f443766f;

    /* renamed from: g */
    public oj1 f443767g;

    /* renamed from: h */
    public boolean f443768h;

    /* renamed from: i */
    public boolean f443769i;

    /* renamed from: m */
    public gl.i4 f443770m;

    /* renamed from: n */
    public final List f443771n;

    /* renamed from: o */
    public ba1 f443772o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(tb2.e liveBuContext) {
        super(liveBuContext);
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        this.f443771n = new ArrayList();
    }

    public final oj1 A3() {
        return this.f443767g;
    }

    public final void B3(oj1 oj1Var) {
        this.f443767g = oj1Var;
    }

    public final void C3(boolean z16) {
        md2.j4 j4Var = md2.j4.f304079a;
        if (j4Var.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", "isFansClubMember:" + this.f443766f + ",new:" + z16, null);
        }
        if (z16 != this.f443766f) {
            if (j4Var.E()) {
                com.tencent.mm.sdk.platformtools.m2.o("LiveFansClubSlice", "isFansClubMember:" + this.f443766f + ",new:" + z16, new Object[0]);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", "isFansClubMember:" + this.f443766f + ",new:" + z16, null);
            }
        }
        this.f443766f = z16;
    }

    public final void D3(gl.i4 i4Var) {
        String str = i4Var != null ? i4Var.field_rewardProductId : null;
        gl.i4 i4Var2 = this.f443770m;
        if (!kotlin.jvm.internal.o.b(str, i4Var2 != null ? i4Var2.field_rewardProductId : null)) {
            StringBuilder sb6 = new StringBuilder("joinGift:");
            gl.i4 i4Var3 = this.f443770m;
            sb6.append(i4Var3 != null ? i4Var3.field_rewardProductId : null);
            sb6.append(',');
            gl.i4 i4Var4 = this.f443770m;
            sb6.append(i4Var4 != null ? Integer.valueOf(i4Var4.field_flag) : null);
            sb6.append(',');
            gl.i4 i4Var5 = this.f443770m;
            sb6.append(i4Var5 != null ? Integer.valueOf(i4Var5.field_unlockIntimacyLevel) : null);
            sb6.append(',');
            gl.i4 i4Var6 = this.f443770m;
            sb6.append(i4Var6 != null ? Float.valueOf(i4Var6.field_price) : null);
            sb6.append(",new:");
            sb6.append(i4Var != null ? i4Var.field_rewardProductId : null);
            sb6.append(',');
            sb6.append(i4Var != null ? Integer.valueOf(i4Var.field_flag) : null);
            sb6.append(',');
            sb6.append(i4Var != null ? Integer.valueOf(i4Var.field_unlockIntimacyLevel) : null);
            sb6.append(',');
            sb6.append(i4Var != null ? Float.valueOf(i4Var.field_price) : null);
            com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", sb6.toString(), null);
        }
        this.f443770m = i4Var;
    }

    public final void E3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", "isNeverJoinFanClub set to " + z16, null);
        this.f443768h = z16;
    }

    public final void F3(boolean z16) {
        md2.j4 j4Var = md2.j4.f304079a;
        if (j4Var.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", "isSuperFans:" + this.f443769i + ",new:" + z16, null);
        }
        if (z16 != this.f443769i) {
            if (j4Var.E()) {
                com.tencent.mm.sdk.platformtools.m2.o("LiveFansClubSlice", "isSuperFans:" + this.f443769i + ",new:" + z16, new Object[0]);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("LiveFansClubSlice", "isSuperFans:" + this.f443769i + ",new:" + z16, null);
            }
        }
        this.f443769i = z16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        C3(false);
        this.f443767g = null;
        D3(null);
        E3(false);
    }
}
