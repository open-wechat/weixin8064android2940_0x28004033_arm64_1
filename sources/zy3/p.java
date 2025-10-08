package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f448263d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f448264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448265f;

    /* renamed from: g, reason: collision with root package name */
    public int f448266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ImproveDataUIC improveDataUIC, Continuation continuation) {
        super(continuation);
        this.f448265f = improveDataUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadMore$1");
        this.f448264e = obj;
        this.f448266g |= Integer.MIN_VALUE;
        Object objL3 = this.f448265f.L3(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$loadMore$1");
        return objL3;
    }
}
