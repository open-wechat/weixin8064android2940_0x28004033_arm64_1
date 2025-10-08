package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f439538d;

    /* renamed from: e */
    public Object f439539e;

    /* renamed from: f */
    public Object f439540f;

    /* renamed from: g */
    public Object f439541g;

    /* renamed from: h */
    public Object f439542h;

    /* renamed from: i */
    public Object f439543i;

    /* renamed from: m */
    public Object f439544m;

    /* renamed from: n */
    public Object f439545n;

    /* renamed from: o */
    public int f439546o;

    /* renamed from: p */
    public /* synthetic */ Object f439547p;

    /* renamed from: q */
    public final /* synthetic */ j f439548q;

    /* renamed from: r */
    public int f439549r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f439548q = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$emit$1");
        this.f439547p = obj;
        this.f439549r |= Integer.MIN_VALUE;
        Object objA = this.f439548q.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$emit$1");
        return objA;
    }
}
