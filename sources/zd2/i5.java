package zd2;

import wq4.sq1;

/* loaded from: classes6.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sq1 f443843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443844e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f443845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(sq1 sq1Var, String str, di5.p pVar) {
        super(2);
        this.f443843d = sq1Var;
        this.f443844e = str;
        this.f443845f = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        com.tencent.mm.sdk.platformtools.m2.j("LiveRequestSongSlice", "downloadKtvBGMResource progress: songId: " + this.f443843d.f410092d + " resource " + this.f443844e + " totalLen " + jLongValue + ", finishedLen " + jLongValue2, null);
        this.f443845f.invoke(Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
        return oh5.f0.f319900a;
    }
}
