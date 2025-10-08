package yf3;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class e7 extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public com.tencent.mm.ui.widget.dialog.c4 f435514d;

    /* renamed from: e */
    public final int f435515e;

    /* renamed from: f */
    public di5.l f435516f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f435515e = ((a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MMBatchModContactTypeMaxNumForServer", 50);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.n().f345592b.a(3990, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.n().f345592b.s(3990, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) throws Resources.NotFoundException {
        String errMsg;
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeleteContactUIC", "onSceneEnd() called with: errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str + ", scene = " + scene, null);
        if (scene instanceof dv0.j0) {
            com.tencent.mm.ui.widget.dialog.c4 c4Var = this.f435514d;
            if (c4Var != null) {
                c4Var.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                di5.l lVar = this.f435516f;
                if (lVar != null) {
                    List list = ((dv0.j0) scene).f216353o;
                    kotlin.jvm.internal.o.f(list, "getReqNames(...)");
                    lVar.invoke(list);
                    return;
                }
                return;
            }
            if (i17 != -3503) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getActivity());
                if (i17 == -3500) {
                    dv0.j0 j0Var = (dv0.j0) scene;
                    errMsg = getActivity().getString(R.string.bba, Integer.valueOf(j0Var.f216352n - ((LinkedList) j0Var.f216346e).size()));
                } else {
                    errMsg = scene.getReqResp().getRespObj().getErrMsg();
                    if (com.tencent.mm.sdk.platformtools.x8.K0(errMsg)) {
                        errMsg = ((dv0.j0) scene).K() == null ? getString(R.string.bbb) : getString(R.string.bbc);
                    }
                }
                r1Var.g(errMsg);
                r1Var.m(R.string.x1);
                r1Var.l(d7.f435485a);
                r1Var.o();
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(getActivity());
            String errMsg2 = scene.getReqResp().getRespObj().getErrMsg();
            String string = getString(R.string.bbc);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (errMsg2 == null) {
                errMsg2 = string;
            }
            r1Var2.g(errMsg2);
            r1Var2.a(true);
            r1Var2.j(getString(R.string.hmr));
            r1Var2.m(R.string.hms);
            r1Var2.b(new c7(this));
            r1Var2.o();
        }
    }
}
