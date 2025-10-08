package zo0;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public abstract class c extends i0 implements gq0.d0 {
    public dq0.b A;
    public dq0.b B;
    public boolean C;
    public final oh5.g D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.D = oh5.h.a(new b(this));
    }

    @Override // zo0.i0
    public dq0.c f4(e page) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(page, "page");
        int iOrdinal = page.ordinal();
        if (iOrdinal == 0) {
            return new dq0.c(getString(R.string.lkj), e.f446465e, new gq0.j(getActivity()));
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        String string = getString(R.string.lkk);
        e eVar = e.f446466f;
        gq0.i0 i0Var = new gq0.i0(getActivity());
        i0Var.f255327p.setVisibility(m4() ? 0 : 8);
        return new dq0.c(string, eVar, i0Var);
    }

    public boolean m4() {
        return false;
    }

    public abstract bg.m n4();

    public final iq0.r o4() {
        return (iq0.r) ((oh5.n) this.D).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean p4() {
        /*
            r3 = this;
            dq0.b r0 = r3.B
            r1 = 0
            if (r0 == 0) goto L8
            java.lang.String r0 = r0.f215420a
            goto L9
        L8:
            r0 = r1
        L9:
            dq0.b r2 = r3.A
            if (r2 == 0) goto Lf
            java.lang.String r1 = r2.f215420a
        Lf:
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            r1 = 0
            if (r0 != 0) goto L30
            dq0.b r0 = r3.B
            r2 = 1
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.f215420a
            if (r0 == 0) goto L2c
            int r0 = r0.length()
            if (r0 <= 0) goto L27
            r0 = r2
            goto L28
        L27:
            r0 = r1
        L28:
            if (r0 != r2) goto L2c
            r0 = r2
            goto L2d
        L2c:
            r0 = r1
        L2d:
            if (r0 == 0) goto L30
            r1 = r2
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zo0.c.p4():boolean");
    }

    @Override // zo0.i0
    public void q4(a panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        super.q4(panel);
        panel.setSelectedCallback$plugin_mj_template_release(this);
    }

    public void t(dq0.d data) {
        String strF;
        kotlin.jvm.internal.o.g(data, "data");
        if (this.C) {
            dq0.b bVar = this.B;
            strF = bVar != null ? bVar.f215422c : null;
        } else {
            dq0.b bVar2 = this.A;
            if (bVar2 == null || (strF = bVar2.f215422c) == null) {
                strF = o4().f(n4());
            }
        }
        o4().w(data, strF);
    }
}
