package zy3;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.e8;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import pb3.n0;
import ph5.p0;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f448255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImproveDataUIC improveDataUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f448254d = improveDataUIC;
        this.f448255e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        List listD3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$liveList$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$liveList$2");
        n0 n0Var = new n0();
        n0Var.f326459a = false;
        n0Var.f326460b = 10;
        n0Var.f326461c = -1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e8 e8VarCb = l4.cb();
        e8VarCb.getClass();
        SnsMethodCalculate.markStartTimeMs("getUpLimitSeq", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        String str = e8VarCb.f158461f;
        SnsMethodCalculate.markEndTimeMs("getUpLimitSeq", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        SnsMethodCalculate.markStartTimeMs("access$resumePage", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        boolean zResumePage = this.f448254d.resumePage();
        SnsMethodCalculate.markEndTimeMs("access$resumePage", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        if (!zResumePage || TextUtils.isEmpty(str)) {
            ImproveDataUIC.D3().clear();
            listD3 = p0.f327427d;
        } else {
            listD3 = ImproveDataUIC.D3();
        }
        List list = listD3;
        m2.j("MicroMsg.Improve.DataUIC", "liveList init cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " size:" + list.size(), null);
        MvvmList mvvmList = new MvvmList(new pz3.d(), n0Var, this.f448255e, null, list, 8, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$liveList$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$liveList$2");
        return mvvmList;
    }
}
