package z74;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class j extends BaseObject implements b94.f {

    /* renamed from: d */
    public final g74.a f442482d;

    /* renamed from: e */
    public final String f442483e;

    /* renamed from: f */
    public final WeakReference f442484f;

    /* renamed from: g */
    public ho4.i0 f442485g;

    /* renamed from: h */
    public ho4.j0 f442486h;

    /* renamed from: i */
    public b94.g f442487i;

    /* renamed from: m */
    public boolean f442488m;

    public j(g74.a tingBizType, String mTaskId, WeakReference mOnFocusChangeCallBack) {
        ho4.i0 xVar;
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        kotlin.jvm.internal.o.g(mTaskId, "mTaskId");
        kotlin.jvm.internal.o.g(mOnFocusChangeCallBack, "mOnFocusChangeCallBack");
        this.f442482d = tingBizType;
        this.f442483e = mTaskId;
        this.f442484f = mOnFocusChangeCallBack;
        int iOrdinal = tingBizType.ordinal();
        if (iOrdinal == 0) {
            xVar = new ho4.x(mTaskId);
        } else if (iOrdinal == 1) {
            xVar = new ho4.b0(mTaskId);
        } else if (iOrdinal != 2) {
            xVar = iOrdinal != 4 ? iOrdinal != 5 ? new ho4.x(mTaskId) : new ho4.a0(mTaskId) : ho4.j.f263802c;
        } else {
            m84.v vVar = m84.v.f303586a;
            xVar = vVar.c(vVar.a()) ? new ho4.z(mTaskId) : new ho4.y(mTaskId);
        }
        this.f442485g = xVar;
    }

    @Override // b94.f
    public void Y0(b94.g gVar) {
        StringBuilder sb6 = new StringBuilder("setAudioFocusCallback, taskId:");
        sb6.append(this.f442483e);
        sb6.append(",callback:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.hashCode()) : "null");
        m2.j("MicroMsg.TingAudioFocusController", sb6.toString(), null);
        this.f442487i = gVar;
    }

    public final void g0(ho4.j0 j0Var, boolean z16) {
        String strG;
        if (!z16) {
            if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof ho4.q)) {
                if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof ho4.e0)) {
                    if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof ho4.r)) {
                        ah0.v.V(h.f442462d);
                        return;
                    }
                }
            }
        }
        Context context = a3.f181960a;
        if (z16) {
            strG = context.getString(R.string.ge8);
        } else {
            strG = (j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof ho4.e0 ? gp.b.G(context, gp.b.E()) : gp.b.G(context, false);
        }
        ah0.v.V(new g(context, strG));
    }

    @Override // b94.f
    public void s0(b94.j type, byte[] context) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(context, "context");
        ((rd5.t0) rd5.t0.f344539d).h(new i(this, type, context), "MicroMsg.TingPlatformPlayerCoreTask");
    }
}
