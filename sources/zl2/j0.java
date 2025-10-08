package zl2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.assist.l9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.kl5;
import wq4.pl5;

/* loaded from: classes11.dex */
public final class j0 extends o0 {

    /* renamed from: p */
    public int f446094p;

    /* renamed from: q */
    public boolean f446095q;

    /* renamed from: r */
    public final oh5.g f446096r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446096r = oh5.h.a(i0.f446087d);
    }

    @Override // zl2.o0
    public boolean D3() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.Y2).getValue()).p()).intValue() == 1;
    }

    @Override // zl2.o0
    public int E3() {
        return 1;
    }

    @Override // zl2.o0
    public int F3() {
        return 20007;
    }

    @Override // zl2.o0
    public void G3(l9 preCheckInfo, r8 preCheckCallback) {
        kotlin.jvm.internal.o.g(preCheckInfo, "preCheckInfo");
        kotlin.jvm.internal.o.g(preCheckCallback, "preCheckCallback");
        m2.j("Finder.PostSafePreCheckUIC", "[preCheckInner] needWatermarkDet:" + this.f446095q + ", watermarkFlag:" + this.f446094p, null);
        if (!(!this.f446095q || this.f446094p > 0)) {
            d05.e.launch$default(this, null, null, new h0(this, preCheckInfo, preCheckCallback, null), 3, null);
            return;
        }
        int i16 = this.f446094p;
        kl5 kl5Var = new kl5();
        pl5 pl5Var = new pl5();
        pl5Var.f407451h = i16;
        kl5Var.f403234h = pl5Var;
        byte[] byteArray = kl5Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        preCheckInfo.f96882b = byteArray;
        super.G3(preCheckInfo, preCheckCallback);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        boolean booleanExtra = getIntent().getBooleanExtra("key_post_has_show_safe_dialog", false);
        m2.j("Finder.PostSafePreCheckUIC", "[onCreate] hasShowSafeDialog:" + booleanExtra, null);
        if (booleanExtra) {
            this.f446120d++;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (getActivity().isFinishing() && D3()) {
            if ((!this.f446095q || this.f446094p > 0) || !x32.n.f419844a.a()) {
                return;
            }
            x32.k kVar = (x32.k) ((oh5.n) this.f446096r).getValue();
            kVar.getClass();
            kVar.b(new x32.f(kVar, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f446096r = oh5.h.a(i0.f446087d);
    }
}
