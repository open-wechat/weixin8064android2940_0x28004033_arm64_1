package zl2;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.l9;
import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import g32.k2;
import g32.s3;
import rg0.j1;
import tw4.e1;
import wq4.jt5;
import wq4.ms0;
import wq4.wy4;

/* loaded from: classes2.dex */
public class o0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public int f446120d;

    /* renamed from: e, reason: collision with root package name */
    public int f446121e;

    /* renamed from: f, reason: collision with root package name */
    public int f446122f;

    /* renamed from: g, reason: collision with root package name */
    public l9 f446123g;

    /* renamed from: h, reason: collision with root package name */
    public r8 f446124h;

    /* renamed from: i, reason: collision with root package name */
    public m9 f446125i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f446126m;

    /* renamed from: n, reason: collision with root package name */
    public r3 f446127n;

    /* renamed from: o, reason: collision with root package name */
    public final q52.x0 f446128o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446128o = new q52.x0();
    }

    public static final void B3(o0 o0Var, r8 r8Var, m9 m9Var) {
        o0Var.f446125i = m9Var;
        r8Var.c(m9Var);
    }

    public final void C3(l9 preCheckInfo, r8 preCheckCallback) {
        kotlin.jvm.internal.o.g(preCheckInfo, "preCheckInfo");
        kotlin.jvm.internal.o.g(preCheckCallback, "preCheckCallback");
        boolean zD3 = D3();
        m2.j("FinderSafePreCheckUIC", "[doPreCheck] enable:" + zD3, null);
        if (zD3) {
            boolean z16 = true;
            if (this.f446122f != 1 && (this.f446120d != 0 || this.f446121e != 0)) {
                z16 = false;
            }
            m2.j("FinderSafePreCheckUIC", "[isNeedCheck] isNeed:" + z16 + " appearTimes:" + this.f446122f + " showTipsDialogCount:" + this.f446120d + " jumpH5Count:" + this.f446121e, null);
            if (z16) {
                this.f446123g = preCheckInfo;
                this.f446124h = preCheckCallback;
                G3(preCheckInfo, preCheckCallback);
                return;
            }
        }
        m9 m9Var = new m9(true, false, null, 4, null);
        this.f446125i = m9Var;
        preCheckCallback.c(m9Var);
    }

    public boolean D3() {
        return false;
    }

    public int E3() {
        return 0;
    }

    public int F3() {
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void G3(l9 preCheckInfo, r8 preCheckCallback) {
        com.tencent.mm.protobuf.g gVarA;
        kotlin.jvm.internal.o.g(preCheckInfo, "preCheckInfo");
        kotlin.jvm.internal.o.g(preCheckCallback, "preCheckCallback");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        AppCompatActivity context = getActivity();
        int iE3 = E3();
        com.tencent.mm.protobuf.g gVar = this.f446126m;
        int iF3 = F3();
        n0 n0Var = new n0(this, c0Var, preCheckCallback);
        this.f446128o.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder("[doPreCheck] utilsCmdId:");
        sb6.append(iE3);
        sb6.append(" desc:");
        String str = preCheckInfo.f96881a;
        sb6.append(str);
        m2.j("FinderSafePreCheckHelper", sb6.toString(), null);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, Integer.valueOf(iE3));
        if (iE3 == 1) {
            wy4 wy4Var = new wy4();
            wy4Var.set(0, str);
            byte[] bArr = preCheckInfo.f96882b;
            wy4Var.set(1, bArr != null ? ah0.b0.h(bArr) : null);
            wy4Var.set(2, preCheckInfo.f96883c);
            gVarA = j42.b.a(wy4Var);
        } else if (iE3 != 2) {
            gVarA = null;
        } else {
            jt5 jt5Var = new jt5();
            jt5Var.set(0, str);
            gVarA = j42.b.a(jt5Var);
        }
        ms0Var.set(1, gVarA);
        s3 s3Var = new s3(5, null, 0, ms0Var, np2.c.d(context), null, gVar, 38, null);
        ma5.g gVarJ = s3Var.j();
        gVarJ.m(context instanceof c65.b ? (c65.b) context : null);
        gVarJ.K(new q52.w0(n0Var, preCheckInfo, context, iE3, iF3));
        a20 a20Var = a20.f118939a;
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderSafePrecheckMaxDuration", 2000);
        m2.j("FinderConfig", "FINDER_SAFE_PRE_CHECK_MAX_DURATION maxDuration = " + iB, null);
        long j16 = (long) iB;
        m2.j("FinderSafePreCheckUIC", "[preCheckInner] maxDuration:" + j16, null);
        if (j16 > 0) {
            d05.e.launchUI$default(this, null, null, new m0(j16, c0Var, s3Var, this, preCheckCallback, null), 3, null);
        }
    }

    public final void I3() throws Resources.NotFoundException {
        r3 r3Var = this.f446127n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        r3 r3VarP = e1.P(getActivity(), "", getString(R.string.f46439vx), true, false, null);
        this.f446127n = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        m2.j("FinderSafePreCheckUIC", "requestCode:" + i16 + " resultCode:" + i17 + " appearTimes:" + this.f446122f, null);
        if (i16 == F3()) {
            this.f446121e++;
            oh5.g gVar = c70.f119444a;
            if (((Boolean) ((o32.g) ((oh5.n) c70.E).getValue()).p()).booleanValue()) {
                m2.j("FinderSafePreCheckUIC", "[checkFinderUtils] start", null);
                I3();
                l9 l9Var = this.f446123g;
                if (l9Var == null) {
                    l9Var = new l9("", null, null, false, false, 30, null);
                }
                l9Var.f96884d = false;
                G3(l9Var, new k0(this));
                return;
            }
            if (this.f446122f == 1) {
                m2.j("FinderSafePreCheckUIC", "[checkRealName] start", null);
                I3();
                ma5.g gVarJ = new k2(3, "", np2.c.e(getContext())).j();
                ComponentCallbacks2 context = getContext();
                gVarJ.m(context instanceof c65.b ? (c65.b) context : null);
                gVarJ.K(new l0(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        r3 r3Var = this.f446127n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f446127n = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f446128o = new q52.x0();
    }
}
