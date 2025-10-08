package ys;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f439010d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ug0.o oVar) {
        super(0);
        this.f439010d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new SequenceLifecycleScope("SendSecond_FileAsyncSendFSC", this.f439010d);
    }
}
