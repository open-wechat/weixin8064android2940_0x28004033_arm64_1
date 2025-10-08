package yy3;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView;
import com.tencent.mm.plugin.sns.ui.improve.component.r;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import d05.z;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OldVersionItemView f440574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(OldVersionItemView oldVersionItemView) {
        super(0);
        this.f440574d = oldVersionItemView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$fixUIC$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$fixUIC$2");
        Context context = this.f440574d.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(r.class);
        o.f(c1VarA, "get(...)");
        r rVar = (r) c1VarA;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$fixUIC$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.compatibility.OldVersionItemView$fixUIC$2");
        return rVar;
    }
}
