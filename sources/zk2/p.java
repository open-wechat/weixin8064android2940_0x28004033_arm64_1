package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveCartEduAnimView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f445713d;

    /* renamed from: e */
    public /* synthetic */ Object f445714e;

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCartEduAnimView f445715f;

    /* renamed from: g */
    public int f445716g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(FinderLiveCartEduAnimView finderLiveCartEduAnimView, Continuation continuation) {
        super(continuation);
        this.f445715f = finderLiveCartEduAnimView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445714e = obj;
        this.f445716g |= Integer.MIN_VALUE;
        return this.f445715f.b(false, this);
    }
}
